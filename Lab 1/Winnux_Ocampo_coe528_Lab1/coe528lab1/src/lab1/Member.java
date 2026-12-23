package lab1;

/**
 *
 * @author Winnux Ocampo
 */
public class Member extends Passenger{
    //Instance variable
    private int yearsOfMembership;

    //Constructor
    public Member(String name, int age, int yearsOfMembership) {
        super(name, age);
        this.yearsOfMembership = yearsOfMembership;
    }
    
    //Method to apply discount if they are a member
    @Override
    public double applyDiscount(double p) {
    if (yearsOfMembership > 5) {
        return p*0.5;
        } else if (yearsOfMembership <= 5 || yearsOfMembership > 1){
        return p*0.9;
        } else {
        return p;
        }
    }
    
}
