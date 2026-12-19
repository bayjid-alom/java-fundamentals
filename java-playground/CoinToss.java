import java.util.Random;

public class CoinToss {

    public static void main(String[] args) {
        Random random = new Random();
        if (random.nextBoolean()) {
            System.out.println("Heads!");
        } else {
            System.out.println("Tails!");
        }
    }
}
