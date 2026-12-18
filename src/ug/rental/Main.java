package ug.rental;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Vehicle car = new Car("UAX 123A", "White", new BigDecimal("50000"));
        Vehicle truck = new Truck("UBB 456B", "Blue", new BigDecimal("120000"));
        Vehicle motorcycle = new Motorcycle("UCC 789C", "Red", new BigDecimal("20000"));

        Customer prosper = new Customer("Prosper", "Kampala", 25);
        Customer amina = new Customer("Amina", "Kampala", 30);

        RentalSystem system = new RentalSystem();

        // 6 old finished rentals for the car, 2 days each = 100000 each
        system.addRental(new Rental(car, prosper, LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 3)));
        system.addRental(new Rental(car, amina, LocalDate.of(2026, 11, 5), LocalDate.of(2026, 11, 7)));
        system.addRental(new Rental(car, prosper, LocalDate.of(2026, 11, 10), LocalDate.of(2026, 11, 12)));
        system.addRental(new Rental(car, amina, LocalDate.of(2026, 11, 15), LocalDate.of(2026, 11, 17)));
        system.addRental(new Rental(car, prosper, LocalDate.of(2026, 11, 20), LocalDate.of(2026, 11, 22)));
        system.addRental(new Rental(car, amina, LocalDate.of(2026, 11, 25), LocalDate.of(2026, 11, 27)));

        System.out.println(car);
        System.out.println(truck);
        System.out.println(motorcycle);
        System.out.println();

        // Feature 1: free or rented out?
        System.out.println("Car free? " + system.isFree(car));
        System.out.println("Motorcycle free before rent? " + system.isFree(motorcycle));

        Rental active = system.rent(motorcycle, amina, LocalDate.of(2026, 12, 18));
        System.out.println("Motorcycle free after rent? " + system.isFree(motorcycle));
        System.out.println("Motorcycle rented out? " + system.isRentedOut(motorcycle));
        System.out.println(active);
        System.out.println();

        // Feature 2: total rental price for customer
        // Prosper rented car 3 times, 100000 each = 300000
        System.out.println("Total for Prosper: " + system.totalForCustomer(prosper));
        System.out.println();

        // Feature 3: max last 5 rentals per vehicle
        System.out.println("Last 5 rentals for car:");
        system.lastFiveRentals(car).forEach(System.out::println);
    }
}