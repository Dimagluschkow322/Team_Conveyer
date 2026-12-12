package com.example.conveyer_.core.ObserverModule;

import java.util.List;

public interface Subject
{
    public void registerObserver(Observer o);
    public void removeObserver(Observer o);
    public void notifyObservers();


    public Integer getN();
    public List<Integer> getData();
    public void setN(Integer n);
    public void setData(List<Integer> data);
    public List<Integer> getResult();
    public void setResult(List<Integer> result);
}
