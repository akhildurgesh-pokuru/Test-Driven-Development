/*
 * InvoiceGeneratorTest contains JUnit test cases for the cab application.
 * It tests single rides, multiple rides, invoices, user ride retrieval,
 * and Normal and Premium ride calculations.
 */

package cab;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.List;

public class InvoiceGeneratorTest {

    InvoiceGenerator generator = new InvoiceGenerator();

    // STEP 1: Test fare calculation for a single Normal ride

    @Test
    public void testNormalRideFare() {

        Ride ride = new Ride(2, 5, RideType.NORMAL);

        double fare = generator.calculateFare(ride);

        // 2 * 10 + 5 * 1 = 25
        assertEquals(25.0, fare, 0.001);
    }

    // Test minimum fare for Normal ride

    @Test
    public void testNormalRideMinimumFare() {

        Ride ride = new Ride(0.1, 1, RideType.NORMAL);

        double fare = generator.calculateFare(ride);

        // Calculated fare is 2, but minimum fare is 5
        assertEquals(5.0, fare, 0.001);
    }

    // STEP 2: Test multiple ride fare calculation

    @Test
    public void testMultipleRidesFare() {

        Ride ride1 = new Ride(2, 5, RideType.NORMAL);
        Ride ride2 = new Ride(3, 10, RideType.NORMAL);

        List<Ride> rides = Arrays.asList(ride1, ride2);

        double totalFare = generator.calculateTotalFare(rides);

        // Ride 1 = 25, Ride 2 = 40, Total = 65
        assertEquals(65.0, totalFare, 0.001);
    }

    // STEP 3: Test enhanced invoice

    @Test
    public void testEnhancedInvoice() {

        Ride ride1 = new Ride(2, 5, RideType.NORMAL);
        Ride ride2 = new Ride(3, 10, RideType.NORMAL);

        List<Ride> rides = Arrays.asList(ride1, ride2);

        Invoice invoice = generator.generateInvoice(rides);

        assertEquals(2, invoice.getTotalRides());
        assertEquals(65.0, invoice.getTotalFare(), 0.001);
        assertEquals(32.5, invoice.getAverageFare(), 0.001);
    }

    // STEP 4: Test invoice service using user ID

    @Test
    public void testInvoiceService() {

        InMemoryRideRepository repository =
                new InMemoryRideRepository();

        repository.addRide(
                "USER101",
                new Ride(2, 5, RideType.NORMAL)
        );

        repository.addRide(
                "USER101",
                new Ride(3, 10, RideType.NORMAL)
        );

        InvoiceService service = new InvoiceService(repository);

        Invoice invoice = service.getInvoice("USER101");

        assertEquals(2, invoice.getTotalRides());
        assertEquals(65.0, invoice.getTotalFare(), 0.001);
        assertEquals(32.5, invoice.getAverageFare(), 0.001);
    }

    // STEP 5: Test Premium ride fare

    @Test
    public void testPremiumRideFare() {

        Ride ride = new Ride(2, 5, RideType.PREMIUM);

        double fare = generator.calculateFare(ride);

        // 2 * 15 + 5 * 2 = 40
        assertEquals(40.0, fare, 0.001);
    }

    // Test minimum fare for Premium ride

    @Test
    public void testPremiumMinimumFare() {

        Ride ride = new Ride(0.5, 1, RideType.PREMIUM);

        double fare = generator.calculateFare(ride);

        // Calculated fare is 9.5, but minimum fare is 20
        assertEquals(20.0, fare, 0.001);
    }

    // Test invoice when customer has no rides

    @Test
    public void testEmptyInvoice() {

        List<Ride> rides = Arrays.asList();

        Invoice invoice = generator.generateInvoice(rides);

        assertEquals(0, invoice.getTotalRides());
        assertEquals(0.0, invoice.getTotalFare(), 0.001);
        assertEquals(0.0, invoice.getAverageFare(), 0.001);
    }

    // Test invalid ride details

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidRide() {

        new Ride(-2, 5, RideType.NORMAL);
    }
}