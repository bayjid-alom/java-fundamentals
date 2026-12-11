/*
Matrix Multiplication-এর শর্ত (Condition)
দুটি Matrix গুণ করার জন্য প্রথম Matrix-এর Column সংখ্যা এবং দ্বিতীয় Matrix-এর Row সংখ্যা সমান হতে হবে।
*/

public class Matrix {
    public static void main(String[] args) {
        int[][] matrix1 = { { 1, 2, 3 }, { 4, 5, 6 } };
        int[][] matrix2 = { { 2, 4, 6 }, { 1, 3, 5 } };

        int sum[][] = new int[2][3];

        // outer for loop
        for (int i = 0; i < 2; i++) {
            // inner for loop
            for (int j = 0; j < 3; j++) {
                sum[i][j] = matrix1[i][j] + matrix2[i][j];
                System.out.print(sum[i][j] + " ");
            }
            System.out.println(); // for new line
        }

    }

}
