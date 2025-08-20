package objectOriented;
	import java.util.Scanner;

	class student {
	    // Data members (fields)
	    private String name;
	    private int age;
	    private int rollNo;
	    private double marks;

	    // Parameterized Constructor
	    public student(String name, int age, int rollNo, double marks) {
	        this.name = name;
	        this.age = age;
	        this.rollNo = rollNo;
	        this.marks = marks;
	    }

	    // Method to display student details
	    public void displayDetails() {
	        System.out.println("\n----- Student Details -----");
	        System.out.println("Name   : " + name);
	        System.out.println("Age    : " + age);
	        System.out.println("RollNo : " + rollNo);
	        System.out.println("Marks  : " + marks);
	        System.out.println("---------------------------");
	    }
	}

	public class StudentDataUser {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Taking user input
	        System.out.print("Enter Student Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Age: ");
	        int age = sc.nextInt();

	        System.out.print("Enter Roll No: ");
	        int rollNo = sc.nextInt();

	        System.out.print("Enter Marks: ");
	        double marks = sc.nextDouble();

	        // Creating object using parameterized constructor
	        student s1 = new student(name, age, rollNo, marks);

	        // Display details
	        s1.displayDetails();

	        sc.close();
	    }
	}



