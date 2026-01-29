/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("U wanna be a Wizard, Warrior, or Rouge");
		String build = sc.nextLine();
		if (build.equals("Wizard")){
			System.out.println("Congrats you have chosen to be a wizard");
		}
		else if (build.equals("wizard")){
			System.out.println("Congrats you have chosen to be a wizard");
		}
		else if (build.equals("Warrior")){
			System.out.println("Congrats you have chosen to be a warrior");
		}
		else if (build.equals("warrior")){
			System.out.println("Congrats you have chosen to be a warrior");
		}
		else if (build.equals("Rogue")){
			System.out.println("Congrats you have chosen to be a rogue");
		}
		else if (build.equals("rogue")){
			System.out.println("Congrats you have chosen to be a rogue");
		}
		else {
			System.out.println("That is not an avaible build");
		}
		
		
	}
}
