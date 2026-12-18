package ug.rental;
import java.math.BigDecimal;

public class Car extends Vehicle {
    public Car (String licensePlate, String colour, BigDecimal pricePerDay ){
        super (licensePlate, colour, pricePerDay);
    }
    @Override
    public String type(){
        return "Car";
    }
}
