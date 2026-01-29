/*
 * Author:
 * Date:
 */

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		Random rand = new Random();

		System.out.println("How many rows?");
		int rows = sc.nextInt();

		System.out.println("How many columns?");
		int cols = sc.nextInt();

		int[][] nums = new int[rows][cols];

		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				nums[i][j] = rand.nextInt(10) + 1;
			}
		}
		printArray(nums);

		System.out.println("What row would you like to get the average of?");
		int rowChoice = sc.nextInt();

		double rowAvg = getRowAverage(nums, rowChoice);
		System.out.println("The row average is " + rowAvg);

		double overallAvg = getOverallAverage(nums);
		System.out.println("The average of the array is " + overallAvg);
	}
	public static void printArray(int[][] arr) {
		System.out.println("---------------------------------------");
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println("---------------------------------------");
	}

	public static double getRowAverage(int[][] arr, int row) {
		int sum = 0;
		for (int j = 0; j < arr[row].length; j++) {
			sum += arr[row][j];
		}
		return (double) sum / arr[row].length;
	}

	public static double getOverallAverage(int[][] arr) {
		int sum = 0;
		int count = 0;

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				sum += arr[i][j];
				count++;
			}
		}
		return (double) sum / count;
	}

	
}
