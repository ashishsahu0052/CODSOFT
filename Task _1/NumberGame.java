import java.util.*;

public class NumberGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("You have only 20 attempts user");
        System.out.println("did You want to play?");
        System.out.println("true- for yes , false - for no");
        boolean wantToPlay = input.nextBoolean();
        int result = 0;
        int round = 0;
        int roundResult = 0;
        int totalResult = 0;
        while (wantToPlay) {
            round++;
            result = guessingNumber();
            roundResult = roundResult + result;
            System.out.println("your score of this round  is " + result);
            System.out.println("want to play again");
            System.out.println("true- for yes , false - for no");
            wantToPlay = input.nextBoolean();
            if (!wantToPlay) {
                totalResult = Math.round((roundResult / round));
                System.out.println("your overall result is " + totalResult + "%");
            }

        }

    }

    public static int guessingNumber() {
        int genNum = (int) Math.round(Math.random() * 100 + 1);
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the guessed Number");
        int guessNum = input.nextInt();
        int score = 0;
        int attempt = 0;
        int totalAttempt = 20;
        do {
            attempt++;
            if (guessNum < genNum) {
                System.out.println("guesss a little bigger number");
                guessNum = input.nextInt();
                totalAttempt--;

            }

            else {
                System.out.println("guess a little small number");
                guessNum = input.nextInt();
                totalAttempt--;
            }
            if (genNum == guessNum) {
                score++;
                System.out.println("you guessed the number");
                return (int) Math.round(((double) score / attempt) * 100);
            }

        } while (guessNum != genNum && totalAttempt != 0);
        return (int) Math.round(((double) score / attempt) * 100);

    }
}