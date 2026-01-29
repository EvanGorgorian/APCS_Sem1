/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;

public class BaseClass {
	Scanner sc = new Scanner(System.in);

	public void sassBack() {
		System.out.println("Enter your pet peeve.");
		String peeve = sc.nextLine();

		System.out.println("Did you just say \"" + peeve + "\" is your pet peeve?");
		System.out.println("\tWow how dare you. \\\\ Get out of here!");
	}
}
