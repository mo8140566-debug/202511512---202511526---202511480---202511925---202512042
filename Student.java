//Question 3 (a)
//Encapsulation is the process of hiding data inside a class and allowing
// access to it through public methods such as getters and setters.
//Two benefits:
//Data protection: It protects data from being accessed or modified directly.
//Data validation: It allows checking values before changing the data.

//Question 3(b, c)
public class Student {

    private String name;
    private int age;
    private double grade;

    public Student(String name, int age, double grade) {
        setName(name);
        setAge(age);
        setGrade(grade);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGrade() {
        return grade;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid name");
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 5 || age > 100) {
            throw new IllegalArgumentException("Invalid age");
        }
        this.age = age;
    }

    public void setGrade(double grade) {
        if (grade < 0 || grade > 20) {
            throw new IllegalArgumentException("Invalid grade");
        }
        this.grade = grade;
    }

    public boolean isPassing() {
        return grade >= 10;
    }
}

//Question 3(d)
//Removing the setter for name makes the class safer because the name cannot
// be changed after creating the Student object.
//This prevents unauthorized or accidental changes to the student's name.