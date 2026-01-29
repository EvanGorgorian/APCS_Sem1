/*
 *	Author:
 *  Date:
*/

import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws FileNotFoundException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the file name of one of the text files in the 'books' folder: (Ex: test.txt)");
		String textFile = sc.nextLine();		// This is one of the files in the 'books' folder. It MUST exist.
		String[] arr = fillArray(textFile);		// Fills the array with words from the file.
		System.out.println();

		while(true){
			System.out.println("What action would you like to take?");
			System.out.println("1. Check text file (file)");
			System.out.println("2. Print the text given (print)");
			System.out.println("3. Print the text backwards (printBack)");
			System.out.println("4. Print a certain number of words (printNum)");
			System.out.println("5. Change the text file (change)");
			System.out.println("6. Check the number of words in a text (check)");
			System.out.println("7. Most common word (common)");
			String choice = sc.nextLine();
			System.out.println();

			if(choice.equals("1") || choice.equalsIgnoreCase("file")){
				System.out.println("Current file: " + textFile);
				System.out.println("Number of words: " + arr.length);
			}

			else if(choice.equals("2") || choice.equalsIgnoreCase("print")){
				printsArray(arr);
			}

			else if(choice.equals("3") || choice.equalsIgnoreCase("printBack")){
				printsArrayBack(arr);
			}

			else if(choice.equals("4") || choice.equalsIgnoreCase("printNum")){
				System.out.println("How many words?");
				int num = Integer.parseInt(sc.nextLine());
				printsNumber(arr, num);
			}

			else if(choice.equals("5") || choice.equalsIgnoreCase("change")){
				System.out.println("Enter new file name:");
				textFile = sc.nextLine();
				arr = fillArray(textFile);
				System.out.println("File changed successfully!");
			}

			else if(choice.equals("6") || choice.equalsIgnoreCase("check")){
				System.out.println("Enter word to check:");
				String search = sc.nextLine();
				int count = checksArray(arr, search);
				System.out.println("The word \"" + search + "\" appears " + count + " times.");
			}

			else if(choice.equals("7") || choice.equalsIgnoreCase("common")){
				String common = mostCommon(arr);
				System.out.println("Most common word: " + common);
			}

			else{
				System.out.println("Invalid choice. Try again.");
			}

			System.out.println("----------");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The printsArray method prints the entire array given.
	*/
	public static void printsArray(String[] arr){
		for(String word : arr){
			System.out.print(word + " ");
		}
		System.out.println();
	}


	/* ---------------------------------------------------------------------------------------
		The printsArrayBack method prints the entire array given in opposite order.
	*/
	public static void printsArrayBack(String[] arr){
		for(int i = arr.length - 1; i >= 0; i--){
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}


	/* ---------------------------------------------------------------------------------------
		The printsNumber method prints "num" words out of the entire given array.
		If the number is larger than the number of words in the array, it tells the user too large and to try again.
	*/
	public static void printsNumber(String[] arr, int num){
		if(num > arr.length){
			System.out.println("Number too large. Try again.");
			return;
		}
		for(int i = 0; i < num; i++){
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}


	/* ---------------------------------------------------------------------------------------
		The checksArray method checks the given array for a given String.
		It counts the number of occurences that the given String shows up.
		The count is returned to the call.
	*/
	public static int checksArray(String[] arr, String check){
		int count = 0;
		for(String word : arr){
			if(word.equalsIgnoreCase(check)){
				count++;
			}
		}
		return count;
	}
	
	/* ---------------------------------------------------------------------------------------
		The mostCommon method finds the most common word in the given array.
		It returns the String of the most common word.
	*/
	public static String mostCommon(String[] arr){
		HashMap<String, Integer> map = new HashMap<>();

		for(String word : arr){
			String key = word.toLowerCase();
			map.put(key, map.getOrDefault(key, 0) + 1);
		}

		String mostCommon = "";
		int maxCount = 0;

		for(String key : map.keySet()){
			if(map.get(key) > maxCount){
				maxCount = map.get(key);
				mostCommon = key;
			}
		}

		return mostCommon;
	}




	// ---------------------------------------------------------------------------------------
	/*
		The fillArray method returns an array filled of all of the words in a given text file (String).
		Each word is slotted into its own index in the array.
		The array length is the number of words in the text file.
		A precondition is that "String args" must be a valid .txt file stored in the "books" folder.
	*/
	public static String[] fillArray(String arg) throws FileNotFoundException {
		File text = new File("./books/" + arg);
		Scanner sc = new Scanner(text);
		int lineNumber = 0;
		while(sc.hasNext()){
			sc.next();
			lineNumber++;
		}

		String[] arr = new String[lineNumber];
		sc = new Scanner(text);
		for(int i = 0; i < lineNumber; i++){
			arr[i] = sc.next();
        }
		return arr;
	}

}
