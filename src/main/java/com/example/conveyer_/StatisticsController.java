package com.example.conveyer_;

import com.example.conveyer_.core.DataRow;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


import java.util.HashMap;
import java.util.Map;

public class StatisticsController
{
    @FXML private TableView<DataRow> statTable;
    @FXML private BarChart<String, Number> barChart;
    @FXML private TableColumn<DataRow, Integer> variantCol;
    @FXML private TableColumn<DataRow, Integer> countCol;
    HashMap<Integer, Integer> clickCounts;


    @FXML
    public void UpdateBtnClk(ActionEvent e1) throws Exception
    {
        // Заполняем таблицу
        variantCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        countCol.setCellValueFactory(new PropertyValueFactory<>("count"));
        ObservableList<DataRow> data = FXCollections.observableArrayList();
        for (Map.Entry<Integer, Integer> entry : clickCounts.entrySet())
        {
            data.add(new DataRow(entry.getKey(),entry.getValue()));
        }
        statTable.setItems(data);

        // Создаем график
        barChart.getXAxis().setTickLabelFont(Font.font("Arial", 14));
        barChart.getYAxis().setTickLabelFont(Font.font("Arial", 14));
        barChart.getXAxis().setStyle("-fx-font-size: 16px;");
        barChart.getYAxis().setStyle("-fx-font-size: 16px;");
        barChart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        clickCounts.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> series.getData().add(
                        new XYChart.Data<>(String.valueOf(e.getKey()), e.getValue())
                ));
        barChart.getData().add(series);

    }
    @FXML
    public void BackBtnClk(ActionEvent e) throws Exception {
        switchScene(e, "/com/example/conveyer_/ConveyerView.fxml");
    }
    private void switchScene(ActionEvent e, String fxml) throws Exception {
        Stage stage = (Stage) ((Button) e.getSource()).getScene().getWindow();

        switch(fxml)
        {
            case "/com/example/conveyer_/Statistics.fxml" :stage.setTitle("Statistics");
                break;
            case "/com/example/conveyer_/ConveyerView.fxml" :stage.setTitle("Conveyer");
                break;
        };

        stage.setScene(new Scene(new FXMLLoader(getClass().getResource(fxml)).load(), 640, 450));
    }
    public void setMyData(HashMap<Integer, Integer> _clickCounts)
    {
        clickCounts = _clickCounts;
    }
}
