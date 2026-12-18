package ug.rental;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RentalSystem {
    private final List<Rental> rentals = new ArrayList<>();

    public Rental rent(Vehicle vehicle, Customer customer, LocalDate startDate) {
        if (!isFree(vehicle)) {
            throw new IllegalStateException("Vehicle is already rented out: " + vehicle.getLicensePlate());
        }
        Rental rental = new Rental(vehicle, customer, startDate, null);
        rentals.add(rental);
        return rental;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public boolean isFree(Vehicle vehicle) {
        return rentals.stream()
                .noneMatch(r -> r.getVehicle().equals(vehicle) && r.isActive());
    }

    public boolean isRentedOut(Vehicle vehicle) {
        return !isFree(vehicle);
    }

    public BigDecimal totalForCustomer(Customer customer) {
        return rentals.stream()
                .filter(r -> r.getCustomer().equals(customer))
                .map(Rental::totalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<Rental> lastFiveRentals(Vehicle vehicle) {
        return rentals.stream()
                .filter(r -> r.getVehicle().equals(vehicle))
                .sorted(Comparator.comparing(Rental::getStartDate).reversed())
                .limit(5)
                .toList();
    }
}