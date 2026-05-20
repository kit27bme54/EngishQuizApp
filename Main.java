import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = 0;

        System.out.println("===== ENGLISH QUIZ APPLICATION =====");

        // Question 1
        System.out.println("\n1. Choose the correct spelling:");
        System.out.println("A. Enviroment");
        System.out.println("B. Environment");
        System.out.println("C. Envirnoment");
        System.out.print("Your answer: ");

        String ans1 = sc.nextLine();

        if(ans1.equalsIgnoreCase("B")) {
            score++;
        }

        // Question 2
        System.out.println("\n2. What is the synonym of 'Happy'?");
        System.out.println("A. Sad");
        System.out.println("B. Angry");
        System.out.println("C. Joyful");
        System.out.print("Your answer: ");

        String ans2 = sc.nextLine();

        if(ans2.equalsIgnoreCase("C")) {
            score++;
        }

        // Question 3
        System.out.println("\n3. Fill in the blank:");
        System.out.println("She ____ going to school.");
        System.out.println("A. is");
        System.out.println("B. are");
        System.out.println("C. am");
        System.out.print("Your answer: ");

        String ans3 = sc.nextLine();

        if(ans3.equalsIgnoreCase("A")) {
            score++;
        }

        // Final Score
        System.out.println("\n===== QUIZ COMPLETED =====");
        System.out.println("Your Score: " + score + "/3");

        if(score == 3) {
            System.out.println("Excellent!");
        } else if(score == 2) {
            System.out.println("Good Job!");
        } else {
            System.out.println("Keep Practicing!");
        }

        sc.close();
    }
}