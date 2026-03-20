import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random ran = new Random();

        String[] choices = {"rock","paper","scissors"};
        String playerChoice;
        String computerChoice;
        String playAgain = "yes";

        do {
            System.out.println("****************************************");
            System.out.println("Welcome to JAVA ROCK PAPER SCISSORS GAME");
            System.out.println("****************************************");
            System.out.println();
            System.out.print("Enter your choice(rock, paper, scissors): ");
            playerChoice = sc.nextLine().toLowerCase();

            if(!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissors")){
                System.out.println("Invalid Choice!");
                continue;
            }
            computerChoice = choices[ran.nextInt(0,3)];
            System.out.println("Computer choice is: " + computerChoice);

            if (playerChoice.equals(computerChoice)){
                System.out.println("It is a tie!");
            } else if ((playerChoice.equals("rock") && computerChoice.equals("scissors"))
                    || (playerChoice.equals("paper") && computerChoice.equals("rock"))
                    ||  (playerChoice.equals("scissors") && computerChoice.equals("paper"))) {
                System.out.println("You Win!");
            }
            else {
                System.out.println("You Lose!");
            }
            System.out.print("Do you wanna play again: ");
            playAgain = sc.nextLine().toLowerCase();
        }while(playAgain.equals("yes"));

        System.out.println("Thank you for playing.");


    }
}
