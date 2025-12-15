package projects;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Task 7: Array Manipulation
 * Performs various operations on an array (sorting, searching)
 */
public class Arraymanipulation {
    
    /**
     * Bubble Sort algorithm
     * @param arr The array to sort
     */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            // If no swapping occurred, array is already sorted
            if (!swapped) break;
        }
    }
    
    /**
     * Selection Sort algorithm
     * @param arr The array to sort
     */
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            // Swap the found minimum element with the first element
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }
    
    /**
     * Linear Search algorithm
     * @param arr The array to search in
     * @param target The element to search for
     * @return The index of the element, or -1 if not found
     */
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Binary Search algorithm (requires sorted array)
     * @param arr The sorted array to search in
     * @param target The element to search for
     * @return The index of the element, or -1 if not found
     */
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (arr[mid] == target) {
                return mid;
            }
            
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return -1;
    }
    
    /**
     * Find maximum element in array
     * @param arr The array
     * @return Maximum element
     */
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    
    /**
     * Find minimum element in array
     * @param arr The array
     * @return Minimum element
     */
    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }
    
    /**
     * Calculate sum of array elements
     * @param arr The array
     * @return Sum of elements
     */
    public static int calculateSum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }
    
    /**
     * Calculate average of array elements
     * @param arr The array
     * @return Average of elements
     */
    public static double calculateAverage(int[] arr) {
        return (double) calculateSum(arr) / arr.length;
    }
    
    /**
     * Print array elements
     * @param arr The array to print
     * @param label Label for the array
     */
    public static void printArray(int[] arr, String label) {
        System.out.print(label + ": ");
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("========================================");
        System.out.println("      Array Manipulation Demo");
        System.out.println("========================================");
        
        try {
            // Get array size
            System.out.print("\nEnter the size of array: ");
            int size = scanner.nextInt();
            
            if (size <= 0) {
                System.out.println("Array size must be positive!");
                return;
            }
            
            int[] arr = new int[size];
            
            // Get array elements
            System.out.println("Enter " + size + " integers:");
            for (int i = 0; i < size; i++) {
                System.out.print("Element " + (i + 1) + ": ");
                arr[i] = scanner.nextInt();
            }
            
            // Display original array
            System.out.println("\n--- Original Array ---");
            printArray(arr, "Array");
            
            // Array statistics
            System.out.println("\n--- Array Statistics ---");
            System.out.println("Size: " + arr.length);
            System.out.println("Maximum: " + findMax(arr));
            System.out.println("Minimum: " + findMin(arr));
            System.out.println("Sum: " + calculateSum(arr));
            System.out.printf("Average: %.2f%n", calculateAverage(arr));
            
            // Sorting demonstration
            System.out.println("\n--- Sorting Demonstration ---");
            
            // Bubble Sort
            int[] arr1 = arr.clone();
            long startTime = System.nanoTime();
            bubbleSort(arr1);
            long endTime = System.nanoTime();
            printArray(arr1, "Bubble Sort Result");
            System.out.printf("Time taken: %.4f ms%n", (endTime - startTime) / 1000000.0);
            
            // Selection Sort
            int[] arr2 = arr.clone();
            startTime = System.nanoTime();
            selectionSort(arr2);
            endTime = System.nanoTime();
            printArray(arr2, "Selection Sort Result");
            System.out.printf("Time taken: %.4f ms%n", (endTime - startTime) / 1000000.0);
            
            // Arrays.sort (built-in)
            int[] arr3 = arr.clone();
            startTime = System.nanoTime();
            Arrays.sort(arr3);
            endTime = System.nanoTime();
            printArray(arr3, "Arrays.sort Result");
            System.out.printf("Time taken: %.4f ms%n", (endTime - startTime) / 1000000.0);
            
            // Searching demonstration
            System.out.println("\n--- Searching Demonstration ---");
            System.out.print("Enter a number to search: ");
            int target = scanner.nextInt();
            
            // Linear Search on original array
            int linearResult = linearSearch(arr, target);
            if (linearResult != -1) {
                System.out.println("Linear Search: Found at index " + linearResult);
            } else {
                System.out.println("Linear Search: Not found");
            }
            
            // Binary Search on sorted array
            int binaryResult = binarySearch(arr1, target);
            if (binaryResult != -1) {
                System.out.println("Binary Search: Found at index " + binaryResult + " (in sorted array)");
            } else {
                System.out.println("Binary Search: Not found");
            }
            
            System.out.println("\n========================================");
            System.out.println("   Array manipulation completed!");
            System.out.println("========================================");
            
        } catch (Exception e) {
            System.out.println("Error: Invalid input. Please enter valid integers.");
        } finally {
            scanner.close();
        }
    }
}