package com.example.conveyer_.core.TransformModule;

import com.example.conveyer_.core.ObserverModule.*;


import java.util.ArrayList;
import java.util.List;

public class Variant23Executer implements Observer, ITransformable
{
    List<Integer> data;
    Subject dataStore;
    public Variant23Executer(DataStore23 _dataStore)
    {
        dataStore = _dataStore;
        data = new ArrayList<>();
        dataStore.registerObserver(this);
    }

    @Override
    public void update()
    {
        data = dataStore.getData();
    }
    @Override
    public String ProcessPipeline()
    {
        Integer result = ProcessVariant();
        String resultString = String.valueOf(result);
        if (result == null)
        {
            return "Элемент не найден";
        }
        return resultString;

    }
    public List<Integer> getResultList()
    {
        Integer result = ProcessVariant();
        List<Integer> res = new ArrayList<>(List.of(result));
        return res;
    }
    public Integer ProcessVariant()
    {
        if (data == null || data.size() == 0) {
            return null;
        }
        int candidate = data.get(0);
        int count = 0;
        for (int value : data)
        {
            if (count == 0) {
                candidate = value;
                count = 1;
            } else if (value == candidate) {
                count++;
            } else {
                count--;
            }
        }
        int occurrences = 0;
        for (int value : data)
        {
            if (value == candidate) occurrences++;
        }

        if (occurrences > data.size() / 2)
        {
            return candidate;
        }
        return null;

    }
}
