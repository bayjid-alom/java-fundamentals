public class SummationOnetoHundred {
    public static void main(String[] args) {

        int sum = 0;

        for (int i = 1; i <= 100; i++) {
            sum += i;
        }

        System.out.println("Summation between 1 to 100 = " + sum);
    }
}

// Summation between 1 to 100 = 5050