package org.example;

public abstract class Products {
    public  double price;
    public String description;

    public Products(double price, String description) {
        this.price = price;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }
}
