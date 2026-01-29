/*
 *	Author:
 *  Date:
 * 	Collaborator:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Guessing Game");
        int r = (int)(Math.random() * 3 + 1); 
        String answer = "";
        String hint1 = "";
        String hint2 = "";
        if (r == 1) {
            answer = "apple";
            hint1 = "It's a fruit.";
            hint2 = "It keeps the doctor away.";
        }
        else if (r == 2) {
            answer = "elephant";
            hint1 = "It's a large animal.";
            hint2 = "It has a long trunk.";
        }
        else if (r == 3) {
            answer = "piano";
            hint1 = "It has keys but no locks.";
            hint2 = "You can play music on it.";
        }
        System.out.println("Hint 1: " + hint1);
        System.out.println("Hint 2: " + hint2);
        System.out.print("What's your guess? ");
        String guess = sc.nextLine();
        if (guess.equalsIgnoreCase(answer)) {
            System.out.println("Correct! Great job!");
        }
        else {
            System.out.println("Wrong! The correct answer was: " + answer);
        }

		
		
		
		
		
		
		
		
		
		
		
        
	}
}
