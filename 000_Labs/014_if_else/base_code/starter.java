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
		
		if (a == guess){
			System.out.print("You got it right");
		}
		else{
			System.out.print("You got it wrong");
		}
		
		
		
		
		
	}
}
