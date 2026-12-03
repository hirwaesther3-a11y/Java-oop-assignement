// QUESTION 5: Polymorphism and Method Overriding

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

public class Question5 {

    // Returns the shape with the largest area
    static Shape largest(Shape[] shapes) {
        Shape biggest = shapes[0];

        for (Shape currentShape : shapes) {
            if (currentShape.area() > biggest.area()) {
                biggest = currentShape;
            }
        }

        return biggest;
    }

    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(7),
            new Square(5),
            new Triangle(8, 5)
        };

        Shape result = largest(shapes);

        System.out.println("Largest Shape: " + result.name());
        System.out.println("Largest Area: " + result.area());
    }
}

/*
Overloading means using the same method name with different parameters.
Overriding means a child class provides its own version of a parent method.

The largest() method will work with future shape types because of
inheritance and polymorphism. A new shape class can extend Shape and
override area(). Java will call the correct area() method at runtime,
so largest() does not need to be changed.
*/
