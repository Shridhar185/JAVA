// Check if Two Matrices are Identical : O(N^2)
// Find Sum of Elements in a Matrix : O(N^2)
// Find Maximum Element of Each Row in a Matrix : O(N^2) 
// Transpose of a Matrix : O(N^2)
// Matrix Multiplication : O(N^3)
// Count Rows Sorted in Strictly Increasing or Decreasing Order in a Matrix : O(N^2) 
// Sort a 2D Matrix in Ascending Order : O(N^2 log N)
// Sort Each Row in a Matrix : O(N^2 log N)
// Sort Each Column in a Matrix : O(N^2 log N) 
// Search for an Element in a Sorted 2D Matrix Using Binary Search : O(log(m*n)) 
// Rotate a Matrix Anticlockwise by 90 Degrees : O(N^2)
// Rotate a Matrix by 90 Degrees Clockwise : O(N^2)
// Set Matrix Zeroes : O(N^2)











// Check if Two Matrices are Identical : O(N^2) =======================================================================================

/* 
public class j5_Matrix {
    public static boolean areIdentical(int[][] mat1, int[][] mat2) {
        if(mat1.length != mat2.length || mat1[0].length != mat2[0].length) {
            return false;
        }

        for(int i = 0; i < mat1.length; i++) {
            for(int j = 0; j < mat1[0].length; j++) {
                if(mat1[i][j] != mat2[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] matrix1 = {{1, 2, 3}, {4, 5, 6}};
        int[][] matrix2 = {{1, 2, 3}, {4, 5, 6}};
        int[][] matrix3 = {{1, 2, 3}, {4, 0, 6}};

        System.out.println("matrix1 and matrix2 are identical: " + areIdentical(matrix1, matrix2)); // true
        System.out.println("matrix1 and matrix3 are identical: " + areIdentical(matrix1, matrix3)); // false
    }
}
 */















// Find Sum of Elements in a Matrix : O(N^2) =======================================================================================

/* 
public class j5_Matrix {
    public static int findSum(int[][] mat) {
        int sum = 0;
        for(int i = 0; i < mat.length; i++) {
            for(int j = 0; j < mat[0].length; j++) {
                sum += mat[i][j];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3},{4, 5, 6},{7, 8, 9}};

        System.out.println("Sum of all elements in the matrix: " + findSum(matrix)); // 45
    }
}
 */













// Find Maximum Element of Each Row in a Matrix : O(N^2) =======================================================================================

/* 
public class j5_Matrix {
    public static void maxInEachRow(int[][] mat) {
        for(int i = 0; i < mat.length; i++) {
            int max = mat[i][0];
            for(int j = 1; j < mat[0].length; j++) {
                if(mat[i][j] > max) {
                    max = mat[i][j];
                }
            }
            System.out.println("Maximum element in row " + (i+1) + " : " + max);
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {{3, 5, 1, 8},
                          {7, 2, 9, 4},
                          {6, 0, 3, 5}};

        System.out.println("Matrix:");
        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        maxInEachRow(matrix);
    }
}
 */















// Transpose of a Matrix : O(N^2) =======================================================================================

/* 
public class j5_Matrix {
    public static int[][] transpose(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[][] transposed = new int[cols][rows];

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                transposed[j][i] = mat[i][j];
            }
        }

        return transposed;
    }

    public static void printMatrix(int[][] mat) {
        for(int i = 0; i < mat.length; i++) {
            for(int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3},
                          {4, 5, 6},
                          {7, 8, 9}};

        System.out.println("Original Matrix:");
        printMatrix(matrix);

        int[][] transposedMatrix = transpose(matrix);

        System.out.println("Transposed Matrix:");
        printMatrix(transposedMatrix);
    }
}
 */















// Matrix Multiplication : O(N^3) =======================================================================================

