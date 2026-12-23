package com.example.conveyer_.core.DisplayerModule;

import com.example.conveyer_.core.ObserverModule.Observer;
import com.example.conveyer_.core.ObserverModule.Subject;
import javafx.css.PseudoClass;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.StackPane;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DiagramDisplayer implements IDisplayable, Observer {
    private static final PseudoClass RESULT = PseudoClass.getPseudoClass("result");
    private final Subject dataStore;
    private final BarChart<String, Number> chart;
    private final Label resultLabel;

    public DiagramDisplayer(Subject dataStore, BarChart<String, Number> chart, Label resultLabel) {
        this.dataStore = dataStore;
        this.chart = chart;
        this.resultLabel = resultLabel;
        dataStore.registerObserver(this);
    }

    @Override
    public void update() {
        if (chart.isVisible()) {
            display();
        }
    }

    @Override
    public void display() {
        Map<Integer, Integer> counts = TableDisplayer.frequencies(dataStore.getData());
        List<Integer> result = dataStore.getResult();
        chart.getData().clear();
        if (counts.isEmpty()) {
            resultLabel.setText("Нет данных для отображения");
            return;
        }

        // Шкала частот должна содержать только целые деления.
        int max = Collections.max(counts.values());
        double step = Math.ceil(max / 6.0);
        NumberAxis axis = (NumberAxis) chart.getYAxis();
        axis.setTickUnit(step);
        axis.setUpperBound(Math.ceil(max / step) * step);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            Integer number = entry.getKey();
            XYChart.Data<String, Number> bar = new XYChart.Data<>(number.toString(), entry.getValue());
            StackPane node = new StackPane();
            node.pseudoClassStateChanged(RESULT, result != null && result.contains(number));
            Tooltip.install(node, new Tooltip("Число " + number + " · Вхождений " + entry.getValue()));
            bar.setNode(node);
            series.getData().add(bar);
        }
        chart.getData().add(series);

        if (result == null || result.isEmpty()) {
            resultLabel.setText(dataStore.getN() == null ? "Введите целое число n"
                    : "Нет чисел, удовлетворяющих условию");
        } else {
            String values = result.stream().map(String::valueOf).collect(Collectors.joining(", "));
            resultLabel.setText("Результат: " + values);
        }
    }
}
