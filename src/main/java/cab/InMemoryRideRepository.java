/*
 * InMemoryRideRepository stores customer rides temporarily.
 * It provides rides based on the customer's user ID.
 */

package cab;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryRideRepository implements RideRepository {

    private Map<String, List<Ride>> rideData = new HashMap<>();

    // Add a ride for a particular customer
    public void addRide(String userId, Ride ride) {

        rideData.putIfAbsent(userId, new ArrayList<Ride>());

        rideData.get(userId).add(ride);
    }

    // Retrieve all rides belonging to a customer
    public List<Ride> getRides(String userId) {

        return new ArrayList<Ride>(
                rideData.getOrDefault(userId, new ArrayList<Ride>())
        );
    }
}