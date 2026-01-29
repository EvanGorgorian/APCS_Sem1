/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the starting number: ");
        int start = scanner.nextInt();
        System.out.print("Enter a bigger number then the first one: ");
        int end = scanner.nextInt();
        System.out.println((int)(Math.random()*(end-(start)+start)));
        System.out.println((int)(Math.random()*(end-(start)+start)));
        System.out.println((int)(Math.random()*(end-(start)+start)));
        System.out.println((int)(Math.random()*(end-(start)+start)));
        System.out.println((int)(Math.random()*(end-(start)+start)));
        
	}    
}