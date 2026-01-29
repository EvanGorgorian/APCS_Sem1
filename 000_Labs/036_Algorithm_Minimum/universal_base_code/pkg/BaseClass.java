/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class BaseClass {
	int example = 0;

	public BaseClass() {
		int minSize = 51;
		int maxSize = 200;

		int size = (int)(Math.random() * (maxSize - minSize + 1)) + minSize;
		int numbers[] = new int[size];

		for (int i = 0; i < numbers.length; i++) {
			numbers[i] = (int)(Math.random() * 100) + 1;
		}

		System.out.println("The elements are:");
		System.out.println("---------------------------------");

		for (int num : numbers) {
			System.out.print(num + " ");
		}

		System.out.println();
		System.out.println("---------------------------------");

		int min = numbers[0];
		int max = numbers[0];
		int sum = 0;

		for (int num : numbers) {
			if (num < min) min = num;
			if (num > max) max = num;
			sum += num;
		}

		double average = (double) sum / numbers.length;

		System.out.println("There are " + numbers.length + " number of elements.");
		System.out.println("The maximum of " + numbers.length + " random numbers is: " + max);
		System.out.println("The minimum of " + numbers.length + " random numbers is: " + min);
		System.out.println("The average of " + numbers.length + " random numbers is: " + average);
		
	}

}

