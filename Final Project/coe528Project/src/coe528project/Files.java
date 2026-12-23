package coe528project;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Files {
    public static List<Book> books = new ArrayList<>();
    public static List<Customer> customers = new ArrayList<>();

    public static void loadAll() {
        loadBooks();
        loadCustomers();
    }

    public static void saveAll() {
        saveBooks();
        saveCustomers();
    }

    private static void loadBooks() {
        books.clear();
        try (BufferedReader br = new BufferedReader(new FileReader("books.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    String name = parts[0];
                    double price = Double.parseDouble(parts[1]);
                    books.add(new Book(name, price));
                }
            }
        } catch (IOException ignored) {}
    }

    private static void saveBooks() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("books.txt"))) {
            for (Book b : books) {
                bw.write(b.getName() + "," + b.getPrice());
                bw.newLine();
            }
        } catch (IOException ignored) {}
    }

    private static void loadCustomers() {
        customers.clear();
        try (BufferedReader br = new BufferedReader(new FileReader("customers.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String username = parts[0];
                    String password = parts[1];
                    int pts = Integer.parseInt(parts[2]);
                    Customer c = new Customer(username, password, pts);
                    c.setPoints(pts);
                    customers.add(c);
                }
            }
        } catch (IOException ignored) {}
    }

    private static void saveCustomers() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("customers.txt"))) {
            for (Customer c : customers) {
                bw.write(c.getUsername() + "," + c.getPassword() + "," + c.getPoints());
                bw.newLine();
            }
        } catch (IOException ignored) {}
    }
}
