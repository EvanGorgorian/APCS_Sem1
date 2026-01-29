/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		SOPln("Welcome tot he slot machine");
		SOPln("Here are the rules");
		SOPln("1. Each player starts with $100.");
		SOPln("2. Input a wager less than your total amount of money.");
		SOPln("3. The slot machine will roll 3 numbers from 1 to 10.");
		SOPln("	a. If two numbers match, you double your money.");
		SOPln("	b. If three numbers match, you triple your money.");
		SOPln("	c. If none match, you lose your money.");
		SOPln("-------------------------------------------------------------");
		SOPln("Would you like to play the slots(Yes/yes");
		String choice = sc.nextLine();
		int money = 100;
		
		
		if(x.equals("Yes")){
			SOPln("How much would you like to bet");
			int bet = sc.nextInt();
			sc.nextLine();
			
		}
		else if(choice.equals("yes")){
			
		}
		else{
			SOPln("have a good day");
		}
		
		
		
		
		
		
		
		
		
		
	}
	public static void SOP(String output){
		System.out.print(output);
	}
	public static void SOPln(String output){
		System.out.println(output);
	}
}
