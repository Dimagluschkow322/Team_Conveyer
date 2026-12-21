package com.example.conveyer_.core.IStatisticsModule;

import com.example.conveyer_.core.ObserverModule.Observer;
import com.example.conveyer_.core.ObserverModule.Subject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MedianCalculator implements IStatisticsCalculable, Observer
{
    private List<Integer> data;
    private Subject dataStore;

    public MedianCalculator(Subject _dataStore)
    {
        this.dataStore = _dataStore;
        this.data = new ArrayList<>();
        if (this.dataStore != null) {
            this.dataStore.registerObserver(this);
            update();
        }
    }

    @Override
    public void update()
    {
        if (dataStore != null && dataStore.getData() != null) {
            data = new ArrayList<>(dataStore.getData());
        } else {
            data = new ArrayList<>();
        }
    }

    @Override
    public Double statCalculate()
    {
        if (data == null || data.isEmpty()) {
            return 0.0;
        }
        List<Integer> sorted = new ArrayList<>();
        for (Integer value : data) {
            if (value != null) {
                sorted.add(value);
            }
        }
        if (sorted.isEmpty()) {
            return 0.0;
        }
        Collections.sort(sorted);
        int size = sorted.size();
        if (size % 2 == 1) {
            return sorted.get(size / 2).doubleValue();
        } else {
            return (sorted.get(size / 2 - 1) + sorted.get(size / 2)) / 2.0;
        }
    }
}
