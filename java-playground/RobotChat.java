import java.util.Scanner;
import java.util.Random;

public class RobotChat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String name;

        String[] jokes = {
                "Why do programmers love Java? Because it is class!",
                "I need more RAM to remember you!",
                "404: Your joke not found!",
                "I am a robot, but I have feelings too!",
                "My favorite food is computer chips!"
        };

        String[] greetings = {
                "Hello! Nice to meet you!",
                "Hey! How are you?",
                "Welcome back, human!",
                "Hello! Ready to chat?"
        };

        String[] moods = {
                "I am feeling happy today!",
                "I am a little sleepy!",
                "I am feeling awesome!",
                "I need some coffee!"
        };

        System.out.println("================================");
        System.out.println("       ROBOT CHAT SYSTEM");
        System.out.println("================================");

        System.out.print("Enter your name: ");
        name = sc.nextLine();

        System.out.println("\nHello " + name + "!");
        System.out.println("I am Robo, your virtual friend.");

        int choice;

        do {
            System.out.println("\n========= CHAT MENU =========");
            System.out.println("1. Say Hello");
            System.out.println("2. Ask My Mood");
            System.out.println("3. Tell Me a Joke");
            System.out.println("4. Ask My Name");
            System.out.println("5. Give Me Motivation");
            System.out.println("6. Exit Chat");

            System.out.print("\nChoose an option: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println(greetings[random.nextInt(greetings.length)]);
                    break;

                case 2:
                    System.out.println(moods[random.nextInt(moods.length)]);
                    break;

                case 3:
                    System.out.println(jokes[random.nextInt(jokes.length)]);
                    break;

                case 4:
                    System.out.println("My name is Robo!");
                    System.out.println("I am your Java friend.");
                    break;

                case 5:
                    System.out.println("Never give up!");
                    System.out.println("Keep learning Java!");
                    System.out.println("Your future is bright!");
                    break;

                case 6:
                    System.out.println("Goodbye " + name + "!");
                    System.out.println("See you again!");
                    break;

                default:
                    System.out.println("Invalid choice!");
                    System.out.println("Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
