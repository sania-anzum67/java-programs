package Functions;
import java.util.Scanner;

public class StudentReport {
	

	    static String name;
	    static int age;
	    static int m1, m2, m3;
	    static int total;
	    static double average;
	    static double percentage;

	    static void takedetails() {
	        Scanner sc = new Scanner(System.in);
	        
	        System.out.print("Enter name: ");
	        name = sc.next();
	        
	        System.out.print("Enter age: ");
	        age = sc.nextInt();
	        
	        System.out.println("Enter your marks for 3 subjects:");
	        m1 = sc.nextInt();
	        m2 = sc.nextInt();
	        m3 = sc.nextInt();
	    }

	    static void calc() {
	        total = m1 + m2 + m3;
	        average = total / 3.0;
	        percentage = (total / 300.0) * 100; // assuming each subject is out of 100
	    }

	    static void display() {
	        System.out.println("\n........Student details........");
	        System.out.println("Name       : " + name);
	        System.out.println("Age        : " + age);
	        System.out.println("Marks      : " + m1 + ", " + m2 + ", " + m3);
	        System.out.println("Total      : " + total);
	        System.out.println("Average    : " + average);
	        System.out.println("Percentage : " + percentage + "%");
	    }

	    public static void main(String[] args) {
	        takedetails();
	        calc();
	        display();
	    }
	}
 

