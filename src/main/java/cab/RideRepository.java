/*
 * RideRepository defines the contract for retrieving rides.
 * It allows the invoice service to obtain rides using a user ID.
 */

package cab;

import java.util.List;

public interface RideRepository {

    List<Ride> getRides(String userId);
}