/*
 *  Author: [Your Name]
 *  Date: [Today's Date]
 *  Collaborator(s): 
 */

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		
		// Create the first dog with a name, then set its age
		Dog dog1 = new Dog("Buddy");
		dog1.setAge(5);

		// Create the second dog with a name and a breed
		Dog dog2 = new Dog("Max", "German Shepherd");

		// Check if the first dog is sleeping
		boolean dog1Sleeping = dog1.isSleeping();

		if (dog1Sleeping) {
			System.out.println(dog1.getName() + " is asleep.");
		} else {
			dog1.bark();
		}

		// Check if the second dog is sleeping
		boolean dog2Sleeping = dog2.isSleeping();

		if (dog2Sleeping) {
			System.out.println(dog2.getName() + " is asleep.");
			// If the first dog barks (awake), the second dog barks too
			if (!dog1Sleeping) {
				dog2.bark();
			}
		} else {
			// If the second dog is awake and the first dog barks, it also barks
			if (!dog1Sleeping) {
				dog2.bark();
			}
		}
	}
}
