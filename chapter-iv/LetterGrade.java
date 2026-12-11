
public class LetterGrade {
    public static void main(String[] args) {

        int marks = 78;
        String grade = null;

        switch (marks / 10) {
            case 10:
            case 9:
            case 8:
                grade = "A+";
                break;
            case 7:
                grade = "B";
                break;
            case 6:
                grade = "C";
                break;
            case 5:
                grade = "D";
                break;
            default:
                grade = "F";

        }

        System.out.println("Letter grade = " + grade);

    }

}

/**
 * Switch ব্যবহার করে Letter Grade নির্ণয়।
 *
 * ১. marks / 10 কীভাবে কাজ করে:
 * Marks-কে ১০ দিয়ে ভাগ করে প্রাপ্ত result
 * অনুযায়ী switch-এর case নির্ধারণ করা হয়।
 *
 * Marks Range marks / 10 Case
 * ----------------------------------
 * 100 10 case 10
 * 90-99 9 case 9
 * 80-89 8 case 8
 * 70-79 7 case 7
 * 60-69 6 case 6
 * 50-59 5 case 5
 * 0-49 0-4 default
 *
 * ২. একাধিক Case-এ একই Grade নির্ধারণ:
 *
 * ৮০-১০০ Marks-এর জন্য A+ নির্ধারণ করতে
 * case 10, case 9 এবং case 8 একসাথে ব্যবহার করা হয়েছে।
 *
 * কারণ:
 * - 100 / 10 = 10
 * - 90-99 / 10 = 9
 * - 80-89 / 10 = 8
 *
 * তিনটি Case-এর জন্য একই Grade প্রয়োজন হওয়ায়
 * একটি Block-এর মধ্যেই Grade Assign করা যায়।
 *
 * ৩. Fall-through:
 *
 * পরপর একাধিক Case-এর মাঝে break না থাকলে
 * পরবর্তী Case-এ Execution চলতে থাকে।
 *
 * Grade Assign করার পর break ব্যবহার করলে
 * switch থেকে Execution বের হয়ে যায়।
 *
 * ৪. Integer Division:
 *
 * দুটি int Value ভাগ করলে দশমিক অংশ বাদ পড়ে যায়।
 * যেমন: 79 / 10 = 7
 *
 * তাই 79 Marks-এর জন্য case 7 Execute হবে।
 */
