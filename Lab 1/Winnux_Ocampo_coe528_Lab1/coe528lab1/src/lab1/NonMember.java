package lab1;

/**
 *
 * @author Winnux Ocampo
 */
public class NonMember extends Passenger{
    
    //Constructor
    public NonMember(String name, int age) {
        super(name, age);
    }
    
    //Method to apply discount if they are a nonmember
    @Override
    public double applyDiscount(double p) {
    if (age > 65) {
        return p*0.9;
        } else {
        return p;
        }
    }
    
}
