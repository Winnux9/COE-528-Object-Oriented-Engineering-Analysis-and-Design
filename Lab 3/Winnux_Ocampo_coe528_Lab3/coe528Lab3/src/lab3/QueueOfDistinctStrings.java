package lab3;

/**
 *
 * @author Winnux Ocampo
 */
import java.util.ArrayList;

public class QueueOfDistinctStrings {
    // Overview: QueueOfDistinctStrings are mutable, bounded
    // collection of distinct strings that operate in
    // FIFO (First-In-First-Out) order.
    
    // The abstraction function is:
    // for all integer i:
    // The AF is: AF(c): (c.items.get(i) | 0 <= i < c.items.size()) &&
    // (c.items.get(0) | c.items.get(c.items.size() - 1))
    
    
    
    // The rep invariant is:
    // for all integer i, c.items.get(i) != null &&
    // c.items.size() != 0 &&
    // for all integers i and j,
    // (0 <= i < j < c.items.size() =>
    // c.items.get(i) != c.items.get(j)
    
    
    
    //the rep
    private ArrayList<String> items;
    
    // constructor
    public QueueOfDistinctStrings () {
        // EFFECTS: Creates a new QueueOfDistinctStrings object
        items = new ArrayList<String>();
    }
    
    
    // MODIFIES: this
    // EFFECTS: Appends the element at the end of the queue
    //          if the element is not in the queue, otherwise
    //          does nothing.
    
    public void enqueue(String element) throws Exception {
        if(element == null) throw new Exception();
        if(false == items.contains(element))
            items.add(element);
    }
    
    
    public String dequeue() throws Exception {
        // MODIFIES: this
        // EFFECTS: Removes an element from the front of the queue
        if (items.size() == 0) throw new Exception();
        return items.remove(0);
    }
    
    
    
    public boolean repOK() {
        // EFFECTS: Returns true if the rep invariant holds for this
        // object; otherwise returns false
        
        //Loop to check if any element is null
        for (int i = 0; i < items.size(); i++){
        if (items.get(i) == null) return false;
        }
        
        //Check if arraylist size is equal to zero
        if (items.size() == 0) return false;
        
        //Check for any duplicates in arraylist
        for (int i = 0; i < items.size(); i++){
        for (int j = i + 1; j < items.size(); j++){
        if (items.get(i).equals(items.get(j))) return false;
        }
        }

        return true;
    }
    
    
    
    public String toString() {
        // EFFECTS: Returns a string that contains the strings in the
        // queue, the front element and the end element.
        // Implements the abstraction function.
        return("All the strings: " + items + "\nFront Element: " + items.get(0)
        + "\nEnd Element: " + items.get(items.size() - 1));
    }

    
    
    public static void main(String[] args) throws Exception { 
        QueueOfDistinctStrings test = new QueueOfDistinctStrings();
        
        //Sample to call operations and methods to test
        test.enqueue("ce");
        test.enqueue("ab");
        test.enqueue("cd");
        test.enqueue("ae");
        test.enqueue("bd");
        test.dequeue();
        System.out.println("Check if the rep invariant holds for this object: " + test.repOK());
        System.out.println();
        System.out.println(test.toString());
    }
}
