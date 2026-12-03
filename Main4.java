//Question 4
public class Main4 {
    public static void main(String[] args){
        Employee emp = new Employee("Manar", 10000);
        Manager manager = new Manager("Ahmed", 20000, 500);
        Intern intern = new Intern("Laila", 5000);
        emp.describe();
        manager.describe();
        intern.describe();
    }
}
