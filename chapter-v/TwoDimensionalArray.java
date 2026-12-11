public class TwoDimensionalArray {
    public static void main(String[] args) {

        // Declare and initialize a 2D array
        int[][] studentMarks = {
                { 80, 75, 90 },
                { 85, 70, 95 }
        };
        System.out.println("Student marks:");

        // Iterate through rows
        for (int row = 0; row < 2; row++) {
            // Iterate through columns
            for (int column = 0; column < 3; column++) {
                System.out.print(studentMarks[row][column] + " ");
            }
            // Move to the next line
            System.out.println();
        }

    }
}

/**
 * Student marks:
 * 80 75 90
 * 85 70 95
 */