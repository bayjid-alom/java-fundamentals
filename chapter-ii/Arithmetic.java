public class Arithmetic {
    public static void main(String[] args) {

        int a = 10, b = 15, c = 20;
        float d;
        int result;

        d = (float) a / (float) b;
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("Divide = " + d);

        result = b % a;
        System.out.println("Modulus = " + result);

        result = a * b + c;
        System.out.println("Expression1 = " + result);

        result = a + b * c;
        System.out.println("Expression2 = " + result);
    }

}

/**
 * a = 10
 * b = 15
 * c = 20
 * Divide = 0.6666667
 * Modulus = 5
 * Expression1 = 170
 * Expression2 = 310
 */
