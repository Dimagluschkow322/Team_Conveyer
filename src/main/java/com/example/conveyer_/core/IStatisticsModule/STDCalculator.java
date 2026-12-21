package com.example.conveyer_.core.IStatisticsModule;

import com.example.conveyer_.core.ObserverModule.Observer;
import com.example.conveyer_.core.ObserverModule.Subject;

import java.util.ArrayList;
import java.util.List;

public class STDCalculator implements IStatisticsCalculable, Observer
{
    private List<Integer> data;
    private Subject dataStore;

    public STDCalculator(Subject _dataStore)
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
        double sum = 0.0;
        int count = 0;
        for (Integer value : data) {
            if (value != null) {
                sum += value;
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double mean = sum / count;
        double sumSquaredDiff = 0.0;
        for (Integer value : data) {
            if (value != null) {
                double diff = value - mean;
                sumSquaredDiff += diff * diff;
            }
        }
        return Math.sqrt(sumSquaredDiff / count);
    }
}


