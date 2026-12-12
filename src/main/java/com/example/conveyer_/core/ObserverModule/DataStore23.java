package com.example.conveyer_.core.ObserverModule;

import java.util.ArrayList;
import java.util.List;

public class DataStore23 implements Subject {
    List<Integer> data;
    List<Integer> result;
    List<Observer> observers;
    public DataStore23()
    {
        observers = new ArrayList<Observer>();
    }
    @Override
    public void registerObserver(Observer o)
    {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o)
    {
        observers.remove(o);
    }

    @Override
    public void notifyObservers()
    {
        for (Observer observer: observers)
        {
            observer.update();
        }

    }

    @Override
    public Integer getN() {
        return 0;
    }

    @Override
    public List<Integer> getData()
    {
        return data;
    }

    @Override
    public void setN(Integer n) {

    }
    @Override
    public void setData(List<Integer>_data)
    {
        data=_data;
    }
    @Override
    public List<Integer> getResult() {
        return result;
    }
    @Override
    public void setResult(List<Integer> _result) {
        result = _result;
    }
}
