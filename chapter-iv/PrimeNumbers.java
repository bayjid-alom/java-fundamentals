public class PrimeNumbers {
    public static void main(String[] args) {

        for (int number = 2; number <= 25; number++) {
            boolean isPrime = true;

            for (int divisor = 2; divisor < number; divisor++) {
                if (number % divisor == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(number + " ");  // 2 3 5 7 11 13 17 19 23 
                // System.out.println(number);  // column order (ln = new line)
            }
        }
    }
}
