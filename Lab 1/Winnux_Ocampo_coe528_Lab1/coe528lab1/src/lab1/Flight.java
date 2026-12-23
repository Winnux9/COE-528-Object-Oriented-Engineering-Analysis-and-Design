package lab1;

/**
 *
 * @author Winnux Ocampo
 */

public class Flight {
    //Instance Variables
    private int flightNumber, capacity, numberOfSeatsLeft;
    private String origin, destination, departureTime;
    private double originalPrice;
    
    //Constructor
    public Flight(int flightNumber, String origin, String destination, String departureTime, int capacity, double originalPrice){
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.capacity = capacity;
        this.originalPrice = originalPrice;
        numberOfSeatsLeft = capacity;
        
        //Checks if origin is same as destination
        if (origin.equals(destination)) {
        throw new IllegalArgumentException("Origin cannot equal Destination.");
        }
        
    }
    
    //Gets the flight number
    public int getFlightNumber() {
    return flightNumber;
    }

    //Sets the flight number
    public void setFlightNumber(int flightNumber) {
    this.flightNumber = flightNumber;
    }
    
    //Gets the origin
    public String getOrigin() {
    return origin;
    }

    //Sets the origin
    public void setOrigin(String origin) {
    this.origin = origin;
    }
  
    //Gets the destination
    public String getDestination() {
    return destination;
    }

    //Sets the destination
    public void setDestination(String destination) {
    this.destination = destination;
    }
  
    //Gets the departure time
    public String getDepartureTime() {
    return departureTime;
    }

    //Sets the departure time
    public void setDepartureTime(String departureTime) {
    this.departureTime = departureTime;
    }
  
    //Gets the capaicty
    public int getCapacity() {
    return capacity;
    }

    //Sets the capacity
    public void setCapacity(int capacity) {
    this.capacity = capacity;
    }
  
    //Gets the number of seats left
    public int getNumberOfSeatsLeft() {
    return numberOfSeatsLeft;
    }

    //Sets the number of seats left
    public void setNumberOfSeatsLeft(int numberOfSeatsLeft) {
    this.numberOfSeatsLeft = numberOfSeatsLeft;
    }
  
    //Gets the original price
    public double getOriginalPrice() {
    return originalPrice;
    }

    //Sets the original price
    public void setOriginalPrice(double originalPrice) {
    this.originalPrice = originalPrice;
    }
  
    //Method to book an availiable seat if any
    public boolean bookASeat() {
    if (this.numberOfSeatsLeft > 0) {
        this.numberOfSeatsLeft--;
        return true;
        }
    return false;
    }
  
    @Override
    public String toString() {
    return("Flight " + this.flightNumber + ", " + this.origin + " to " + this.destination + ", " 
        + this.departureTime + ", Original Price:" + this.originalPrice + "$");
    }

}
