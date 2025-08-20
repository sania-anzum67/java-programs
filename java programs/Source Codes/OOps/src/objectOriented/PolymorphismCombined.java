package objectOriented;
import java.util.*;
// Compile-time polymorphism (method overloading)
class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public double add(double a, double b) {
        return a + b;
    }
}

// Runtime polymorphism (method overriding)
class  Employee {
     String name;
     int age;
     String gender;
     String empId;
     double salary;

    // Parameterized constructor
    public Employee(String name, int age, String gender, String empId, double salary) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.empId = empId;
        this.salary = salary;
    }

    public void work() {
        System.out.println("Employee is working...");
    }

    public void displayDetails() {
        System.out.println("ID: " + empId + ", Name: " + name + ", Age: " + age + ", Gender: " + gender + ", Salary: " + salary);
    }
}

// Developer class overrides work()
class Developer extends Employee {
    public Developer(String name, int age, String gender, String empId, double salary) {
        super(name, age, gender, empId, salary);
    }

    @Override
    public void work() {
        System.out.println(name + " (Developer) is coding...");
    }
}

// Manager class overrides work()
class Manager extends Employee {
    public Manager(String name, int age, String gender, String empId, double salary) {
        super(name, age, gender, empId, salary);
    }

    @Override
    public void work() {
        System.out.println(name + " (Manager) is managing the team...");
    }
}

// Main class
public class PolymorphismCombined {
    public static void main(String[] args) {
        // ===== Compile-time Polymorphism =====
        Calculator calc = new Calculator();
        System.out.println("Compile-time Polymorphism:");
        System.out.println("Add 2 ints: " + calc.add(2, 3));
        System.out.println("Add 3 ints: " + calc.add(2, 3, 4));
        System.out.println("Add 2 doubles: " + calc.add(2.5, 3.5));

        System.out.println("\n===== Runtime Polymorphism =====");
        // ===== Runtime Polymorphism =====
        Employee emp1 = new Employee("John", 30, "Male", "E001", 50000);
        Employee emp2 = new Developer("Alice", 28, "Female", "E002", 60000);
        Employee emp3 = new Manager("Bob", 35, "Male", "E003", 80000);

        Employee[] employees = {emp1, emp2, emp3};

        for (Employee e : employees) {
            e.displayDetails();
            e.work();
            System.out.println("-------------------------");
        }
    }
}
