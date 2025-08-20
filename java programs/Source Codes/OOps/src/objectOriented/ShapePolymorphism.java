package objectOriented;


	// Base class
	class Shape {
	    public void area() {
	        System.out.println("Area of shape is undefined.");
	    }
	}

	// Derived class: Circle
	class Circle extends Shape {
	    private double radius;

	    public Circle(double radius) {
	        this.radius = radius;
	    }

	    @Override
	    public void area() {
	        double result = Math.PI * radius * radius;
	        System.out.println("Area of Circle: " + result);
	    }
	}

	// Derived class: Rectangle
	class Rectangle extends Shape {
	    private double length;
	    private double width;

	    public Rectangle(double length, double width) {
	        this.length = length;
	        this.width = width;
	    }

	    @Override
	    public void area() {
	        double result = length * width;
	        System.out.println("Area of Rectangle: " + result);
	    }
	}

	// Derived class: Triangle
	class Triangle extends Shape {
	    private double base;
	    private double height;

	    public Triangle(double base, double height) {
	        this.base = base;
	        this.height = height;
	    }

	    @Override
	    public void area() {
	        double result = 0.5 * base * height;
	        System.out.println("Area of Triangle: " + result);
	    }
	}

	// Optional: Compile-time polymorphism (method overloading)
	class AreaCalculator {
	    public double totalArea(double a, double b) {
	        return a + b;
	    }

	    public double totalArea(double a, double b, double c) {
	        return a + b + c;
	    }
	}

	// Main class
	public class ShapePolymorphism {
	    public static void main(String[] args) {
	        Shape s1 = new Circle(5);
	        Shape s2 = new Rectangle(4, 6);
	        Shape s3 = new Triangle(3, 7);

	        // Runtime polymorphism: correct area() is called for each shape
	        s1.area();
	        s2.area();
	        s3.area();

	        // Optional: compile-time polymorphism
	        AreaCalculator calc = new AreaCalculator();
	        double total = calc.totalArea(78.5, 24.0, 10.5);
	        System.out.println("Total area (using method overloading): " + total);
	    }
	}



