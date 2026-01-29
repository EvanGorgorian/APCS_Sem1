/*
 *	Author:
 *  Date:
 *	Collaborator(s):
*/

import java.util.Scanner;
import java.util.Random;

public class starter {

    // Method to generate a random object (rock, paper, or scissors)
    public static String getObject() {
        Random rand = new Random();
        int choice = rand.nextInt(3); // 0, 1, or 2
        if (choice == 0) {
            return "rock";
        } else if (choice == 1) {
            return "paper";
        } else {
            return "scissors";
        }
    }

    // Method to compare two choices and return winner
    // 0 = tie, 1 = player 1 wins, 2 = player 2 wins
    public static int compare2(String player1, String player2) {
        if (player1.equals(player2)) {
            return 0;
        } else if (
            (player1.equals("rock") && player2.equals("scissors")) ||
            (player1.equals("paper") && player2.equals("rock")) ||
            (player1.equals("scissors") && player2.equals("paper"))
        ) {
            return 1;
        } else {
            return 2;
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.print("Would you like to play? (yes/no/done): ");
            String answer = scan.nextLine().toLowerCase();

            if (answer.equals("yes")) {
                // User vs Computer
                String userChoice = "";
                while (true) {
                    System.out.print("Choose rock, paper, or scissors: ");
                    userChoice = scan.nextLine().toLowerCase();
                    if (userChoice.equals("rock") || userChoice.equals("paper") || userChoice.equals("scissors")) {
                        break;
                    } else {
                        System.out.println("Invalid choice. Please try again.");
                    }
                }

                String computerChoice = getObject();
                System.out.println("Computer chose: " + computerChoice);

                int result = compare2(userChoice, computerChoice);

                if (result == 0) {
                    System.out.println("It's a tie!");
                } else if (result == 1) {
                    System.out.println("You win!");
                } else {
                    System.out.println("Computer wins!");
                }

            } else if (answer.equals("no")) {
                // Computer vs Computer
                System.out.print("How many games should the computer play against itself? ");
                int numGames = 0;
                while (true) {
                    try {
                        numGames = Integer.parseInt(scan.nextLine());
                        if (numGames > 0) break;
                        System.out.println("Please enter a positive number.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number. Please enter a valid integer.");
                    }
                }

                int p1Wins = 0;
                int p2Wins = 0;
                int ties = 0;

                for (int i = 0; i < numGames; i++) {
                    String comp1 = getObject();
                    String comp2 = getObject();
                    int result = compare2(comp1, comp2);
                    if (result == 0) {
                        ties++;
                    } else if (result == 1) {
                        p1Wins++;
                    } else {
                        p2Wins++;
                    }
                }

                System.out.println("Results after " + numGames + " games:");
                System.out.println("Player 1 wins: " + p1Wins);
                System.out.println("Player 2 wins: " + p2Wins);
                System.out.println("Ties: " + ties);

            } else if (answer.equals("done")) {
                running = false;
                System.out.println("Thanks for playing!");
            } else {
                System.out.println("Invalid input. Please type yes, no, or done.");
            }
        }

        scan.close();
    }
}
