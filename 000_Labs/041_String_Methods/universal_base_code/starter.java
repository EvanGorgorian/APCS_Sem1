/*
 *  Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        BaseClass test = new BaseClass();

        System.out.print("Enter full name with space in between: ");
        String fullName = sc.nextLine();
        String lastName = test.getLastName(fullName);

        System.out.println("the last name is " + lastName);

    }
}
