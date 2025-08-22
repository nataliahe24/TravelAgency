package org.example;

import java.util.List;

public class Complex extends Products{
    public List<House> units;

    public Complex(double price, String description, List<House> units) {
        super(price, description);
        this.units = units;
    }

    public double calculatePrice(int totalUnits) {
        if (totalUnits == 0) {
            return 0.0;
        } else if (totalUnits == units.size()) {
            if (units.size() > 5) {
                return price * 0.5;
            } else {
                return price * (1 - totalUnits * 0.1);
            }
        }
         else {
            double partialPrice = 0.0;
            for (int i = 0; i < totalUnits && i < units.size(); i++) {
                partialPrice += units.get(i).getPrice();
            }
            return partialPrice;
         }
    }
}
