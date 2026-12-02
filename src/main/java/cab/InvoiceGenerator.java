/*
 * InvoiceGenerator calculates individual and multiple ride fares.
 * It also generates an invoice with total rides and average fare.
 */

package cab;

import java.util.List;

public class InvoiceGenerator {

    // Step 1 and Step 5: Calculate fare for one ride
    public double calculateFare(Ride ride) {

        RideType type = ride.getRideType();

        // Calculate distance and time charges
        double fare = (ride.getDistance() * type.getCostPerKm())
                + (ride.getTime() * type.getCostPerMinute());

        // Apply minimum fare
        return Math.max(fare, type.getMinimumFare());
    }

    // Step 2: Calculate total fare for multiple rides
    public double calculateTotalFare(List<Ride> rides) {

        double totalFare = 0;

        for (Ride ride : rides) {
            totalFare += calculateFare(ride);
        }

        return totalFare;
    }

    // Step 3: Generate enhanced invoice
    public Invoice generateInvoice(List<Ride> rides) {

        double totalFare = calculateTotalFare(rides);

        return new Invoice(rides.size(), totalFare);
    }
}