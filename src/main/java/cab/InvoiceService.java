/*
 * InvoiceService generates invoices for individual customers.
 * It retrieves customer rides from the repository and calculates the bill.
 */

package cab;

public class InvoiceService {

    private RideRepository rideRepository;
    private InvoiceGenerator invoiceGenerator;

    public InvoiceService(RideRepository rideRepository) {

        this.rideRepository = rideRepository;
        this.invoiceGenerator = new InvoiceGenerator();
    }

    // Step 4: Generate invoice using the customer's user ID
    public Invoice getInvoice(String userId) {

        // Retrieve all rides belonging to the customer
        return invoiceGenerator.generateInvoice(
                rideRepository.getRides(userId)
        );
    }
}