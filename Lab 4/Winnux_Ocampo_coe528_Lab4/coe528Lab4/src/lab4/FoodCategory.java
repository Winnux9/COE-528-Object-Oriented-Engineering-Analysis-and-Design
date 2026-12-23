package lab4;

/**
 *
 * @author Winnux Ocampo
 */

import java.util.ArrayList;

public class FoodCategory extends FoodComponent {
    
    //Intialize arraylist and variables
    private ArrayList<FoodComponent> category;
    private final String cat;
    
    //Constructor
    public FoodCategory(String cat) {
    this.category = new ArrayList<FoodComponent>();
    this.cat = cat;
    }
    
    //Add method
    public void add(FoodComponent fc) {
    category.add(fc);
    }
    
    //Remove method
    public void remove(FoodComponent fc) {
        category.remove(fc);
    }

    //Method to return sum of all prices
    public double getPrice() {
        double total = 0;
        for(FoodComponent price : category)
            {
            total += price.getPrice();
            }
        return total;
    }

    //Method to print the name, cummulative price, and its food components
    public void print(int level) {
        for (int i = 0; i < level; i++) {
        System.out.print("\t");
        }
        System.out.println("FoodCategory (" + this.cat + ", " + getPrice() + ") contains:");
        level++;
        
        for(FoodComponent component : category){
        component.print(level);
        }
    }  
}
