package Loops;


import java.util.Scanner;

public class BankingSystem {
	

		public static void main (String [] args) {
			Scanner sc = new Scanner(System.in);
			 System.out.println("Enter your name:");
			  String Name= sc.next();
			  System.out.println("Enter your age:");
			  int age = sc.nextInt();
			  System.out.println("Enter your number:");
			  double number = sc.nextDouble();
			  System.out.println("Enter your Gender as female(f),male(m),others(o)");
			    char gender= sc.next().charAt(0);
			    System.out.println("Enter your Balance:");
			    double Balance = sc.nextDouble();
			    System.out.println("Enter your choosen number");
			    int num ;
			    do {
			    	System.out.println("\n Menu Driven");
			    	System.out.println("1. Take Loan");
			    	System.out.println("2. withdraw Money");
			    	System.out.println("3. deposit Money");
			    	System.out.println("4.Check Balance");
			    	System.out.println("5.Exit");
			    	System.out.println("Enter your number");
	                num = sc.nextInt();		    	
			    
			    switch(num){
			    	case 1:
			    		System.out.println("you want a loan from this bank:");
			    		double loan =sc.nextDouble();
			    		System.out.println("enter your loan amount Interest rate:");
				    	double interestRate =sc.nextDouble();
				    	System.out.println("enter how many years :");
				    	int year =sc.nextInt();
				    	double interest =(loan *interestRate* year)/100;
				    	double payedloan =loan+interest;
				    	System.out.println("Loan Interest:" +interest);
				    	System.out.println("Total Amount to be paid:" + payedloan);
				    	break;
//				    	double result1 = loan+Balance;
//				    	System.out.println("your loan is: +" result1 );
//			    		break;
			    	case 2:
			    		System.out.println("you want to withdraw :");
			    		System.out.println("enter your withdraw amount:");
				    	double draw = sc.nextDouble();
				    	double balance = Balance -draw;
				    	if(draw <= Balance) {
				    		System.out.println("Amount withdraw is successfully completed:" + balance);
				    	}else {
				    	System.out.println("Insufficient Balance:");
				    	}
			    		break;
			    	case 3:
			    		System.out.println("enter your deposit amount:");
				    	double deposit = sc.nextDouble();
				    	Balance = Balance+deposit;
				    	System.out.println("your deposit amount is: +" + Balance );
				    	
			    		
			    	default:
			    			System.out.println("inavalid number please try again:");
			    }
			    }while(num!= 4);
			    sc.close();
			  
			    System.out.println("Accounts Details:");
			    System.out.println("Name:" +Name);
			    
			    System.out.println("Age:" + age);
			    
			    System.out.println("Phone:" +number);
			    
			    System.out.println("Gender:" +gender);
			    
			    System.out.println("Current Balance:" +Balance);
			    
			    System.out.println("Thankyou");
			    
			    System.out.println("Visit again");
			    
			    
			    
			    
		
		}
	}
			   
//			 
//			  





