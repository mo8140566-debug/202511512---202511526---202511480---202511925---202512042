//Question 5(c)
public class Main5c {

    public static void main(String[] args) {

        Shape[] shapes = {
            new Circle(5),
            new Square(4),
            new Triangle(6, 3)
        };

        Shape biggest = ShapeUtils.largest(shapes);

        System.out.println("Largest shape: " + biggest.name());
        System.out.println("Largest area: " + biggest.area());
    }
}