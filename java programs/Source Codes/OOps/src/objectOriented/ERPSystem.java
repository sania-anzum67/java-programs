package objectOriented;
import java.util.*;

// Base Class
class Employee {
    protected String name;
    protected int age;
    protected String gender;
    protected String empId;
    protected double salary;

    public Employee(String name, int age, String gender, String empId, double salary) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.empId = empId;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Salary: " + salary);
    }
}

// HR Department
class HRDepartment extends Employee {
    public HRDepartment(String name, int age, String gender, String empId, double salary) {
        super(name, age, gender, empId, salary);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Department: HR");
    }
}

// Finance Department
class FinanceDepartment extends Employee {
    public FinanceDepartment(String name, int age, String gender, String empId, double salary) {
        super(name, age, gender, empId, salary);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Department: Finance");
    }
}

// Technical Department
class TechnicalDepartment extends Employee {
    public TechnicalDepartment(String name, int age, String gender, String empId, double salary) {
        super(name, age, gender, empId, salary);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Department: Technical");
    }
}

// Operations Department
class OperationsDepartment extends Employee {
    public OperationsDepartment(String name, int age, String gender, String empId, double salary) {
        super(name, age, gender, empId, salary);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Department: Operations");
    }
}

// Main Class
public class ERPSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Employee> employees = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n===== ERP System Menu =====");
            System.out.println("1. Add HR Employee");
            System.out.println("2. Add Finance Employee");
            System.out.println("3. Add Technical Employee");
            System.out.println("4. Add Operations Employee");
            System.out.println("5. Display All Employees");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                case 2:
                case 3:
                case 4:
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Enter Employee ID: ");
                    String empId = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    Employee emp = null;
                    if (choice == 1) emp = new HRDepartment(name, age, gender, empId, salary);
                    else if (choice == 2) emp = new FinanceDepartment(name, age, gender, empId, salary);
                    else if (choice == 3) emp = new TechnicalDepartment(name, age, gender, empId, salary);
                    else if (choice == 4) emp = new OperationsDepartment(name, age, gender, empId, salary);

                    employees.add(emp);
                    System.out.println("Employee added successfully!");
                    break;

                case 5:
                    if (employees.isEmpty()) {
                        System.out.println("No employees added yet.");
                    } else {
                        for (Employee e : employees) {
                            System.out.println("-----------------------------");
                            e.displayDetails();
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting ERP System...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
