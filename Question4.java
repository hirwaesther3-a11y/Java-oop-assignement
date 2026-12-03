// QUESTION 4: Inheritance, super, and Method Overriding

/*
(a) A static field belongs to the class and is shared by all objects.
An instance field belongs to an individual object, so each object
has its own separate copy.

(b) The keyword super refers to the parent class.
In a constructor, super(...) calls the parent constructor.
In a method, super.methodName() calls the parent's version of a method.
*/

// Parent class
class Employee {
    protected String name;
    protected double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double monthlyPay() {
        return baseSalary;
    }

    void describe() {
        System.out.println(name + ": " + monthlyPay());
    }
}

// Manager inherits from Employee
class Manager extends Employee {
    double bonus;

    Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary); // Calls the Employee constructor
        this.bonus = bonus;
    }

    @Override
    double monthlyPay() {
        return super.monthlyPay() + bonus;
    }
}

// Intern inherits from Employee
class Intern extends Employee {
    Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    double monthlyPay() {
        return baseSalary / 2;
    }
}

public class Question4 {
    public static void main(String[] args) {
        Employee employee = new Employee("John", 50000);
        Manager manager = new Manager("Alice", 80000, 20000);
        Intern intern = new Intern("Peter", 40000);

        employee.describe();
        manager.describe();
        intern.describe();
    }
}

/*
(e) @Override tells Java that a method is intended to replace a method
inherited from the parent class. It helps detect mistakes, such as
misspelling the method name or using incorrect parameters.
*/
