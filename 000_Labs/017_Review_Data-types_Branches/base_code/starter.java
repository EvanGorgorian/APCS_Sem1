/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Your name good sir");
		String name = sc.nextLine();
		System.out.println("What is title");
		String title = sc.nextLine();
		
		System.out.println("U wanna be a Tank, Support, or Damage Dealer");
		String build = sc.nextLine();
		if (build.equals("tank")){
			System.out.println("Congrats you have chosen to be a tank");
		}
		else if (build.equals("Tank")){
			System.out.println("Congrats you have chosen to be a tank");
		}
		else if (build.equals("support")){
			System.out.println("Congrats you have chosen to be a support");
		}
		else if (build.equals("Support")){
			System.out.println("Congrats you have chosen to be a support");
		}
		else if (build.equals("Damage Dealer")){
			System.out.println("Congrats you have chosen to be a damage dealer");
		}
		else if (build.equals("damage dealer")){
			System.out.println("Congrats you have chosen to be a damage dealer");
		}
		else {
			System.out.println("That is not an avaible build");
		}
		
		int points = 20;
		
		
		SOPln("");
		SOPln("You have been given 20 skill points");
		SOPln("Strength(1-10):");
		int strength = sc.nextInt();
		sc.nextLine();
		int stats = points - strength;
		SOPln("You have " + stats + " to spend");
		
		SOPln("Dexterity(1-10):");
		int dexterity = sc.nextInt();
		sc.nextLine();
		stats = stats - dexterity;
		SOPln("You have " + stats + " to spend");
		
		SOPln("Intelligence(1-10):");
		int intelligence = sc.nextInt();
		sc.nextLine();
		stats = stats - intelligence;
		SOPln("You have " + stats + " to spend");
		
		SOPln("Charisma(1-10):");
		int charisma = sc.nextInt();
		sc.nextLine();
		stats = stats - charisma;
		SOPln("You have " + stats + " to spend");
		
		SOPln("");
		SOPln("---------------------------------------------");
		SOPln("You are " + name + " " + title + " of CVHS");
		SOPln("You are a " + build + " with these stats:");
		SOPln("Strength - " + strength);
		SOPln("Dexterity - " + dexterity);
		SOPln("Intelligence - " + intelligence);
		SOPln("Charisma - " + charisma);
		SOPln("");
		SOPln("");
		SOPln("Good luck on your journey");
	}
	public static void SOP(String output){
		System.out.print(output);
	}
	public static void SOPln(String output){
		System.out.println(output);
	}
	
}