/* 
public class j5_Matrix {
    public static int[][] multiply(int[][] mat1, int[][] mat2) {
        int rows1 = mat1.length;
        int cols1 = mat1[0].length;
        int rows2 = mat2.length;
        int cols2 = mat2[0].length;

        // Check if multiplication is possible
        if(cols1 != rows2) {
            throw new IllegalArgumentException("Number of columns of first matrix must equal number of rows of second matrix");
        }

        int[][] result = new int[rows1][cols2];

        for(int i = 0; i < rows1; i++) {
            for(int j = 0; j < cols2; j++) {
                result[i][j] = 0;
                for(int k = 0; k < cols1; k++) {
                    result[i][j] += mat1[i][k] * mat2[k][j];
                }
            }
        }

        return result;
    }

    public static void printMatrix(int[][] mat) {
        for(int i = 0; i < mat.length; i++) {
            for(int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matrix1 = {{1, 2, 3},
                           {4, 5, 6}};

        int[][] matrix2 = {{7, 8},
                           {9, 10},
                           {11, 12}};

        System.out.println("Matrix 1:");
        printMatrix(matrix1);

        System.out.println("Matrix 2:");
        printMatrix(matrix2);

        int[][] product = multiply(matrix1, matrix2);

        System.out.println("Product of Matrix 1 and Matrix 2:");
        printMatrix(product);
    }
}
 */

















// Count Rows Sorted in Strictly Increasing or Decreasing Order in a Matrix : O(N^2) =======================================================================================

/* 
public class j5_Matrix {
    public static void countSortedRows(int[][] mat) {
        int increasingCount = 0;
        int decreasingCount = 0;

        for(int i = 0; i < mat.length; i++) {
            boolean isIncreasing = true;
            boolean isDecreasing = true;

            for(int j = 1; j < mat[0].length; j++) {
                if(mat[i][j] <= mat[i][j-1]) {
                    isIncreasing = false;
                }
                if(mat[i][j] >= mat[i][j-1]) {
                    isDecreasing = false;
                }
            }

            if(isIncreasing) {
                increasingCount++;
            }
            if(isDecreasing) {
                decreasingCount++;
            }
        }

        System.out.println("Number of rows in strictly increasing order: " + increasingCount);
        System.out.println("Number of rows in strictly decreasing order: " + decreasingCount);
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 3, 5, 7},
                          {9, 6, 4, 2},
                          {2, 2, 2, 2},
                          {4, 5, 6, 7}};

        System.out.println("Matrix:");
        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        countSortedRows(matrix);
    }
}
 */












// Sort a 2D Matrix in Ascending Order : O(N^2 log N) =======================================================================================

/* 
import java.util.Arrays;

public class j5_Matrix {
    public static void sortMatrix(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[] temp = new int[rows * cols];

        // Flatten the matrix into 1D array
        int k = 0;
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                temp[k++] = mat[i][j];
            }
        }

        // Sort the 1D array
        Arrays.sort(temp);

        // Fill back the sorted elements into the matrix
        k = 0;
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                mat[i][j] = temp[k++];
            }
        }
    }

    public static void printMatrix(int[][] mat) {
        for(int i = 0; i < mat.length; i++) {
            for(int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {{9, 8, 7},{6, 5, 4},{3, 2, 1}};

        System.out.println("Original Matrix:");
        printMatrix(matrix);

        sortMatrix(matrix);

        System.out.println("Sorted Matrix in Ascending Order:");
        printMatrix(matrix);
    }
}
 */















// Sort Each Row in a Matrix : O(N^2 log N) =======================================================================================

/* 
import java.util.Arrays;

public class j5_Matrix {
    public static void sortEachRow(int[][] mat) {
        for(int i = 0; i < mat.length; i++) {
            Arrays.sort(mat[i]);
        }
    }

    public static void printMatrix(int[][] mat) {
        for(int i = 0; i < mat.length; i++) {
            for(int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {{3, 5, 1, 8},
                          {7, 2, 9, 4},
                          {6, 0, 3, 5}};

        System.out.println("Original Matrix:");
        printMatrix(matrix);

        sortEachRow(matrix);

        System.out.println("Matrix after sorting each row:");
        printMatrix(matrix);
    }
}
 */















// Sort Each Column in a Matrix : O(N^2 log N) =======================================================================================

/* 
import java.util.Arrays;
public class j5_Matrix {
    public static void sortEachColumn(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;

        for(int j = 0; j < cols; j++) {
            int[] temp = new int[rows];
            for(int i = 0; i < rows; i++) {         // Extract the column into temp array
                temp[i] = mat[i][j];
            }
            Arrays.sort(temp);                      // Sort the temp array
            for(int i = 0; i < rows; i++) {         // Put back sorted values into the column
                mat[i][j] = temp[i];
            }
        }
    }

    public static void printMatrix(int[][] mat) {
        for(int i = 0; i < mat.length; i++) {
            for(int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {{3, 5, 1, 8},
                          {7, 2, 9, 4},
                          {6, 0, 3, 5}};

        System.out.println("Original Matrix:");
        printMatrix(matrix);

        sortEachColumn(matrix);

        System.out.println("Matrix after sorting each column:");
        printMatrix(matrix);
    }
}
 */















