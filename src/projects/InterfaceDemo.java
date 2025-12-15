package projects;

/**
 * Task 8: Implementing Interfaces
 * Demonstrates the use of interfaces in Java
 */

// Define an interface for basic operations
interface Calculator {
    double calculate(double a, double b);
    String getOperationName();
}

// Define another interface for displayable items
interface Displayable {
    void display();
}

// Interface for shapes
interface Shape {
    double calculateArea();
    double calculatePerimeter();
    String getName();
}

// Implementation 1: Addition operation
class Addition implements Calculator, Displayable {
    private double result;
    
    @Override
    public double calculate(double a, double b) {
        result = a + b;
        return result;
    }
    
    @Override
    public String getOperationName() {
        return "Addition";
    }
    
    @Override
    public void display() {
        System.out.println("Operation: " + getOperationName());
        System.out.println("Last Result: " + result);
    }
}

// Implementation 2: Multiplication operation
class Multiplication implements Calculator, Displayable {
    private double result;
    
    @Override
    public double calculate(double a, double b) {
        result = a * b;
        return result;
    }
    
    @Override
    public String getOperationName() {
        return "Multiplication";
    }
    
    @Override
    public void display() {
        System.out.println("Operation: " + getOperationName());
        System.out.println("Last Result: " + result);
    }
}

// Implementation 3: Rectangle shape
class Rectangle implements Shape, Displayable {
    private double length;
    private double width;
    
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    
    @Override
    public double calculateArea() {
        return length * width;
    }
    
    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }
    
    @Override
    public String getName() {
        return "Rectangle";
    }
    
    @Override
    public void display() {
        System.out.println("\nShape: " + getName());
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.printf("Area: %.2f%n", calculateArea());
        System.out.printf("Perimeter: %.2f%n", calculatePerimeter());
    }
}

// Implementation 4: Circle shape
class Circle implements Shape, Displayable {
    private double radius;
    private static final double PI = 3.14159265359;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    @Override
    public double calculateArea() {
        return PI * radius * radius;
    }
    
    @Override
    public double calculatePerimeter() {
        return 2 * PI * radius;
    }
    
    @Override
    public String getName() {
        return "Circle";
    }
    
    @Override
    public void display() {
        System.out.println("\nShape: " + getName());
        System.out.println("Radius: " + radius);
        System.out.printf("Area: %.2f%n", calculateArea());
        System.out.printf("Circumference: %.2f%n", calculatePerimeter());
    }
}

// Implementation 5: Triangle shape
class Triangle implements Shape, Displayable {
    private double side1, side2, side3;
    
    public Triangle(double side1, double side2, double side3) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }
    
    @Override
    public double calculateArea() {
        // Using Heron's formula
        double s = calculatePerimeter() / 2; // semi-perimeter
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
    
    @Override
    public double calculatePerimeter() {
        return side1 + side2 + side3;
    }
    
    @Override
    public String getName() {
        return "Triangle";
    }
    
    @Override
    public void display() {
        System.out.println("\nShape: " + getName());
        System.out.println("Sides: " + side1 + ", " + side2 + ", " + side3);
        System.out.printf("Area: %.2f%n", calculateArea());
        System.out.printf("Perimeter: %.2f%n", calculatePerimeter());
    }
}

// Main class demonstrating interface usage
public class InterfaceDemo {
    
    /**
     * Demonstrate Calculator interface
     */
    public static void demonstrateCalculator() {
        System.out.println("\n========================================");
        System.out.println("   Calculator Interface Demo");
        System.out.println("========================================");
        
        // Using Calculator interface with Addition
        Calculator calc1 = new Addition();
        double result1 = calc1.calculate(10, 5);
        System.out.println("\n" + calc1.getOperationName() + ": 10 + 5 = " + result1);
        if (calc1 instanceof Displayable) {
            ((Displayable) calc1).display();
        }
        
        // Using Calculator interface with Multiplication
        Calculator calc2 = new Multiplication();
        double result2 = calc2.calculate(10, 5);
        System.out.println("\n" + calc2.getOperationName() + ": 10 × 5 = " + result2);
        if (calc2 instanceof Displayable) {
            ((Displayable) calc2).display();
        }
    }
    
    /**
     * Demonstrate Shape interface
     */
    public static void demonstrateShapes() {
        System.out.println("\n========================================");
        System.out.println("      Shape Interface Demo");
        System.out.println("========================================");
        
        // Create array of shapes (polymorphism)
        Shape[] shapes = new Shape[3];
        shapes[0] = new Rectangle(5, 3);
        shapes[1] = new Circle(4);
        shapes[2] = new Triangle(3, 4, 5);
        
        // Process all shapes using interface methods
        for (Shape shape : shapes) {
            if (shape instanceof Displayable) {
                ((Displayable) shape).display();
            }
        }
        
        // Calculate total area
        System.out.println("\n--- Summary ---");
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.calculateArea();
        }
        System.out.printf("Total area of all shapes: %.2f%n", totalArea);
    }
    
    /**
     * Demonstrate interface benefits
     */
    public static void explainInterfaces() {
        System.out.println("\n========================================");
        System.out.println("   Benefits of Interfaces");
        System.out.println("========================================");
        
        System.out.println("\n1. Abstraction:");
        System.out.println("   - Interfaces define 'what' to do, not 'how' to do it");
        System.out.println("   - Implementation details are hidden");
        
        System.out.println("\n2. Multiple Inheritance:");
        System.out.println("   - A class can implement multiple interfaces");
        System.out.println("   - Example: Rectangle implements both Shape and Displayable");
        
        System.out.println("\n3. Polymorphism:");
        System.out.println("   - Different classes can be treated uniformly");
        System.out.println("   - Example: Array of Shape interface holding different shapes");
        
        System.out.println("\n4. Loose Coupling:");
        System.out.println("   - Code depends on interfaces, not concrete implementations");
        System.out.println("   - Easy to add new implementations without changing existing code");
        
        System.out.println("\n5. Contract:");
        System.out.println("   - Interfaces define a contract that implementing classes must follow");
        System.out.println("   - Ensures consistency across different implementations");
    }
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   Interface Implementation Demo");
        System.out.println("========================================");
        System.out.println("Task 8: Implementing Interfaces");
        System.out.println("Mentor: Sandip Gavit | TechnoHacks");
        
        // Demonstrate Calculator interface
        demonstrateCalculator();
        
        // Demonstrate Shape interface
        demonstrateShapes();
        
        // Explain interface benefits
        explainInterfaces();
        
        System.out.println("\n========================================");
        System.out.println("   Interface demonstration completed!");
        System.out.println("========================================");
    }
}