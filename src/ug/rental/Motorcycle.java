package ug.rental;

import java.math.BigDecimal;

public class Motorcycle extends Vehicle {
    public Motorcycle(String licensePlate, String colour, BigDecimal pricePerDay) {
        super(licensePlate, colour, pricePerDay);
    }

    @Override
    public String type() {
        return "Motorcycle";
    }
}