package com.example.conveyer_.core.ObserverModule;

import java.util.ArrayList;
import java.util.List;

public class DataStore5 implements Subject {
    List<Integer> data;
    Integer n;
    List<Observer> observers;
    List<Integer> result;

    public DataStore5() {
        observers = new ArrayList<Observer>();
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }

    }

    @Override
    public Integer getN() {
        return n;
    }
    @Override
    public void setN(Integer _n)
    {
        n = _n;
    }

    @Override
    public List<Integer> getData()
    {
        return data;
    }
    @Override
    public void setData(List<Integer> _data) {
        data = _data;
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

