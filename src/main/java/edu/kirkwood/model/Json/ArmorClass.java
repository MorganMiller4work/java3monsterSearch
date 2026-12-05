package edu.kirkwood.model.Json;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ArmorClass {
    private String type;
    private int value;

    public ArmorClass(){}

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public int getValue() {
        return value;
    }
    public void setValue(int value) {
        this.value = value;
    }
}
