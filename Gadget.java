// Gadget class represents a general electronic device with basic properties
public class Gadget {

    // Variable to store the model name of the gadget
    private String model;

    // Variable to store the price of the gadget
    private double price;

    // Variable to store the weight of the gadget
    private double weight;

    // Variable to store the size description of the gadget
    private String size;

    // Constructor to initialize all gadget attributes
    public Gadget(String model, double price, double weight, String size) {
        this.model = model;   // Assign model value
        this.price = price;   // Assign price value
        this.weight = weight; // Assign weight value
        this.size = size;     // Assign size value
    }

    // Getter method to return the model name
    public String getModel() {
        return model;
    }

    // Getter method to return the price
    public double getPrice() {
        return price;
    }

    // Getter method to return the weight
    public double getWeight() {
        return weight;
    }

    // Getter method to return the size
    public String getSize() {
        return size;
    }

    // Method to display gadget details in the console
    public void display() {
        System.out.println("model=" + model);   // Print model
        System.out.println("price=" + price);   // Print price
        System.out.println("weight=" + weight); // Print weight
        System.out.println("size=" + size);     // Print size
    }

    // Override toString method to return a formatted string representation of the object
    @Override
    public String toString() {
        return "Gadget{model='" + model + "', price='" + price
                + "', weight='" + weight + "', size='" + size + "'}";
    }
}