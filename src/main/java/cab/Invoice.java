/*
 * Invoice represents the final monthly bill of a customer.
 * It stores ride count, total fare, and average fare.
 */

package cab;

public class Invoice {

    private int totalRides;
    private double totalFare;
    private double averageFare;

    public Invoice(int totalRides, double totalFare) {

        this.totalRides = totalRides;
        this.totalFare = totalFare;

        // Avoid division by zero when there are no rides
        if (totalRides == 0) {
            this.averageFare = 0;
        } else {
            this.averageFare = totalFare / totalRides;
        }
    }

    public int getTotalRides() {
        return totalRides;
    }

    public double getTotalFare() {
        return totalFare;
    }

    public double getAverageFare() {
        return averageFare;
    }

    public void displayInvoice() {

        System.out.println("----- CAB INVOICE -----");
        System.out.println("Total Rides: " + totalRides);
        System.out.println("Total Fare: Rs. " + totalFare);
        System.out.println("Average Fare: Rs. " + averageFare);
    }
}