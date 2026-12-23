package lab1;

/**
 *
 * @author Winnux Ocampo
 */
public class Ticket {
    //Instance variables
    private Passenger passenger;
    private Flight flight;
    private double price;
    private static int number;
    
    //Constructor
    public Ticket(Passenger p, Flight flight, double price){
        passenger = p;
        this.flight = flight;
        this.price = price;
    }
    
    //Gets the passengers
    public Passenger getPassenger() {
    return passenger;
    }

    //Sets the passengers
    public void setPassenger(Passenger passenger) {
    this.passenger = passenger;
    }
    
    //Gets the flight
    public Flight getFlight() {
    return flight;
    }

    //Sets the flight
    public void setFlight(Flight flight) {
    this.flight = flight;
    }
  
    //Gets the price
    public double getPrice() {
    return price;
    }

    //Sets the price
    public void setPrice(double price) {
    this.price = price;
    }
  
    //Gets ticket number
    public int getNumber() {
    return number;
    }

    //Sets ticket number
    public void setNumber(int number) {
    this.number = number;
    }
  
    @Override
    public String toString() {
    return(passenger.getName() + ", Flight " + this.flight.getFlightNumber()
        + ", " + this.flight.getOrigin() + " to " + this.flight.getDestination() + ", " 
        + this.flight.getDepartureTime() + ", Original Price:" + this.flight.getOriginalPrice()
        + "$, Ticket Price: $" + this.price);
    }
  
}
