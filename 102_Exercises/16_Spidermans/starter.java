/*
	Author: 
	Date: 
	Collaborator(s):
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {

		Spiderman spidey1 = new Spiderman("Tobey Maguire", 48, "Green Goblin");
		Spiderman spidey2 = new Spiderman("Andrew Garfield", 40, "Electro");
		Spiderman spidey3 = new Spiderman("Tom Holland", 27, "The Vulture");
		Spiderman spidey4 = new Spiderman(); 

		System.out.println(spidey1.getActor() + " (Age: " + spidey1.getAge() + ") fights " + spidey1.getVillain());
		System.out.println(spidey2.getActor() + " (Age: " + spidey2.getAge() + ") fights " + spidey2.getVillain());
		System.out.println(spidey3.getActor() + " (Age: " + spidey3.getAge() + ") fights " + spidey3.getVillain());
		System.out.println(spidey4.getActor() + " (Age: " + spidey4.getAge() + ") fights " + spidey4.getVillain());

		System.out.println();
		spidey1.fight();
		spidey2.fight();
		spidey3.fight();

		System.out.println();
		spidey1.printArt();
	}
}
