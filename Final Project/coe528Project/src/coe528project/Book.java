package coe528project;

import javafx.beans.property.SimpleBooleanProperty;

public class Book {
    private String name;
    private double price;
    private SimpleBooleanProperty selected;

    public Book(String name, double price) {
        this.name = name;
        this.price = price;
        this.selected = new SimpleBooleanProperty(false);
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void setSelected(boolean selected) {
        this.selected.set(selected);
    }

    public boolean isSelected() {
        return selected.get();
    }

    public SimpleBooleanProperty selectedProperty() {
        return selected;
    }
}
