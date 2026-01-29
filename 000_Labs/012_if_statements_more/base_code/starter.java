/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Give a num");
		int a = sc.nextInt();
		sc.nextLine();
		System.out.println("Give a second num");
		int b = sc.nextInt();
		sc.nextLine();
		
		if(a==b){
			System.out.println("they are the same");
		}
		
		if(a!=b){
			System.out.print("they are different");
		}
	}
}
