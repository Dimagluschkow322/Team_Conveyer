
package com.example.conveyer_.core;
import javafx.stage.FileChooser;
import javafx.stage.Window;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import javafx.scene.control.TextArea;
public class FileUtils
{
    public static String[] LoadFile(TextArea textArea)
    {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Выберите файл");
        fileChooser.setInitialDirectory(new File("C:\\Users\\kniga\\IdeaProjects" +
                "\\Conveyer_\\src\\main\\java\\com\\example\\conveyer_\\"));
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
}
