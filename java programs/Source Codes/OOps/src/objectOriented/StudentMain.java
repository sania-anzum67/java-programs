package objectOriented;

	class Student {
	    // Data members (fields)
	    private String name;
	    private int age;
	    private int rollNo;
	    private double marks;

	    // Parameterized Constructor
	    public Student(String name, int age, int rollNo, double marks) {
	        this.name = name;
	        this.age = age;
	        this.rollNo = rollNo;
	        this.marks = marks;
	    }

	    // Method to display student details
	    public void displayDetails() {
	        System.out.println("----- Student Details -----");
	        System.out.println("Name   : " + name);
	        System.out.println("Age    : " + age);
	        System.out.println("RollNo : " + rollNo);
	        System.out.println("Marks  : " + marks);
	        System.out.println("---------------------------");
	    }
	}

	public class StudentMain {
	    public static void main(String[] args) {
	        // Creating objects using parameterized constructor
	        Student s1 = new Student("Rahul", 20, 101, 85.5);
	        Student s2 = new Student("Anjali", 19, 102, 92.0);

	        // Display details
	        s1.displayDetails();
	        s2.displayDetails();
	    }
	}



