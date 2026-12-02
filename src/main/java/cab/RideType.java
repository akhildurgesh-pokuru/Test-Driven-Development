/*
 * RideType defines the categories of cab rides.
 * Each category has its own cost per kilometer,
 * cost per minute, and minimum fare.
 */

package cab;

public enum RideType {

    NORMAL(10, 1, 5),
    PREMIUM(15, 2, 20);

    private final double costPerKm;
    private final double costPerMinute;
    private final double minimumFare;

    RideType(double costPerKm, double costPerMinute,
             double minimumFare) {

        this.costPerKm = costPerKm;
        this.costPerMinute = costPerMinute;
        this.minimumFare = minimumFare;
    }

    public double getCostPerKm() {
        return costPerKm;
    }

    public double getCostPerMinute() {
        return costPerMinute;
    }

    public double getMinimumFare() {
        return minimumFare;
    }
}