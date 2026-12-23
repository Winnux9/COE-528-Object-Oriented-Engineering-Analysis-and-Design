package coe528project;
 
import javafx.beans.property.SimpleBooleanProperty;

public class Customer {
    private String username;
    private String password;
    private int points;
    private String status; // "Silver" or "Gold"
    private SimpleBooleanProperty selected;

    public Customer(String username, String password, int points) {
        this.username = username;
        this.password = password;
        this.points = points;
        this.selected = new SimpleBooleanProperty(false);
    }

    // Core customer methods
    public String getStatus() {
        return (points < 1000) ? "silver" : "gold";
    }

    // Getters and setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    // Selection properties (for UI binding)
    public boolean isSelected() {
        return selected.get();
    }

    public void setSelected(boolean selected) {
        this.selected.set(selected);
    }

    public SimpleBooleanProperty selectedProperty() {
        return selected;
    }

	// Simulate earning points when buying books
    public void addPoints(double amountSpent) {
        this.points += amountSpent * 10;
        if (this.points >= 1000) {
            this.status = "Gold";
        }
	}
 
	// Redeem points to reduce cost
    public double redeemPoints(double totalCost) {
        int redeemable = this.points / 100;
        double discount = Math.min(redeemable, (int) totalCost);
        double newCost = totalCost - discount;
        this.points -= discount * 100;
        return newCost;
	}
    
}
