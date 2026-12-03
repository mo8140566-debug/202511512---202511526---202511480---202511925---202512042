//Question 5(b)
public class Main5 {

    public static void main(String[] args) {

        Circle c1 = new Circle(5);

        Square s1 = new Square(4);

        Triangle t1 = new Triangle(6, 8);

        System.out.println("Circle Area: " + c1.area());
        System.out.println("Circle Name: " + c1.name());
        System.out.println("Square Area: " + s1.area());
        System.out.println("Square Name: " + s1.name());
        System.out.println("Triangle Area: " + t1.area());
        System.out.println("Triangle Name: " + t1.name());
    }
}