// Search for an Element in a Sorted 2D Matrix Using Binary Search : O(log(m*n)) =====================================================

/* 
public class j5_Matrix {
    public static boolean searchMatrix(int[][] mat, int target) {
        int rows = mat.length;
        int cols = mat[0].length;

        int low = 0;
        int high = rows * cols - 1;

        while(low <= high) {
            int mid = low + (high - low) / 2;
            int midElement = mat[mid / cols][mid % cols];  // Map 1D index to 2D indices

            if(midElement == target) {
                return true;
            } else if(midElement < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 3, 5, 7},
                          {10, 11, 16, 20},
                          {23, 30, 34, 50}};

        int target1 = 3;
        int target2 = 13;

        System.out.println("Is " + target1 + " present in the matrix? " + searchMatrix(matrix, target1)); // true
        System.out.println("Is " + target2 + " present in the matrix? " + searchMatrix(matrix, target2)); // false
    }
}
 */















// Rotate a Matrix Anticlockwise by 90 Degrees : O(N^2) =======================================================================================

/* 
public class j5_Matrix {
    public static void rotateAnticlockwise(int[][] mat) {
        int n = mat.length;

        // Step 1: Transpose the matrix
        for(int i = 0; i < n; i++) {
            for(int j = i+1; j < n; j++) {
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }

        // Step 2: Reverse each column
        for(int j = 0; j < n; j++) {
            int top = 0;
            int bottom = n - 1;
            while(top < bottom) {
                int temp = mat[top][j];
                mat[top][j] = mat[bottom][j];
                mat[bottom][j] = temp;
                top++;
                bottom--;
            }
        }
    }

    public static void printMatrix(int[][] mat) {
        for(int i = 0; i < mat.length; i++) {
            for(int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3},
                          {4, 5, 6},
                          {7, 8, 9}};

        System.out.println("Original Matrix:");
        printMatrix(matrix);

        rotateAnticlockwise(matrix);

        System.out.println("Matrix after rotating 90 degrees anticlockwise:");
        printMatrix(matrix);
    }
}
 */













// Rotate a Matrix by 90 Degrees Clockwise : O(N^2) =======================================================================================

/* 
public class j5_Matrix {
    public static void rotateClockwise(int[][] mat) {
        int n = mat.length;

        // Step 1: Transpose the matrix
        for(int i = 0; i < n; i++) {
            for(int j = i+1; j < n; j++) {
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }

        // Step 2: Reverse each row
        for(int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;
            while(left < right) {
                int temp = mat[i][left];
                mat[i][left] = mat[i][right];
                mat[i][right] = temp;
                left++;
                right--;
            }
        }
    }

    public static void printMatrix(int[][] mat) {
        for(int i = 0; i < mat.length; i++) {
            for(int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3},
                          {4, 5, 6},
                          {7, 8, 9}};

        System.out.println("Original Matrix:");
        printMatrix(matrix);

        rotateClockwise(matrix);

        System.out.println("Matrix after rotating 90 degrees clockwise:");
        printMatrix(matrix);
    }
}
 */













// Set Matrix Zeroes : O(N^2) =======================================================================================

public class j5_Matrix {
    public static void setZeroes(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;

        boolean[] rowZero = new boolean[rows];
        boolean[] colZero = new boolean[cols];

        // Step 1: Mark rows and columns to be zeroed
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                if(mat[i][j] == 0) {
                    rowZero[i] = true;
                    colZero[j] = true;
                }
            }
        }

        // Step 2: Set rows to zero
        for(int i = 0; i < rows; i++) {
            if(rowZero[i]) {
                for(int j = 0; j < cols; j++) {
                    mat[i][j] = 0;
                }
            }
        }

        // Step 3: Set columns to zero
        for(int j = 0; j < cols; j++) {
            if(colZero[j]) {
                for(int i = 0; i < rows; i++) {
                    mat[i][j] = 0;
                }
            }
        }
    }

    public static void printMatrix(int[][] mat) {
        for(int i = 0; i < mat.length; i++) {
            for(int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3},
                          {4, 0, 6},
                          {7, 8, 9}};

        System.out.println("Original Matrix:");
        printMatrix(matrix);

        setZeroes(matrix);

        System.out.println("Matrix after setting zeroes:");
        printMatrix(matrix);
    }
}
