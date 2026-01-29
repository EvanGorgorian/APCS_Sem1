/*
 *	Author:  
 *  Date: 
*/

package pkg;

public class BaseClass {
	int example = 0;

	public BaseClass() {
		// Constructor
	}

	public String reverseWords(String phrase) {
		String result = "";
		int end = phrase.length();

		while (end > 0) {
			int spaceIndex = phrase.lastIndexOf(" ", end - 1);

			String word;
			if (spaceIndex == -1) {
				word = phrase.substring(0, end);
			} else {
				word = phrase.substring(spaceIndex + 1, end);
			}

			if (result.isEmpty()) {
				result = word;
			} else {
				result += " " + word;
			}

			end = spaceIndex;
		}

		return result;
	}
}
