package ug.rental;
import java.math.BigDecimal;

public abstract class Vehicle {
    private final String licensePlate;
    private final String colour;
    private final BigDecimal pricePerDay;

    protected Vehicle(String licensePlate, String colour, BigDecimal pricePerDay){
        if(licensePlate == null || licensePlate.isBlank()){
            throw new IllegalArgumentException("License plate must not be blank");
        }
        if (colour == null || colour.isBlank()){
            throw new IllegalArgumentException("Colour must not be blank");
        }
        if (pricePerDay == null || pricePerDay.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Price per day must be greater than zero");
        }
        this.licensePlate = licensePlate;
        this.colour = colour;
        this.pricePerDay = pricePerDay;
    }
    public String getLicensePlate(){
        return licensePlate;
    }
    public String getColour(){
        return colour;
    }
    public BigDecimal getPricePerDay(){
        return pricePerDay;
    }
    public abstract String type();

    @Override
    public String toString(){
        return type() + " " + licensePlate + " (" + colour + ") - " + pricePerDay + " per day";
    }

}
