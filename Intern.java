//Question 4(e)
public class Intern extends Employee {
    public Intern(String name, double baseSalary){
        super(name, baseSalary);
    }

    @Override 
    public double monthlyPay(){
        return baseSalary / 2;
    }
}

//Why is override useful?
//The override annotation tells java that a method is intended
//to override a method in the parent class.
//It is useful because: 1-It helps detect errors in method names
//and parameters. 2-It improves code readability. 3-It makes the
//programmer's intention clear.
