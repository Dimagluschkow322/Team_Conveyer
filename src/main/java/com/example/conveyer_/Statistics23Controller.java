package com.example.conveyer_;

import com.example.conveyer_.core.DisplayerModule.DiagramDisplayer;
import com.example.conveyer_.core.DisplayerModule.TableDisplayer;
import com.example.conveyer_.core.IStatisticsModule.MeanCalculator;
import com.example.conveyer_.core.IStatisticsModule.MedianCalculator;
import com.example.conveyer_.core.IStatisticsModule.STDCalculator;
import com.example.conveyer_.core.ObserverModule.Observer;
import com.example.conveyer_.core.ObserverModule.Subject;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Statistics23Controller implements Observer{
    @FXML
    private TextField meanTxtField;
    @FXML
    private TextField stdTxtField;
    @FXML
    private TextField medianTxtField;
    @FXML
    private TextField countTxtField;
    @FXML
    private TextField minMaxTxtField;
    @FXML
    private TableView<Map.Entry<Integer, Integer>> frequencyTable;
    @FXML
    private BarChart<String, Number> frequencyChart;
    @FXML
    private Label resultLabel;

    private TableDisplayer tableDisplayer;
    private DiagramDisplayer diagramDisplayer;
    private Subject dataStore;
    private MeanCalculator meanCalculator;
    private STDCalculator stdCalculator;
    private MedianCalculator medianCalculator;

    public void setDataStore(Subject dataStore) {
        cleanup();
        this.dataStore = dataStore;
        this.meanCalculator = new MeanCalculator(dataStore);
        this.stdCalculator = new STDCalculator(dataStore);
        this.medianCalculator = new MedianCalculator(dataStore);
        tableDisplayer = new TableDisplayer(dataStore, frequencyTable);
        diagramDisplayer = new DiagramDisplayer(dataStore, frequencyChart, resultLabel);
        dataStore.registerObserver(this);
        frequencyChart.visibleProperty().bind(frequencyTable.visibleProperty().not());
        onDiagramBtnClk();
        updateStatistics();
    }

    @FXML
    protected void onTableBtnClk() {
        frequencyTable.setVisible(true);
        tableDisplayer.display();
    }

    @FXML
    protected void onDiagramBtnClk() {
        frequencyTable.setVisible(false);
        diagramDisplayer.display();
    }

    @Override
    public void update() {
        updateStatistics();
    }

    public void updateStatistics() {
        if (meanCalculator == null || stdCalculator == null || medianCalculator == null) {
            return;
        }
        meanCalculator.update();
        stdCalculator.update();
        medianCalculator.update();

        double mean = meanCalculator.statCalculate();
        double std = stdCalculator.statCalculate();
        double median = medianCalculator.statCalculate();

        meanTxtField.setText(formatValue(mean));
        stdTxtField.setText(formatValue(std));
        medianTxtField.setText(formatValue(median));

        List<Integer> data = dataStore != null ? dataStore.getData() : null;
        if (data == null || data.isEmpty()) {
            countTxtField.setText("0");
            minMaxTxtField.setText("—");
        } else {
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            int count = 0;
            for (Integer value : data) {
                if (value != null) {
                    if (value < min) min = value;
                    if (value > max) max = value;
                    count++;
                }
            }
            countTxtField.setText(String.valueOf(count));
            minMaxTxtField.setText(count == 0 ? "—" : min + " / " + max);
        }
    }

    public void cleanup() {
        if (dataStore != null) {
            if (meanCalculator != null) dataStore.removeObserver(meanCalculator);
            if (stdCalculator != null) dataStore.removeObserver(stdCalculator);
            if (medianCalculator != null) dataStore.removeObserver(medianCalculator);
        }
    }

    @FXML
    protected void onCloseBtnClk() {
        cleanup();
        Stage stage = (Stage) meanTxtField.getScene().getWindow();
        stage.close();
    }

    private String formatValue(double value) {
        return String.format(Locale.US, "%.4f", value);
    }
}
