/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int a = (int)(Math.random()*1000 + 1);
		System.out.println("Pick a number 1-1000");
		int guess = sc.nextInt();
		sc.nextLine();
		
		if (guess < 1 || guess > 1000) {
            System.out.println("Your guess must be between 1 and 1000.");
        }
		else if (a <= guess){
			System.out.print("Your guess is lower then the number");
		}
		else if (a >= guess){
			System.out.print("Your guess is higher then the number");
		}
	}
}
