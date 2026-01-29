/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		SOPln("Gimme your name");
		String name = sc.nextLine();
		SOPln("Gimme a int");
		int times = sc.nextInt();
		sc.nextLine();
		int x = 0;
		
		while(true){
			if(x >= times){
				break;
			}
			SOPln(name);
			x = x + 1;
		}




















		
	}
	public static void SOP(String output){
		System.out.print(output);
	}
	public static void SOPln(String output){
		System.out.println(output);
	}
}
