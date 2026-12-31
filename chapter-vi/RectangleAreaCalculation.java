class RectangleArea {

    double length = 10;
    double width = 5;

    void calculateArea() {

        double area = length * width;

        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + area);
    }
}

public class RectangleAreaCalculation {
    public static void main(String[] args) {

        RectangleArea rectangle = new RectangleArea();

        rectangle.calculateArea();

    }
}

/**
 * Length: 10.0
 * Width: 5.0
 * Area: 50.0
 */
