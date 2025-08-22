package org.example;

import java.util.ArrayList;
import java.util.List;

public class Users {
    private final String name;
    private double balance;
    private final List<Products> purchaseHistory;

    public Users(String name, double balance, List<Products> purchaseHistory) {
        this.name = name;
        this.balance = balance;
        this.purchaseHistory = purchaseHistory;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public boolean hire(Products p) {
        if (balance >= p.getPrice()) {
            balance -= p.getPrice();
            purchaseHistory.add(p);
            return true;
        } else {
            System.out.println("Insufficient funds");
            return false;
        }
    }

    public int getPurchaseCount() {
        return purchaseHistory.size();
    }

    public List<Products> getAvailableOptions(List<Products> availableProducts) {
        List<Products> affordable = new ArrayList<>();
        for (Products product : availableProducts) {
            if (balance >= product.getPrice()) {
                affordable.add(product);
            }
        }
        return affordable;
    }
}
