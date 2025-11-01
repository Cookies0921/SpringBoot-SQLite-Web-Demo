package org.example.SpringBootSQLiteWebDemo.Demo;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Demo {
    private int ID;
    private String Name;

    @JsonProperty("ID")
    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    @JsonProperty("Name")
    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }
}
