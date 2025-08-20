package Arrays;
	import java.util.*;

	class Student {
	    private String name;
	    private int age;
	    private String gender;
	    private String batch;
	    private int year;
	    private int[] marks = new int[3];

	    // Constructor
	    public Student(String name, int age, String gender, String batch, int year, int[] marks) {
	        this.name = name;
	        this.age = age;
	        this.gender = gender;
	        this.batch = batch;
	        this.year = year;
	        this.marks = marks;
	    }

	    // Display details
	    public void display() {
	        System.out.println("\n--- Student Details ---");
	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);
	        System.out.println("Gender: " + gender);
	        System.out.println("Batch: " + batch);
	        System.out.println("Year: " + year);
	        System.out.println("Marks: " + Arrays.toString(marks));
	        System.out.println("Average: " + calcAverage());
	        System.out.println("Percentage: " + calcPercentage() + "%");
	    }

	    // Update method reference variable type field we use field string mech hana
	    public void update(String field, String newValue) {
	        switch (field.toLowerCase()) {
	            case "name": this.name = newValue; 
	            break;
	            case "gender": this.gender = newValue; 
	            break;
	            case "batch": this.batch = newValue; 
	            break;
	        }
	    }
//integer valuw
	    public void update(String field, int newValue) {
	        switch (field.toLowerCase()) {
	            case "age": this.age = newValue; 
	            break;
	            case "year": this.year = newValue; 
	            break;
	        }
	    }
	    //arrays updating 

	    public void updateMarks(int[] newMarks) {
	        this.marks = newMarks;
	    }

	    // Calculationsofavgg
	    public double calcAverage() {
	        return (marks[0] + marks[1] + marks[2]) / 3.0;
	    }

	    public double calcPercentage() {
	        return ((marks[0] + marks[1] + marks[2]) / 300.0) * 100;
	    }

	    public String getName() {
	        return name;
	    }
	}

	class StudentManagement {
	    private ArrayList<Student> students = new ArrayList<>();
	    private Scanner sc = new Scanner(System.in);

	    // Input details taking 
	    public void inputDetails() {
	        while (true) {
	            System.out.print("\nEnter Student Name: ");
	            String name = sc.next();
	            System.out.print("Enter Age: ");
	            int age = sc.nextInt();
	            System.out.print("Enter Gender: ");
	            String gender = sc.next();
	            System.out.print("Enter Batch: ");
	            String batch = sc.next();
	            System.out.print("Enter Year: ");
	            int year = sc.nextInt();
	            int[] marks = new int[3];
	            for (int i = 0; i < 3; i++) {
	                System.out.print("Enter marks of Subject " + (i + 1) + ": ");
	                marks[i] = sc.nextInt();
	            }
	            students.add(new Student(name, age, gender, batch, year, marks));

	            System.out.print("Add another student? (yes/no): ");
	            String choice = sc.next();
	            if (choice.equalsIgnoreCase("no"))
	            	break;
	        }
	    }

	    // Display all
	    public void displayAll() {
	        if (students.isEmpty()) {
	            System.out.println("\nNo students to display.");
	            return;
	        }
	        for (Student s : students) {
	            s.display();
	        }
	    }

	    // Update student
	    public void updateStudent() {
	        System.out.print("\nEnter student name to update: ");
	        String name = sc.next();
	        for (Student s : students) {
	            if (s.getName().equalsIgnoreCase(name)) {
	                System.out.print("Enter field to update (name, age, gender, batch, year, marks): ");
	                String field = sc.next();
	                if (field.equalsIgnoreCase("marks")) {
	                    int[] newMarks = new int[3];
	                    for (int i = 0; i < 3; i++) {
	                        System.out.print("Enter marks of Subject " + (i + 1) + ": ");
	                        newMarks[i] = sc.nextInt();
	                    }
	                    s.updateMarks(newMarks);
	                } else if (field.equalsIgnoreCase("age") || field.equalsIgnoreCase("year")) {
	                    System.out.print("Enter new value: ");
	                    int val = sc.nextInt();
	                    s.update(field, val);
	                } else {
	                    System.out.print("Enter new value: ");
	                    String val = sc.next();
	                    s.update(field, val);
	                }
	                System.out.println("Student updated successfully!");
	                return;
	            }
	        }
	        System.out.println("Student not found.");
	    }

	    // Remove student
	    public void removeStudent() {
	        System.out.print("\nEnter student name to remove: ");
	        String name = sc.next();
	        Iterator<Student> it = students.iterator();
	        while (it.hasNext()) {
	            if (it.next().getName().equalsIgnoreCase(name)) {
	                it.remove();
	                System.out.println("Student removed successfully!");
	                return;
	            }
	        }
	        System.out.println("Student not found.");
	    }
	}

	public class StudentRecordSystem {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        StudentManagement sm = new StudentManagement();

	        // Admin Password
	        final String adminPassword = "admin123";
	        int attempts = 0;
	        boolean authenticated = false;

	        while (attempts < 3) {
	            System.out.print("Enter admin password: ");
	            String pass = sc.next();
	            if (pass.equals(adminPassword)) {
	                authenticated = true;
	                break;
	            } else {
	                attempts++;
	                System.out.println("Incorrect password. Attempts left: " + (3 - attempts));
	            }
	        }

	        if (!authenticated) {
	            System.out.println("Too many failed attempts. Program terminated.");
	            return;
	        }

	        // Menu
	        while (true) {
	            System.out.println("\n--- Student Record Management ---");
	            System.out.println("1. Add Student");
	            System.out.println("2. Display All Students");
	            System.out.println("3. Update Student");
	            System.out.println("4. Remove Student");
	            System.out.println("5. Exit");
	            System.out.print("Choose an option: ");
	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1: sm.inputDetails(); 
	                break;
	                case 2: sm.displayAll(); 
	                break;
	                case 3: sm.updateStudent();
	                break;
	                case 4: sm.removeStudent(); 
	                break;
	                case 5: System.out.println("Exiting..."); 
	                return;
	                default: System.out.println("Invalid choice!");
	            }
	        }
	    }
	}

	


