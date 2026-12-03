// QUESTION 3: Encapsulation

class Student {
    private String name;
    private double marks;

    Student(String name, double marks) {
        this.name = name;
        setMarks(marks);
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }
    }

    public boolean isPassing() {
        return marks >= 50;
    }
}

public class Question3 {
    public static void main(String[] args) {
        Student student = new Student("Alice", 75);

        System.out.println("Name: " + student.getName());
        System.out.println("Marks: " + student.getMarks());
        System.out.println("Passing: " + student.isPassing());
    }
}

/*
If the setter for name is removed, the name can only be assigned when
the Student object is created. It cannot be changed afterward through
a setter. This makes the name read-only from outside the class.
*/
// Encapsulation is an OOP concept that involves combining data (fields)
// and methods into a single class while restricting direct access to
// the data using access modifiers such as private.
//
// Two benefits of encapsulation:
// 1. Data protection: It prevents unauthorized direct access or changes
//    to an object's data.
// 2. Data control: It allows data to be accessed or modified safely
//    through methods such as getters and setters.
