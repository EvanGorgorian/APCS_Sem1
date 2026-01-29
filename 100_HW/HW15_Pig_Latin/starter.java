/*
   * Author:
   * Date:
   * Collaborator(s):
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter a sentence: ");
		String sentence = sc.nextLine();
		String vowels = "aeiouAEIOU";
		String[] words = sentence.split(" ");

		for (int i = 0; i < words.length; i++) {
			String word = words[i];

			String FL = word.substring(0, 1);
			String SL = "";
			if (word.length() > 1) {
				SL = word.substring(1, 2);
			}

			if (vowels.indexOf(FL) != -1) {
				System.out.print(word + "way ");
			}
			else if (word.length() > 1 && vowels.indexOf(FL) == -1 && vowels.indexOf(SL) == -1) {
				System.out.print(word.substring(2) + word.substring(0, 2) + "ay ");
			}
			else {
				System.out.print(word.substring(1) + FL + "ay ");
			}
		}
	}
}
