/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("whats ur name");
		String name = sc.nextLine();
		System.out.println("how old are u");
		int age = sc.nextInt();
		sc.nextLine();
		System.out.println("what month were u born in");
		String month = sc.nextLine();
		System.out.println("what day were u born");
		int day = sc.nextInt();
		sc.nextLine();
		System.out.println("what year were u born");
		int year = sc.nextInt();
		sc.nextLine();
		System.out.println("how much is a buck fifty");
		double buck = sc.nextDouble();
		
		System.out.println("Your name is " + name);
		System.out.println("You are " + age);
		System.out.println("You were born in " + month);
		System.out.println("On " + day);
		System.out.println("In the year " + year);
		System.out.println("A buck fifty is " + buck);
	}
}
