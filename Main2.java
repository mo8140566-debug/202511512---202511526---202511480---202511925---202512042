//Question 2
public class Main2 {
    public static void main(String[] args) {
        
        Rectangle r1 = new Rectangle();
        System.out.println("r1 area: " + r1.area());
        System.out.println("r1 perimeter: " + r1.perimeter());

        Rectangle r2 = new Rectangle(4);
        r2.scale(2); 
        System.out.println("r2 area after scale(2): " + r2.area());

        Rectangle r3 = new Rectangle(3, 5);
        r3.scale(2, 3); 
        System.out.println("r3 area after scale(2, 3): " + r3.area());
        System.out.println("r3 perimeter after scale(2, 3): " + r3.perimeter());
    }
}