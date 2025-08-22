package org.example;

public class House extends Accommodation{
    public Integer environments;

    public House(double price, String description, String location, Integer nights, Integer environments) {
        super(price, description, location, nights);
        this.environments = environments;
    }

    @Override
    public double getPrice() {
        if (this.environments == null || this.nights == null) {
            return 0.0;
        }
        else if (this.environments == 1) {
            return 15000.0 * this.nights;
        }
        else if (this.environments >= 2 && this.environments <= 4) {
            return 30000.0 * this.nights;
        }
        else {
            return 50000.0 * this.nights;
        }
    }
}
