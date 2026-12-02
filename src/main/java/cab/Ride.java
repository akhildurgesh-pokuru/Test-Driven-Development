/*
 * Ride stores the details of an individual cab journey.
 * It contains distance, time, and the selected ride category.
 */

package cab;

public class Ride {

    private double distance;
    private int time;
    private RideType rideType;

    public Ride(double distance, int time, RideType rideType) {

        if (distance < 0 || time < 0 || rideType == null) {
            throw new IllegalArgumentException("Invalid ride details");
        }

        this.distance = distance;
        this.time = time;
        this.rideType = rideType;
    }

    public double getDistance() {
        return distance;
    }

    public int getTime() {
        return time;
    }

    public RideType getRideType() {
        return rideType;
    }
}