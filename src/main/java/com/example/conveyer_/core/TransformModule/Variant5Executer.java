package com.example.conveyer_.core.TransformModule;

import com.example.conveyer_.core.ObserverModule.*;
import com.example.conveyer_.core.TypeParser;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Variant5Executer implements Observer, ITransformable
{
    List<Integer> data;
    Integer n;
    Subject dataStore;
    public Variant5Executer(DataStore5 _dataStore)
    {
        dataStore = _dataStore;
        n=1;
        data = new ArrayList<>();
        dataStore.registerObserver(this);
    }

    @Override
    public void update()
    {
        data = dataStore.getData();
        n = dataStore.getN();
    }
    @Override
    public String ProcessPipeline()
    {
        List<Integer> results = ProcessVariant();
        String resultString;
        if (!results.isEmpty())
            resultString = TypeParser.ToStr(results);
        else
            resultString = "{}";
        return resultString;

    }

    public List<Integer> ProcessVariant()
    {
        List<Integer> w = new ArrayList<>();
        if (data == null || data.isEmpty()) {
            return w;
        }

        Map<Integer, Integer> e = new HashMap<>();
        for (Integer t : data) {
            if (t != null) {
                e.put(t, e.getOrDefault(t, 0) + 1);
            }
        }

        for (Map.Entry<Integer, Integer> y : e.entrySet()) {
            if (y.getValue() >= n) {
                w.add(y.getKey());
            }
        }

        return w;
    }
}
