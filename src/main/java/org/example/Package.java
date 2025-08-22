package org.example;

import java.util.List;

public class Package extends Products{
    public List<Products> products;

    public Package(double price, String description, List<Products> products) {
        super(price, description);
        this.products = products;
    }

    @Override
    public double getPrice() {
        double totalPrice = 0.0;
        for (Products product : products) {
            totalPrice += product.getPrice();
        }
        return totalPrice;
    }
}
