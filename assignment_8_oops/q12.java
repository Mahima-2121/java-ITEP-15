class Airplane {
    private String flightNumber;
    private String destination;
    private String departureTime;
    private boolean delayed;

    // Constructor
    public Airplane(String flightNumber, String destination, String departureTime) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.delayed = false;  // default = on time
    }

    // Method to check flight status
    public void checkStatus() {
        if (delayed) {
            System.out.println("Flight " + flightNumber + " to " + destination 
                               + " scheduled at " + departureTime + " is DELAYED.");
        } else {
            System.out.println("Flight " + flightNumber + " to " + destination 
                               + " scheduled at " + departureTime + " is ON TIME.");
        }
    }

    // Method to set delay
    public void setDelay(boolean status) {
        this.delayed = status;
    }

    // Method to display flight details
    public void displayFlight() {
        System.out.println("Flight Number: " + flightNumber);
        System.out.println("Destination: " + destination);
        System.out.println("Departure Time: " + departureTime);
        System.out.println("Status: " + (delayed ? "Delayed" : "On Time"));
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Airplane flight1 = new Airplane("AI202", "New York", "10:30 AM");
        Airplane flight2 = new Airplane("BA305", "London", "03:15 PM");

        // Initially check status
        flight1.checkStatus();
        flight2.checkStatus();

        // Delay one flight
        flight2.setDelay(true);

        // Check again
        flight1.checkStatus();
        flight2.checkStatus();

        // Show details
        flight1.displayFlight();
        flight2.displayFlight();
    }
}