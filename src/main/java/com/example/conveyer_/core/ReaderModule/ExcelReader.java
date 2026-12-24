package com.example.conveyer_.core.ReaderModule;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Читает данные из Excel (.xlsx) и CSV БЕЗ сторонних библиотек.
 * .xlsx — это ZIP-архив. Мы читаем XML внутри него и извлекаем числа.
 * Все числа из всех строк и ячеек попадают в общий поток данных.
 */
public class ExcelReader implements IReadable {

    @Override
    public String[] read(String path) {
        if (path.toLowerCase().endsWith(".csv")) {
            return readCsv(path);
        }
        return readXlsx(path);
    }

    /**
     * Чтение .xlsx через стандартный java.util.zip.
     */
    private String[] readXlsx(String path) {
        List<String> allNumbers = new ArrayList<>();

        try (ZipFile zipFile = new ZipFile(path)) {
            // 1. Ищем файл с данными первого листа (обычно xl/worksheets/sheet1.xml)
            ZipEntry sheetEntry = null;
            var entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                String name = entry.getName().toLowerCase();
                if (name.startsWith("xl/worksheets/sheet") && name.endsWith(".xml")) {
                    sheetEntry = entry;
                    break; // берем первый попавшийся лист
                }
            }

            if (sheetEntry == null) {
                return new String[]{"Ошибка: в файле не найден лист с данными."};
            }

            // 2. Читаем XML-содержимое листа в строку
            StringBuilder xmlContent = new StringBuilder();
            try (InputStream is = zipFile.getInputStream(sheetEntry);
                 BufferedReader reader = new BufferedReader(new java.io.InputStreamReader(is, "UTF-8"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    xmlContent.append(line);
                }
            }

            // 3. Извлекаем числа из тегов <v>...</v>
            // В Excel числа хранятся так: <c r="A1"><v>5</v></c>
            // Текст (если бы был) хранится как индексы, но нам нужны только сами числа.
            Pattern pattern = Pattern.compile("<v>([^<]+)</v>");
            Matcher matcher = pattern.matcher(xmlContent.toString());

            while (matcher.find()) {
                String rawValue = matcher.group(1).trim();
                // Пытаемся привести к числу, чтобы отсечь возможные текстовые индексы
                try {
                    double d = Double.parseDouble(rawValue);
                    // Если число целое (например, 5.0), убираем ".0" для красоты и валидатора
                    if (d == Math.floor(d) && !Double.isInfinite(d)) {
                        allNumbers.add(String.valueOf((long) d));
                    } else {
                        allNumbers.add(rawValue);
                    }
                } catch (NumberFormatException e) {
                    // Если это не число (например, индекс shared string), пропускаем
                }
            }

        } catch (IOException e) {
            return new String[]{"Ошибка чтения Excel файла: " + e.getMessage()};
        }

        if (allNumbers.isEmpty()) {
            return new String[]{"Файл пуст или не содержит чисел."};
        }

        // Возвращаем все числа одной строкой через пробел (или можно разбить на chunks)
        // Controller склеит их, а TypeParser разобьет обратно в один List<Integer>.
        return new String[]{String.join(" ", allNumbers)};
    }

    /**
     * Чтение .csv (запасной вариант).
     */
    private String[] readCsv(String path) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String processed = line.replace(',', ' ').replace(';', ' ').replace('"', ' ').trim();
                if (!processed.isEmpty()) {
                    lines.add(processed);
                }
            }
        } catch (IOException e) {
            return new String[]{"Ошибка чтения CSV файла: " + e.getMessage()};
        }
        return lines.toArray(new String[0]);
    }
}