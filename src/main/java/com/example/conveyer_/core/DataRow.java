package com.example.conveyer_.core;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class DataRow {
    private final IntegerProperty id;
    private final IntegerProperty count;

    public DataRow(int id, int count) {
        this.id = new SimpleIntegerProperty(id);
        this.count = new SimpleIntegerProperty(count);
    }

    public IntegerProperty idProperty() { return id; }
    public IntegerProperty countProperty() { return count; }


    public int getId() { return id.get(); }
    public int getCount() { return count.get(); }
}

