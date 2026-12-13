import java.util.Scanner;

public class LetterGradeByUserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the student's mark (out of 100) : ");
        int mark = sc.nextInt();

        String grade;
        switch (mark / 10) {
            case 10:
            case 9:
            case 8:
                grade = "A+";
                break;

            case 7:
                grade = "A";
                break;
            case 6:
                grade = "B";
                break;
            case 5:
                grade = "C";
                break;
            case 4:
                grade = "D";
                break;

            default:
                grade = "F";
        }

        System.out.println("The student grade is = " + grade);

    }

}

/*
 * Enter the student's mark (out of 100) :
 * 85
 * The student grade is = A+
 * 
 * 
 * 
 * 
 * Enter the student's mark (out of 100) :
 * 45
 * The student grade is = D
 * 
 * 
 * 
 * Enter the student's mark (out of 100) :
 * 39
 * The student grade is = F
 */
