/*
 *  Author:  
 *  Date:  
 */

import java.util.Scanner;

class starter {
    public static boolean checkPrime(int num) {
        int i = 2;
        if (num < 2) {
            return false;
        }
        while (i < num) {
            if (num % i == 0) {
                return false; 
            }
            i++;
        }
        return true;
    }
    
    public static void printPrimes(int max) {
        int i = 2;
        System.out.println("Prime numbers under " + max + ":");
        while (i < max) {
            if (checkPrime(i)) {
                System.out.print(i + " ");
            }
            i++;
        }
        System.out.println(); 
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        printPrimes(num);

        sc.close();
    }
}
