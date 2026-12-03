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
}// A constructor is a special member of a class that is used to
// initialize an object when it is created.
//
// Two differences between a constructor and an ordinary method:
//
// 1. A constructor has the same name as the class, while an ordinary
//    method can have any valid name.
//
// 2. A constructor does not have a return type, not even void,
//    while an ordinary method must have a return type such as
//    void, int, or double.

