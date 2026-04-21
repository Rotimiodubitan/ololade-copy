// MP3 class extends Gadget, meaning it inherits all properties and methods from Gadget
public class MP3 extends Gadget {

    // Variable to store available memory for the MP3 device
    private int availableMemory;

    // Constructor to initialize both Gadget and MP3 attributes
    public MP3(String model, double price, double weight, String size, int availableMemory) {
        super(model, price, weight, size); // Call parent (Gadget) constructor
        this.availableMemory = availableMemory; // Assign available memory
    }

    // Getter method to return available memory
    public int getAvailableMemory() {
        return availableMemory;
    }

    // Method to simulate downloading music (reduces available memory)
    public String downloadMusic(int amount) {

        // Check if the download amount is valid
        if (amount <= 0) {
            return "Error: download amount must be greater than 0.";
        }

        // Check if there is enough memory available
        if (availableMemory >= amount) {

            // Reduce available memory by the download amount
            availableMemory = availableMemory - amount;

            // Return success message
            return "Downloaded " + amount + " unit(s)" +
                   "\nAvailable memory now: " + availableMemory + " unit(s)";
        } else {

            // Return error message if not enough memory
            return "Error: not enough available memory." +
                   "\nAvailable memory: " + availableMemory + " unit(s)";
        }
    }

    // Method to simulate deleting music (increases available memory)
    public String deleteMusic(int amount) {

        // Check if the delete amount is valid
        if (amount <= 0) {
            return "Error: delete amount must be greater than 0.";
        }

        // Increase available memory
        availableMemory = availableMemory + amount;

        // Return confirmation message
        return "Deleted " + amount + " unit(s)" +
               "\nAvailable memory now: " + availableMemory + " unit(s)";
    }

    // Override display method to include MP3-specific details
    @Override
    public void display() {
        super.display(); // Call display method from Gadget class
        System.out.println("Available Memory: " + availableMemory); // Print available memory
    }

    // Override toString method to include MP3-specific information
    @Override
    public String toString() {
        return super.toString() +
               ", Available Memory: " + availableMemory;
    }
}