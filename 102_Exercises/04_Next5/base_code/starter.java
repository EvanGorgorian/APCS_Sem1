/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("whats ur #");
		double number = sc.nextInt();
		System.out.println("Next 5 integers:");
    	for (int a = 1; a <= 5; a++) {
			System.out.println(number + a);
    	}
		System.out.println("Next 5 multiples:");
		for (int b = 1; b <= 5; b++) {
			System.out.println(number * b);
		}
		System.out.println("Divided by 100:");
			System.out.println(number/100);
			
		System.out.println("Divided by 10:");
			System.out.println(number/10);
	}
}
