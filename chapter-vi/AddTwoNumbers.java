class Addition {

    int num1 = 20;
    int num2 = 30;

    void calculate() {
        int sum = num1 + num2;

        System.out.println("First Number: " + num1);
        System.out.println("Second Number: " + num2);
        System.out.println("Sum: " + sum);
    }
}

public class AddTwoNumbers {
    public static void main(String[] args) {

        Addition obj = new Addition();

        obj.calculate();

    }
}
