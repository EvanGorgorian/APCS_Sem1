/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Wizard[] wizards = new Wizard[100];
		Warrior[] warriors = new Warrior[100];

		for(int i = 0; i < 100; i++) {
			wizards[i] = new Wizard("Wizard" + (i+1));
			warriors[i] = new Warrior("Warrior" + (i+1));
		}

		int warriorIndex = 0;
		int wizardIndex = 0;

		while(warriorIndex < warriors.length && wizardIndex < wizards.length) {
			Warrior currentWarrior = warriors[warriorIndex];
			Wizard currentWizard = wizards[wizardIndex];

			currentWizard.attack(currentWarrior);
			if(currentWarrior.isDead()) {
				System.out.println(currentWarrior.getName() + " has fallen!");
				warriorIndex++;
				continue;
			}

			currentWarrior.attack(currentWizard);
			if(currentWizard.isDead()) {
				System.out.println(currentWizard.getName() + " has fallen!");
				wizardIndex++;
				continue;
			}
		}

		if(warriorIndex == warriors.length) {
			System.out.println("\nWizards win! Wizards remaining: " + (wizards.length - wizardIndex));
		} else {
			System.out.println("\nWarriors win! Warriors remaining: " + (warriors.length - warriorIndex));
		}
	}
}
