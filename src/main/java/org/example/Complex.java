package org.example;

import java.util.List;

public class Complex extends Accommodation {
    public List<House> units;

    public Complex(double price, String description, String location, Integer nights, List<House> units) {
        super(price, description, location, nights);
        this.units = units;
    }

    @Override
    public double getPrice() {
        return calculatePrice(units.size());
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
