/*
 * Author:
 * Date:
 */

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {

    public static String randName() {
        int rand = (int)(Math.random() * 7);
        switch(rand) {
            case 0: return "Dopey";
            case 1: return "Bashful";
            case 2: return "Grumpy";
            case 3: return "Sleepy";
            case 4: return "Sneezy";
            case 5: return "Happy";
            case 6: return "Doc";
            default: return "Happy";
        }
    }

    public static void main(String args[]) {
        PooleDwarf[] dwarves = new PooleDwarf[20];

        for(int i = 0; i < dwarves.length; i++) {
            String name = randName();
            int age = (int)(Math.random() * 100) + 50;
            dwarves[i] = new PooleDwarf(name, age);
        }

        String checkName = dwarves[0].getName();
        int matches = 0;

        for(int i = 0; i < dwarves.length; i++) {
            if(dwarves[i].isSameName(checkName)) {
                matches++;
            }
        }

        System.out.println(checkName + " was the name with " + matches + " matches!");
    }
}