package org.example;

public abstract class Accommodation extends Products{
    public String location;
    public Integer nights ;

    public Accommodation(double price, String description, String location, Integer nights) {
        super(price, description);
        this.location = location;
        this.nights = nights;
    }
}
