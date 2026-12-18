package ug.rental;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental {
    private final Vehicle vehicle;
    private final Customer customer;
    private final LocalDate startDate;
    private LocalDate endDate;

    public Rental(Vehicle vehicle, Customer customer, LocalDate startDate, LocalDate endDate) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle must not be null");
        }
        if (customer == null) {
            throw new IllegalArgumentException("Customer must not be null");
        }
        if (startDate == null) {
            throw new IllegalArgumentException("Start date must not be null");
        }
        if (endDate != null && endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date must not be before start date");
        }
        this.vehicle = vehicle;
        this.customer = customer;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public boolean isActive() {
        return endDate == null;
    }

    public void finish(LocalDate endDate) {
        if (endDate == null || endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date must not be before start date");
        }
        this.endDate = endDate;
    }

    public long days() {
        LocalDate end = endDate == null ? LocalDate.now() : endDate;
        long days = ChronoUnit.DAYS.between(startDate, end);
        return Math.max(1, days);
    }

    public BigDecimal totalPrice() {
        return vehicle.getPricePerDay().multiply(BigDecimal.valueOf(days()));
    }

    @Override
    public String toString() {
        return vehicle.getLicensePlate() + " rented by " + customer.getName()
                + " from " + startDate + " to " + (endDate == null ? "still out" : endDate)
                + " = " + totalPrice();
    }
}