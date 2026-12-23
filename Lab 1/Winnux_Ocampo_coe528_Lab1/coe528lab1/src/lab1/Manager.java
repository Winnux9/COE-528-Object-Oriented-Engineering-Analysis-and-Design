package lab1;

/**
 *
 * @author Winnux Ocampo
 */

import java.util.Scanner;
import java.util.ArrayList;

public class Manager {
    
    //Sets arraylist for flights and tickets
    ArrayList<Flight> flights;
    ArrayList<Ticket> tickets;
    
    //Constructor
    public Manager() {
        flights = new ArrayList<>();
        tickets = new ArrayList<>();   
    }
    
    //Method to ask user to create flights
    public void createFlights() {
        Scanner userInput = new Scanner(System.in);
        
        //Asks user how many flights to create
        System.out.println("How many flights do you want to create?");
        int counter = userInput.nextInt();
        
        //Will ask to create how many flights was created
        while (counter != 0){
        System.out.println("\nEnter flight information:");
        
        int flightNumber = userInput.nextInt();
        userInput.nextLine();
        String origin = userInput.nextLine();
        String destination = userInput.nextLine();
        String departureTime = userInput.nextLine();
        int capacity = userInput.nextInt();
        double originalPrice = userInput.nextDouble();
        
        flights.add(new Flight(flightNumber, origin, destination, departureTime, capacity, originalPrice));
        
        counter--;
        }
    }
    
    //Method to display the availiable flights
    public void displayAvailableFlights(String origin, String destination) {
        for (Flight flight : flights){
            if ((flight.getOrigin().equals(origin)) && (flight.getDestination().equals(destination))){
                if (flight.getNumberOfSeatsLeft() > 0) {
                System.out.println("\nAvailiable flights from " + origin + " to " + destination + ": " + flight + "\n");
                }
            }
        }
    }
    
    //Method to get flight from specific flight number
    public Flight getFlight(int flightNumber) {
        for (Flight flight : flights){
        if (flight.getFlightNumber() == flightNumber) {
            return flight;
            }
        }
        return null;
    }
    
    //Method to book a seat, if availiable
    public void bookSeat(int flightNumber, Passenger p) {
        for (Flight flight : flights){
        if (flight == getFlight(flightNumber)) {
            if (flight.getNumberOfSeatsLeft() > 0) {
                tickets.add(new Ticket(p, flight, p.applyDiscount(flight.getOriginalPrice())));
                flight.setNumberOfSeatsLeft(flight.getNumberOfSeatsLeft() - 1);
            }
        }
        }
        //Prints out updated list of tickets
        System.out.println(tickets);
    }
    
    public static void main(String[] args) {
        Manager manager = new Manager();
        Member M1 = new Member("James", 67, 6);
        Member M2 = new Member("Tanya", 21, 2);
        NonMember nM1 = new NonMember("Betty", 86);
        NonMember nM2 = new NonMember("Gary", 32);
        
        manager.createFlights();
        
        manager.displayAvailableFlights("Toronto", "Kolkata");
        
        manager.getFlight(1030);
        
        manager.bookSeat(1030, M1);
        manager.bookSeat(1030, M2);
        manager.bookSeat(1030, nM1);
        manager.bookSeat(1030, nM2);
        
    }
 
}
