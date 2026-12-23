package coe528project;
import java.util.ArrayList;

public class Owner {
    
    private static final Files file = new Files();
    protected static ArrayList<Book> books = new ArrayList<>();
    private static final ArrayList<Customer> customers = new ArrayList<>();
 
    
    public String getUsername() {
        return "admin";
    }
    
    public String getPassword() {
        return "admin";
    }
    
    public static void addCustomer(Customer add) {
    Files.customers.add(add);
    }
    
    public static void deleteCustomer(Customer delete) {
    Files.customers.remove(delete);
    }
    
    public void addBook(Book add) {
    Files.books.add(add);
    }
    
    public void deleteBook(Book delete) {
    Files.books.remove(delete);
    }
    
     public ArrayList<Customer> getCustomers(){
        return (ArrayList<Customer>) Files.customers;
    }
    
}
