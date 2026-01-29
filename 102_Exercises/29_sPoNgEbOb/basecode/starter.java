/*
	Author:
	Date:
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a phrase:");
		String s = sc.nextLine();
		System.out.println("");
		System.out.println("Your word/phrase as sPoNgE cAsE:");
		
		while(s.indexOf(" ") != -1){
			String word = s.substring(0, s.indexOf(" "));
			System.out.print(spongeWord(word) + " ");
			s = s.substring(s.indexOf(" ") + 1);
		}
		System.out.print(spongeWord(s));
		
	}
	
	
	public static String spongeWord(String word){
		String ans = "";
		for(int i = 0; i < word.length(); i++){
			String x = word.substring(i, i+1);
			if(i % 2 == 0){
				x = x.toLowerCase();
			}
			else{
				x = x.toUpperCase();
			}
			ans = ans + x;
		}
		return ans;
	}
}


