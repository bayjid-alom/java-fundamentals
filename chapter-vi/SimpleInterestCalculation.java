class SimpleInterest {

    double principal = 10000;
    double rate = 5;
    double time = 2;

    void calculateInterest() {

        double interest = (principal * rate * time) / 100;

        System.out.println("Principal: " + principal);
        System.out.println("Rate: " + rate + "%");
        System.out.println("Time: " + time + " years");
        System.out.println("Simple Interest: " + interest);
    }
}

public class SimpleInterestCalculation {
    public static void main(String[] args) {

        SimpleInterest obj = new SimpleInterest();

        obj.calculateInterest();

    }
}
