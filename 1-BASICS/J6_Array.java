/*
 =================================================================
                    Arrays in Java - Detailed Notes
 =================================================================


// ➤ What is an Array?
// • An array is a collection of similar data types stored in contiguous memory locations.
// • Used to store multiple values under a single variable name.

➤ Key Properties:
• Fixed size – cannot resize after creation.
• Index-based – starts from 0 to (length - 1).
• Homogeneous – same data type elements.
• Stored in contiguous memory locations.
• Mutable – array elements can be changed after creation.

➤ Declaration:
int[] arr;   // Recommended
int arr[];   // Also valid


// ➤ Multidimensional Arrays:
// int[][] matrix = new int[3][4]; // 3 rows, 4 columns

// ➤ Jagged Arrays: Rows with different lengths
// ➤ Arrays as Parameters: Arrays can be passed to methods
// ➤ Arrays as Return Type: Methods can return arrays
// ➤ Limitations: Fixed size, only one data type, less flexible than ArrayList


 */













import java.util.Arrays;   // for Arrays.toString() method

public class J6_Array {

    public static void main(String[] args) {

        int[] arr;                                  // Declaration of an array variable
        arr = new int[5];                           // Creation: array of size 5 with default values (0)
        System.out.println(arr);                    // prints reference (memory address), not elements
        System.out.println(Arrays.toString(arr));   // prints array elements using Arrays.toString()

        int[] nums = {10, 20, 30, 40, 50};          // Declaration + Initialization together

        System.out.println("Element at index 2: " + nums[2]);                    // 30  Accessing elements
        nums[2] = 35;      
        System.out.println("Element at index 2 after modification: " + nums[2]); // 35  Modifying elements
        System.out.println("Length of nums array: " + nums.length);              // 5   Length of Array


        // ➤ Looping using for loop
        System.out.print("Elements using for loop: ");
        for(int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();

        // ➤ Looping using enhanced for loop
        System.out.print("Elements using enhanced for loop: ");
        for(int n : nums) {
            System.out.print(n + " ");
        }
        System.out.println();

        // ➤ Multidimensional Array
        int[][] matrix = new int[3][4];  // 3 rows, 4 columns
        matrix[0][0] = 10;
        matrix[1][2] = 20;

        // ➤ Declaration + Initialization of 2D Array
        int[][] table = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // ➤ Looping through 2D Array
        System.out.println("Printing table (2D array):");
        for(int i = 0; i < table.length; i++) {
            for(int j = 0; j < table[i].length; j++) {
                System.out.print(table[i][j] + " ");
            }
            System.out.println();
        }

        // ➤ Jagged Array Example
        int[][] jagged = new int[3][];
        jagged[0] = new int[2]; // first row has 2 columns
        jagged[1] = new int[4]; // second row has 4 columns
        jagged[2] = new int[3]; // third row has 3 columns

        // ➤ Initializing jagged array
        for(int i = 0; i < jagged.length; i++) {
            for(int j = 0; j < jagged[i].length; j++) {
                jagged[i][j] = i + j;
            }
        }

        // ➤ Printing jagged array
        System.out.println("Printing jagged array:");
        for(int i = 0; i < jagged.length; i++) {
            for(int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println();
        }

    }

    // ➤ Array as Parameter
    static void printArray(int[] arr) {
        for(int n : arr) {
            System.out.print(n + " ");
        }
    }

    // ➤ Array as Return Type
    static int[] createArray() {
        int[] a = {1,2,3,4,5};
        return a;
    }
}
