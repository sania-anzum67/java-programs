package objectOriented;
	import java.util.*;

	// Abstract class for retail operations
	abstract class Retail {
	    protected String productName;
	    protected int quantity;
	    protected double price;

	    public Retail(String productName, int quantity, double price) {
	        this.productName = productName;
	        this.quantity = quantity;
	        this.price = price;
	    }

	    // Abstract method to calculate bill
	    public abstract double calculateBill();

	    // Abstract method to display purchase details
	    public abstract void display();
	}

	// Product class implements abstract methods
	class Product extends Retail {
	    public Product(String productName, int quantity, double price) {
	        super(productName, quantity, price);
	    }

	    @Override
	    public double calculateBill() {
	        return quantity * price;
	    }

	    @Override
	    public void display() {
	        System.out.println("Product Name: " + productName);
	        System.out.println("Quantity: " + quantity);
	        System.out.println("Price per unit: " + price);
	        System.out.println("Total: " + calculateBill());
	    }
	}

	// Main class
	public class RetailOutlet {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter product name: ");
	        String pname = sc.nextLine();
	        System.out.print("Enter quantity: ");
	        int pquantity = sc.nextInt();
	        System.out.print("Enter price per unit: ");
	        double pprice = sc.nextDouble();

	        // Create product object
	        Product purchase = new Product(pname, pquantity, pprice);

	        // Display bill
	        System.out.println("\n===== BILL =====");
	        purchase.display();

	        sc.close();
	    }
	}

	

