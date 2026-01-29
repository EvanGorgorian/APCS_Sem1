/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("gimme a #");
		int temp = sc.nextInt();
		double c = (temp-32)/1.8;;
		System.out.print(c);
	}
}
