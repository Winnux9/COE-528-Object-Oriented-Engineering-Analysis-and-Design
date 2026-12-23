package lab4;

/**
 *
 * @author Winnux Ocampo
 */

public class FoodItem extends FoodComponent {
    
    //Intialize variables
    private final String it;
    private final double price;
    
    //Constructor
    public FoodItem(String it, double price) {
    this.it = it;
    this.price = price;
    }

     //Return the price
    public double getPrice() {
        return this.price;
    }

    //Method to print the name and price
    public void print(int level) {
        for (int i = 0; i < level; i++) {
        System.out.print("\t");
        }
        System.out.println("FoodItem: " + this.it + ", " + getPrice());
    }
}
