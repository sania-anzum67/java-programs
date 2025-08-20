package objectOriented;

	import java.util.Scanner;

	// BankAccount Class
	class BankAccount {
	    String name;
	    String gender;
	    int age;
	    double balance;

	    // Static Variables (common for all accounts)
	    static String bankName = "SBI Bank";
	    static String branch = "Kalyanadurgam";

	    // Parameterized Constructor
	    BankAccount(String name, String gender, int age, double balance) {
	        this.name = name;
	        this.gender = gender;
	        this.age = age;
	        this.balance = balance;
	    }

	    // Deposit method
	    void credit(double amount) {
	        balance += amount;
	        System.out.println("Amount Credited: " + amount);
	        System.out.println("Updated Balance: " + balance);
	    }

	    // Withdraw method
	    void debit(double amount) {
	        if (amount > balance) {
	            System.out.println("Insufficient Balance!");
	        } else {
	            balance -= amount;
	            System.out.println("Amount Debited: " + amount);
	            System.out.println("Updated Balance: " + balance);
	        }
	    }

	    // Loan method
	    void loan(double loanAmount) {
	        System.out.println("Loan of " + loanAmount + " approved for " + name);
	    }

	    // Check Balance method
	    void checkBalance() {
	        System.out.println("Current Balance: " + balance);
	    }

	    // Display Details
	    void displayDetails() {
	        System.out.println("\n--- Account Details ---");
	        System.out.println("Bank Name: " + bankName);
	        System.out.println("Branch: " + branch);
	        System.out.println("Name: " + name);
	        System.out.println("Gender: " + gender);
	        System.out.println("Age: " + age);
	        System.out.println("Balance: " + balance);
	    }
	}

	// Main Class
	public class BankApplication {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Taking User Input
	        System.out.print("Enter Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Gender: ");
	        String gender = sc.nextLine();

	        System.out.print("Enter Age: ");
	        int age = sc.nextInt();

	        System.out.print("Enter Initial Balance: ");
	        double balance = sc.nextDouble();

	        // Creating Bank Account Object
	        BankAccount account = new BankAccount(name, gender, age, balance);

	        int choice;
	        do {
	            System.out.println("\n--- MENU ---");
	            System.out.println("1. Credit (Deposit)");
	            System.out.println("2. Debit (Withdraw)");
	            System.out.println("3. Loan");
	            System.out.println("4. Check Balance");
	            System.out.println("5. Account Details");
	            System.out.println("6. Exit");
	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.print("Enter Amount to Credit: ");
	                    double creditAmount = sc.nextDouble();
	                    account.credit(creditAmount);
	                    break;
	                case 2:
	                    System.out.print("Enter Amount to Debit: ");
	                    double debitAmount = sc.nextDouble();
	                    account.debit(debitAmount);
	                    break;
	                case 3:
	                    System.out.print("Enter Loan Amount: ");
	                    double loanAmount = sc.nextDouble();
	                    account.loan(loanAmount);
	                    break;
	                case 4:
	                    account.checkBalance();
	                    break;
	                case 5:
	                    account.displayDetails();
	                    break;
	                case 6:
	                    System.out.println("Exiting... Thank you for using " + BankAccount.bankName);
	                    break;
	                default:
	                    System.out.println("Invalid Choice! Try Again.");
	            }
	        } while (choice != 6);

	        sc.close();
	    }
	}



