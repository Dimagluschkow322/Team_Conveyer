
package com.example.conveyer_.core;
import javafx.stage.FileChooser;
import javafx.stage.Window;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import org.apache.poi.ss.usermodel.*;
import javafx.scene.control.TextArea;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;

public class FileUtils
{
    public static String[] LoadFile(TextArea textArea)
    {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Выберите файл");
        fileChooser.setInitialDirectory(new File("./src/main/java/com/example/conveyer_/files/"));
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Текстовые файлы", "*.txt"),
                new FileChooser.ExtensionFilter("Все файлы", "*.*")
        );


        Window window = textArea.getScene().getWindow();
        File file = fileChooser.showOpenDialog(window);



        try {

            String[] lines = Files.readAllLines(file.toPath(), StandardCharsets.UTF_8)
                    .toArray(new String[0]);
            return lines;

        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String ExcelReadRows(TextArea textArea)
    {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Выберите файл");
        fileChooser.setInitialDirectory(new File("./src/main/java/com/example/conveyer_/files/"));
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Excel", "*.xlsx"),
                new FileChooser.ExtensionFilter("Все файлы", "*.*")
        );
        Window window = textArea.getScene().getWindow();
        File file = fileChooser.showOpenDialog(window);
        StringBuilder sb = new StringBuilder();
        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            int endRow = sheet.getLastRowNum()+1;

            for (int r = 0; r <= endRow; r++) {
                Row row = sheet.getRow(r);
                if (row == null) continue;

                int lastCell = row.getLastCellNum();
                for (int c = 0; c < lastCell; c++) {
                    int cellValue = (int) row.getCell(c).getNumericCellValue();
                    String value = String.valueOf(cellValue);
                    if (value.isEmpty()) continue;

                    if (sb.length() > 0) sb.append(' ');
                    sb.append(value);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sb.toString();
    }


    public static void ExcelWriteStatistics(HashMap<Integer, Integer> clickCounts, TextArea textArea) {
        File file = new File("./src/main/java/com/example/conveyer_/files/statistics.xlsx");

        try (Workbook workbook = new XSSFWorkbook();
             FileOutputStream fos = new FileOutputStream(file)) {

            Sheet sheet = workbook.createSheet("Лист1");
            Row keyRow = sheet.createRow(0);   // строка 0 — ключи
            Row valueRow = sheet.createRow(1); // строка 1 — значения

            int i = 0;
            for (Map.Entry<Integer, Integer> entry : clickCounts.entrySet()) {
                keyRow.createCell(i).setCellValue(entry.getKey());
                valueRow.createCell(i).setCellValue(entry.getValue());
                i++;
            }

            workbook.write(fos);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static HashMap<Integer, Integer> ExcelReadStatistics() {
        File file = new File("./src/main/java/com/example/conveyer_/files/statistics.xlsx");
        HashMap<Integer, Integer> clickCounts = new HashMap<>();

        if (!file.exists()) {
            return clickCounts;
        }

        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Row keyRow = sheet.getRow(0);
            Row valueRow = sheet.getRow(1);

            if (keyRow == null || valueRow == null) {
                return clickCounts;
            }

            int lastCell = keyRow.getLastCellNum();
            for (int i = 0; i < lastCell; i++) {
                Cell keyCell = keyRow.getCell(i);
                Cell valueCell = valueRow.getCell(i);

                if (keyCell == null || valueCell == null) {
                    continue;
                }

                Integer key = (int) keyCell.getNumericCellValue();
                Integer value = (int) valueCell.getNumericCellValue();

                if (key != null && value != null) {
                    clickCounts.put(key, value);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return clickCounts;
    }

}
