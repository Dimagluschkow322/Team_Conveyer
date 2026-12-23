package com.example.conveyer_.core.DisplayerModule;
import com.example.conveyer_.core.ObserverModule.Observer;
import com.example.conveyer_.core.ObserverModule.Subject;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class TableDisplayer implements IDisplayable, Observer {
    private final Subject dataStore;
    private final TableView<Map.Entry<Integer, Integer>> table;

    public TableDisplayer(Subject dataStore, TableView<Map.Entry<Integer, Integer>> table) {
        this.dataStore = dataStore;
        this.table = table;

        TableColumn<Map.Entry<Integer, Integer>, Integer> number = new TableColumn<>("Число");
        number.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getKey()));
        TableColumn<Map.Entry<Integer, Integer>, Integer> count = new TableColumn<>("Количество вхождений");
        count.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getValue()));
        table.getColumns().setAll(List.of(number, count));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        dataStore.registerObserver(this);
    }

    // В обоих представлениях числа расположены по возрастанию.
    static Map<Integer, Integer> frequencies(List<Integer> data) {
        Map<Integer, Integer> counts = new TreeMap<>();
        if (data != null) {
            for (Integer value : data) {
                if (value != null) {
                    counts.merge(value, 1, Integer::sum);
                }
            }
        }
        return counts;
    }

    @Override
    public void display() {
        table.getItems().setAll(frequencies(dataStore.getData()).entrySet());
        table.sort();
    }

    @Override
    public void update() {
        if (table.isVisible()) {
            display();
        }
    }
}

