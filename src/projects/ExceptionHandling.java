package projects;

import java.util.Scanner;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Task 9: Exception Handling
 * Demonstrates various exception handling techniques in Java
 */

// Custom exception class
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

public class ExceptionHandling {
    
    /**
     * Demo 1: Basic try-catch for arithmetic exception
     */
    public static void demonstrateDivisionByZero() {
        System.out.println("\n--- Demo 1: Division by Zero ---");
        
        try {
            int a = 10;
            int b = 0;
            System.out.println("Attempting: " + a + " / " + b);
            int result = a / b; // This will throw ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("✗ Exception caught: Cannot divide by zero!");
            System.out.println("Error message: " + e.getMessage());
        } finally {
            System.out.println("✓ Finally block executed - cleanup operations done");
        }
    }
    
    /**
     * Demo 2: Array index out of bounds
     */
    public static void demonstrateArrayIndexOutOfBounds() {
        System.out.println("\n--- Demo 2: Array Index Out of Bounds ---");
        
        int[] numbers = {1, 2, 3, 4, 5};
        
        try {
            System.out.println("Array length: " + numbers.length);
            System.out.println("Attempting to access index 10...");
            int value = numbers[10]; // This will throw ArrayIndexOutOfBoundsException
            System.out.println("Value: " + value);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("✗ Exception caught: Array index is out of bounds!");
            System.out.println("Error message: " + e.getMessage());
        } finally {
            System.out.println("✓ Finally block executed");
        }
    }
    
    /**
     * Demo 3: Number format exception
     */
    public static void demonstrateNumberFormatException() {
        System.out.println("\n--- Demo 3: Number Format Exception ---");
        
        String invalidNumber = "abc123";
        
        try {
            System.out.println("Attempting to parse: '" + invalidNumber + "'");
            int num = Integer.parseInt(invalidNumber);
            System.out.println("Parsed number: " + num);
        } catch (NumberFormatException e) {
            System.out.println("✗ Exception caught: Invalid number format!");
            System.out.println("Error message: " + e.getMessage());
            System.out.println("✓ Proper error handling: User will be prompted to enter valid input");
        } finally {
            System.out.println("✓ Finally block executed");
        }
    }
    
    /**
     * Demo 4: Null pointer exception
     */
    public static void demonstrateNullPointerException() {
        System.out.println("\n--- Demo 4: Null Pointer Exception ---");
        
        String text = null;
        
        try {
            System.out.println("Attempting to get length of null string...");
            int length = text.length(); // This will throw NullPointerException
            System.out.println("Length: " + length);
        } catch (NullPointerException e) {
            System.out.println("✗ Exception caught: Cannot call method on null object!");
            System.out.println("Error message: " + e.getMessage());
            System.out.println("✓ Proper error handling: Always check for null before using objects");
        } finally {
            System.out.println("✓ Finally block executed");
        }
    }
    
    /**
     * Demo 5: Multiple catch blocks
     */
    public static void demonstrateMultipleCatch(String operation) {
        System.out.println("\n--- Demo 5: Multiple Catch Blocks ---");
        
        try {
            if (operation.equals("divide")) {
                int result = 10 / 0;
            } else if (operation.equals("array")) {
                int[] arr = {1, 2, 3};
                int value = arr[10];
            } else if (operation.equals("parse")) {
                int num = Integer.parseInt("invalid");
            }
        } catch (ArithmeticException e) {
            System.out.println("✗ ArithmeticException: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("✗ ArrayIndexOutOfBoundsException: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("✗ NumberFormatException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("✗ General Exception: " + e.getMessage());
        } finally {
            System.out.println("✓ Finally block always executes");
        }
    }
    
    /**
     * Demo 6: Custom exception
     */
    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Age cannot be negative: " + age);
        } else if (age > 150) {
            throw new InvalidAgeException("Age seems invalid: " + age);
        } else if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above. Current age: " + age);
        }
        System.out.println("✓ Valid age: " + age);
    }
    
    public static void demonstrateCustomException() {
        System.out.println("\n--- Demo 6: Custom Exception ---");
        
        int[] testAges = {25, 15, -5, 200};
        
        for (int age : testAges) {
            try {
                System.out.println("\nValidating age: " + age);
                validateAge(age);
            } catch (InvalidAgeException e) {
                System.out.println("✗ Custom Exception caught: " + e.getMessage());
            }
        }
    }
    
    /**
     * Demo 7: Bank account with custom exception
     */
    public static void demonstrateBankAccount() {
        System.out.println("\n--- Demo 7: Bank Account Exception ---");
        
        double balance = 1000.0;
        double withdrawAmount = 1500.0;
        
        try {
            System.out.println("Current Balance: $" + balance);
            System.out.println("Withdraw Amount: $" + withdrawAmount);
            
            if (withdrawAmount > balance) {
                throw new InsufficientFundsException(
                    "Insufficient funds! Balance: $" + balance + ", Requested: $" + withdrawAmount
                );
            }
            
            balance -= withdrawAmount;
            System.out.println("✓ Withdrawal successful! New balance: $" + balance);
            
        } catch (InsufficientFundsException e) {
            System.out.println("✗ Transaction failed: " + e.getMessage());
        }
    }
    
    /**
     * Demo 8: Throws keyword demonstration
     */
    public static void readFile(String filename) throws IOException {
        System.out.println("Attempting to read file: " + filename);
        FileReader reader = new FileReader(filename); // May throw FileNotFoundException
        reader.close();
    }
    
    public static void demonstrateThrows() {
        System.out.println("\n--- Demo 8: Throws Keyword ---");
        
        try {
            readFile("nonexistent.txt");
        } catch (FileNotFoundException e) {
            System.out.println("✗ FileNotFoundException: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("✗ IOException: " + e.getMessage());
        }
    }
    
    /**
     * Interactive exception demo
     */
    public static void interactiveDemo() {
        System.out.println("\n--- Interactive Exception Demo ---");
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Enter first number: ");
            int num1 = scanner.nextInt();
            
            System.out.print("Enter second number: ");
            int num2 = scanner.nextInt();
            
            int result = num1 / num2;
            System.out.println("✓ Result: " + num1 + " / " + num2 + " = " + result);
            
        } catch (ArithmeticException e) {
            System.out.println("✗ Error: Cannot divide by zero!");
        } catch (Exception e) {
            System.out.println("✗ Error: Invalid input! Please enter integers only.");
        } finally {
            System.out.println("✓ Thank you for using the calculator!");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    Exception Handling Demo");
        System.out.println("========================================");
        System.out.println("Task 9: Exception Handling");
        System.out.println("Mentor: Sandip Gavit | TechnoHacks");
        
        // Run all demonstrations
        demonstrateDivisionByZero();
        demonstrateArrayIndexOutOfBounds();
        demonstrateNumberFormatException();
        demonstrateNullPointerException();
        demonstrateMultipleCatch("divide");
        demonstrateCustomException();
        demonstrateBankAccount();
        demonstrateThrows();
        
        // Interactive demo
        interactiveDemo();
        
        System.out.println("\n========================================");
        System.out.println("   Exception handling demo completed!");
        System.out.println("========================================");
        
        // Summary
        System.out.println("\n--- Key Points ---");
        System.out.println("1. try-catch blocks handle runtime errors gracefully");
        System.out.println("2. finally block always executes (cleanup operations)");
        System.out.println("3. Multiple catch blocks handle different exception types");
        System.out.println("4. Custom exceptions for specific business logic");
        System.out.println("5. throws keyword delegates exception handling to caller");
    }
}