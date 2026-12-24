package com.example.conveyer_;

import com.example.conveyer_.core.*;
import com.example.conveyer_.core.ObserverModule.*;
// Импорты для чтения файлов
import com.example.conveyer_.core.ReaderModule.ExcelReader;
import com.example.conveyer_.core.ReaderModule.TxtReader;

import com.example.conveyer_.core.TransformModule.Variant23Executer;
import com.example.conveyer_.core.TransformModule.Variant5Executer;
import com.example.conveyer_.core.ValidatorModule.IValidable;
import com.example.conveyer_.core.ValidatorModule.RangeValidator;
import com.example.conveyer_.core.ValidatorModule.TypeValidator;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Controller {

    @FXML private TextArea dataTxtArea;
    @FXML private TextField result23TxtField;
    @FXML private TextField result5TxtField;
    @FXML private TextField n5TxtField;
    @FXML private Label ValidLbl;

    Variant23Executer variant23Executer;
    Variant5Executer variant5Executer;
    Subject dataStore23;
    Subject dataStore5;
    String[] data_str_array;

    @FXML
    public void initialize() {
        dataStore23 = new DataStore23();
        dataStore5 = new DataStore5();
        variant23Executer = new Variant23Executer((DataStore23) dataStore23);
        variant5Executer = new Variant5Executer((DataStore5) dataStore5);

        List<Subject> dataStores = new ArrayList<>();
        dataStores.add(dataStore23);
        dataStores.add(dataStore5);

        for (Subject ds : dataStores) {
            ds.setData(new ArrayList<>(List.of(1, 2, 2)));
        }
        dataStore5.setN(1);

        for (Subject ds : dataStores) {
            ds.notifyObservers();
        }

        dataTxtArea.textProperty().addListener((obs, oldText, newText) -> {
            if (newText == null || newText.trim().isEmpty()) {
                data_str_array = new String[0];
            } else {
                data_str_array = dataTxtArea.getText().split("\\s+");
            }
            try {
                List<Integer> data_int_array = TypeParser.ToIntList(data_str_array);
                for (Subject ds : dataStores) {
                    ds.setData(data_int_array);
                    ds.notifyObservers();
                }
            } catch (NumberFormatException e) { /* Игнорируем ошибки при вводе */ }
        });

        n5TxtField.textProperty().addListener((obs, oldText, newText) -> {
            try {
                if (newText != null && !newText.trim().isEmpty()) {
                    dataStore5.setN(Integer.parseInt(newText));
                    dataStore5.notifyObservers();
                }
            } catch (NumberFormatException e) { /* Игнорируем */ }
        });
    }

    @FXML
    protected void onLoadBtnClk() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Выберите текстовый файл");
        fileChooser.setInitialDirectory(new File("src/main/java/com/example/conveyer_/files"));
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files (*.txt)", "*.txt"));
        Stage stage = (Stage) dataTxtArea.getScene().getWindow();
        File file = fileChooser.showOpenDialog(stage);

        if (file != null) {
            TxtReader reader = new TxtReader();
            dataTxtArea.setText(String.join("\n", reader.read(file.getAbsolutePath())));
        }
    }

    @FXML
    protected void onLoadExcelBtnClk() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Выберите файл Excel или CSV");
        fileChooser.setInitialDirectory(new File("src/main/java/com/example/conveyer_/files"));
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Таблицы (*.xlsx, *.csv)", "*.xlsx", "*.csv")
        );

        Stage stage = (Stage) dataTxtArea.getScene().getWindow();
        File file = fileChooser.showOpenDialog(stage);

        if (file != null) {
            ExcelReader reader = new ExcelReader();
            String[] data = reader.read(file.getAbsolutePath());
            // Все числа из всех строк/ячеек придут одной строкой или списком строк.
            // join склеит их, а парсер потом разобьет в единый массив.
            dataTxtArea.setText(String.join("\n", data));
        }
    }

    @FXML
    protected void onValidBtnClk() {
        List<IValidable> validators = List.of(new TypeValidator(), new RangeValidator());
        data_str_array = dataTxtArea.getText().trim().isEmpty() ? new String[0] : dataTxtArea.getText().split("\\s+");

        boolean isValid = data_str_array.length > 0;
        for (IValidable v : validators) {
            isValid = isValid && v.validate(data_str_array);
        }

        ValidLbl.setVisible(true);
        if (isValid) {
            ValidLbl.setText("Данные валидны");
            ValidLbl.setTextFill(Color.GREEN);
        } else {
            ValidLbl.setText("Данные не валидны");
            ValidLbl.setTextFill(Color.RED);
        }
    }

    @FXML
    protected void onOperate23BtnClk() {
        result23TxtField.setText(variant23Executer.ProcessPipeline());
        dataStore23.setResult(variant23Executer.getResultList());
    }

    @FXML
    protected void onOperate5BtnClk() {
        result5TxtField.setText(variant5Executer.ProcessPipeline());
        dataStore5.setResult(variant5Executer.ProcessVariant()); // Исправлено: было dataStore23
    }

    @FXML
    protected void onStatistics5BtnClk() {
        openStatisticsWindow("Statistics5.fxml", "Статистика — Вариант 5", dataStore5);
    }

    @FXML
    protected void onStatistics23BtnClk() {
        openStatisticsWindow("Statistics23.fxml", "Статистика — Вариант 23", dataStore23);
    }

    private void openStatisticsWindow(String fxml, String title, Subject store) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource(fxml));
            Parent root = loader.load();

            // Определяем контроллер в зависимости от файла
            if (fxml.contains("5")) {
                ((Statistics5Controller) loader.getController()).setDataStore(store);
            } else {
                ((Statistics23Controller) loader.getController()).setDataStore(store);
            }

            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}