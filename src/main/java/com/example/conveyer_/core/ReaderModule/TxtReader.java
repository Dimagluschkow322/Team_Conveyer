package com.example.conveyer_.core.ReaderModule;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TxtReader implements IReadable {
    @Override
    public String[] read(String path) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            return new String[]{"Ошибка чтения файла: " + e.getMessage()};
        }
        return lines.toArray(new String[0]);
    }
}