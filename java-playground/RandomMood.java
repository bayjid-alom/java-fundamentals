import java.util.Random;

public class RandomMood {
    public static void main(String[] args) {

        String[] moods = {
                "Happy", "Sad", "Excited",
                "Sleepy", "Motivated"
        };

        Random random = new Random();

        int index = random.nextInt(moods.length);

        System.out.println("Today's Mood: " + moods[index]);
    }
}
