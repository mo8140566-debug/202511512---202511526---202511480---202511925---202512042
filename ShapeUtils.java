//Question 5(c)
public class ShapeUtils {

    public static Shape largest(Shape[] shapes) {

        if (shapes == null || shapes.length == 0) {
            return null;
        }

        Shape largestShape = shapes[0];

        for (int i = 1; i < shapes.length; i++) {

            if (shapes[i].area() > largestShape.area()) {

                largestShape = shapes[i];
            }
        }

        return largestShape;
    }
}