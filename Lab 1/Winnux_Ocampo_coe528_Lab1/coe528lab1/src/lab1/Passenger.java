package lab1;

/**
 *
 * @author Winnux Ocampo
 */
public abstract class Passenger {
    public String name;
    public int age;
    
    //Constructor
    public Passenger(String name, int age){
        this.name = name;
        this.age = age;
    }
    
    //Gets the name
    public String getName() {
    return name;
    }

    //Sets the name
    public void setName(String name) {
    this.name = name;
    }
    
    //Gets the age
    public int getAge() {
    return age;
    }

    //Sets the age
    public void setAge(int age) {
    this.age = age;
    }
    
    //Method to give discount depending on if they are a member or nonmember
    public abstract double applyDiscount(double p);
       
}
