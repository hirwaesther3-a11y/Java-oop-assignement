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
