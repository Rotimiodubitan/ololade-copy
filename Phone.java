// Phone class extends Gadget, meaning it inherits all properties and methods from Gadget
public class Phone extends Gadget {

    // Variable to store the phone's available credit (in minutes)
    private int credit;

    // Variable to store the phone number
    private String phoneNumber;

    // Constructor to initialize both Gadget and Phone attributes
    public Phone(String model, double price, double weight, String size, int credit, String phoneNumber) {
        super(model, price, weight, size); // Call the constructor of the parent class (Gadget)
        this.credit = credit;              // Assign credit value
        this.phoneNumber = phoneNumber;    // Assign phone number
    }

    // Getter method to return the current credit
    public int getCredit() {
        return credit;
    }

    // Getter method to return the phone number
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Method to simulate making a phone call
    public String makeCall(String numberToCall, int duration) {

        // Check if the phone number to call is null or empty
        if (numberToCall == null || numberToCall.trim().equals("")) {
            return "Error: phone number to call cannot be empty.";
        }

        // Check if the duration is valid
        if (duration <= 0) {
            return "Error: duration must be greater than 0.";
        }

        // Check if there is enough credit to make the call
        if (credit >= duration) {

            // Deduct the call duration from the credit
            credit = credit - duration;

            // Return success message
            return "Calling " + numberToCall +
                   "\nDuration: " + duration + " minute(s)" +
                   "\nRemaining credit: " + credit + " minute(s)";
        } else {

            // Return error message if not enough credit
            return "Error: not enough credit." +
                   "\nAvailable credit: " + credit + " minute(s)";
        }
    }

    // Override display method to include phone-specific details
    @Override
    public void display() {
        super.display(); // Call display method from Gadget class
        System.out.println("Phone Number: " + phoneNumber); // Print phone number
        System.out.println("Credit: " + credit);            // Print credit
    }

    // Override toString method to return a string representation including phone details
    @Override
    public String toString() {
        return super.toString() +
               ", Phone Number: " + phoneNumber +
               ", Credit: " + credit;
    }
}