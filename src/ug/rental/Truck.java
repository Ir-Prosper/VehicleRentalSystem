package ug.rental;

import java.math.BigDecimal;

public class Truck extends Vehicle {
    public Truck(String licensePlate, String colour, BigDecimal pricePerDay) {
        super(licensePlate, colour, pricePerDay);
    }

    @Override
    public String type() {
        return "Truck";
    }
}