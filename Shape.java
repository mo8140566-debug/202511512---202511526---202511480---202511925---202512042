//Question 5(a)
//Method Overloading: Occurs when a class has multiple methods with the same name but different parameters.
//Method Overriding: Occurs when a subclass provides its own implementation of a method already defined in its parent class.
//Method Overloading	Method Overriding
//Same method name, different parameters.	Same method name and parameters.
//Usually occurs in the same class.	Occurs between parent and child classes.
//Resolved at compile time.	Resolved at runtime.

//Question 5(b)
class Shape {

    double area() {
        return 0;
    }

    String name() {
        return "Shape";
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    String name() {
        return "Circle";
    }
}

class Square extends Shape {
    double side;

    Square(double side) {
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }

    @Override
    String name() {
        return "Square";
    }
}

class Triangle extends Shape {
    double base;
    double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }

    @Override
    String name() {
        return "Triangle";
    }
}