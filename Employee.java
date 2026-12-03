//Question 4(a)
//Static field: Belongs to the class, not individual objects. Shared by all objects of the class.
//Can be accessed using the class name.
//Instance field: Belongs to an individual object. Each object has its own copy. Accessed through an object.

//Question 4(b)
//The keyword super refers to the immediate parent class.
//1-In a constructor: it calls the constructor of the parent class.
//Example: super(name, baseSalary);
//2-In a method: it calls method from the parent class.
//Example: super.monthlyPay();

//Question 4(c)
public class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double monthlyPay(){
        return baseSalary;
    }

    public void describe(){
        System.out.println(name + ": " + monthlyPay());
    }
}
