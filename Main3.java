//Question 3
public class Main3 {

    public static void main(String[] args) {

        Student student = new Student("Manar", 20, 19.90);

        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Grade: " + student.getGrade());
        System.out.println("Passing: " + student.isPassing());
    }
}