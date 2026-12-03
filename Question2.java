// QUESTION 2: Constructors and Methods

class Rectangle {
    double length;
    double width;

    // Constructor with no arguments
    Rectangle() {
        this(1, 1);
    }

    // Constructor with one argument
    Rectangle(double side) {
        this(side, side);
    }

    // Constructor with two arguments
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    double area() {
        return length * width;
    }

    double perimeter() {
        return 2 * (length + width);
    }

    // Method overloading: one scale value
    void scale(double factor) {
        length *= factor;
        width *= factor;
    }

    // Method overloading: separate length and width factors
    void scale(double lengthFactor, double widthFactor) {
        length *= lengthFactor;
        width *= widthFactor;
    }
}

public class Question2 {
    public static void main(String[] args) {
        Rectangle first = new Rectangle();
        Rectangle second = new Rectangle(5);
        Rectangle third = new Rectangle(4, 6);

        System.out.println("First rectangle area: " + first.area());
        System.out.println("Second rectangle area: " + second.area());
        System.out.println("Third rectangle area: " + third.area());

        third.scale(2, 3);
        System.out.println("Third rectangle area after scaling: " + third.area());
    }
}
