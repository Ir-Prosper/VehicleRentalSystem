# Vehicle Rental System

I built a small vehicle rental system in Java.
Package: `ug.rental`

## Design

`Vehicle` is an abstract parent class with license plate, colour and price per day.
`Car`, `Truck` and `Motorcycle` extend `Vehicle` and each returns its own type.

`Customer` has name, address and age. Age must be at least 18.

`Rental` connects one vehicle and one customer with a start date and an end date.
If the end date is null, the vehicle is still out.
Total price is days multiplied by price per day. Minimum charge is 1 day.
I used `BigDecimal` for money.

`RentalSystem` keeps all rentals in a list.

## Features

1. Check if a vehicle is free or rented out
   `isFree` checks if there is no active rental for that vehicle.
   `rent` refuses to rent a vehicle that is already out.

2. Calculate total rental price for a customer
   `totalForCustomer` filters rentals for that customer and adds their total prices.

3. List maximum last 5 rentals per vehicle
   `lastFiveRentals` filters by vehicle, sorts by start date newest first, and limits to 5.

## How to run

Run `Main.java` in package `ug.rental`.

## Output

```text
Car UAX 123A (White) - 50000 per day
Truck UBB 456B (Blue) - 120000 per day
Motorcycle UCC 789C (Red) - 20000 per day

Car free? true
Motorcycle free before rent? true
Motorcycle free after rent? false
Motorcycle rented out? true
UCC 789C rented by Amina from 2026-12-18 to still out = 20000

Total for Prosper: 300000

Last 5 rentals for car:
UAX 123A rented by Amina from 2026-11-25 to 2026-11-27 = 100000
UAX 123A rented by Prosper from 2026-11-20 to 2026-11-22 = 100000
UAX 123A rented by Amina from 2026-11-15 to 2026-11-17 = 100000
UAX 123A rented by Prosper from 2026-11-10 to 2026-11-12 = 100000
UAX 123A rented by Amina from 2026-11-05 to 2026-11-07 = 100000