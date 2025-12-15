package projects;

import java.io.*;
import java.nio.file.*;
import java.util.Scanner;

/**
 * Task 5: Basic File Handling
 * Reads from a text file and displays its contents
 */
public class FileHandling {
    
    /**
     * Method to read file using BufferedReader
     * @param filename The path to the file to read
     */
    public static void readFileBufferedReader(String filename) {
        System.out.println("\n--- Reading file using BufferedReader ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                System.out.printf("%3d | %s%n", lineNumber++, line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File '" + filename + "' not found!");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
    
    /**
     * Method to read file using Scanner
     * @param filename The path to the file to read
     */
    public static void readFileScanner(String filename) {
        System.out.println("\n--- Reading file using Scanner ---"); 
        try (Scanner fileScanner = new Scanner(new File(filename))) {
            int lineNumber = 1;
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                System.out.printf("%3d | %s%n", lineNumber++, line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File '" + filename + "' not found!");
        }
    }
    
    /**
     * Method to read entire file at once using Files class (Java 7+)
     * @param filename The path to the file to read
     */
    public static void readFileNIO(String filename) {
        System.out.println("\n--- Reading file using NIO Files ---");
        try {
            String content = Files.readString(Paths.get(filename));
            System.out.println(content);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Method to get file information
     * @param filename The path to the file
     */
    public static void displayFileInfo(String filename) {
        File file = new File(filename);
        if (file.exists()) {
            System.out.println("\n--- File Information ---");
            System.out.println("File Name: " + file.getName());
            System.out.println("Absolute Path: " + file.getAbsolutePath());
            System.out.println("File Size: " + file.length() + " bytes");
            System.out.println("Readable: " + file.canRead());
            System.out.println("Writable: " + file.canWrite());
            System.out.println("Is Directory: " + file.isDirectory());
        }
    }
    
    /**
     * Method to create a sample file if it doesn't exist
     * @param filename The file to create
     */
    public static void createSampleFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("========================================");
            writer.println("   Welcome to TechnoHacks!");
            writer.println("========================================");
            writer.println("");
            writer.println("This is a sample text file for Task 5: Basic File Handling.");
            writer.println("");
            writer.println("Java File Handling allows you to:");
            writer.println("1. Read from files");
            writer.println("2. Write to files");
            writer.println("3. Create and delete files");
            writer.println("4. Work with file metadata");
            writer.println("");
            writer.println("Mentor: Sandip Gavit");
            writer.println("Organization: TechnoHacks");
            writer.println("");
            writer.println("Thank you for learning Java with us!");
            writer.println("========================================");
            System.out.println("Sample file created: " + filename);
        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("       File Handling Demo");
        System.out.println("========================================");
        
        Scanner scanner = new Scanner(System.in);
        
        // Default file
        String defaultFile = "sample.txt";
        
        // Create sample file if it doesn't exist
        File file = new File(defaultFile);
        if (!file.exists()) {
            System.out.println("\nSample file not found. Creating one...");
            createSampleFile(defaultFile);
        }
        
        try {
            System.out.print("\nEnter filename to read (press Enter for '" + defaultFile + "'): ");
            String filename = scanner.nextLine().trim();
            
            if (filename.isEmpty()) {
                filename = defaultFile;
            }
            
            System.out.println("\n========================================");
            System.out.println("   Reading: " + filename);
            System.out.println("========================================");
            
            // Display file info
            displayFileInfo(filename);
            
            // Read and display file contents
            readFileBufferedReader(filename);
            
            System.out.println("\n========================================");
            System.out.println("   File reading completed!");
            System.out.println("========================================");
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}