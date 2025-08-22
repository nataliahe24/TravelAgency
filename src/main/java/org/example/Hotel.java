package org.example;

public class Hotel extends Accommodation{
    public String hotelName;
    public Integer stars;

    public Hotel(double price, String description, String location, Integer nights, Integer stars, String hotelName) {
        super(price, description, location, nights);
        this.stars = stars;
        this.hotelName = hotelName;
    }

    public Integer getStars() {
        return stars;
    }

    @Override
    public double getPrice() {
        if (this.stars == null || this.nights == null) {
            return 0.0;
        }
    
        return (this.stars * 10000.0 * this.nights);
    }
}

