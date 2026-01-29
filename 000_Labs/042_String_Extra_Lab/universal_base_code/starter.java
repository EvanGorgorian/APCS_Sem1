/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		BaseClass test = new BaseClass();
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter a sentence.");
		String phrase = scanner.nextLine();
		String reversed = test.reverseWords(phrase);
		System.out.println(reversed);


		
	}
}
