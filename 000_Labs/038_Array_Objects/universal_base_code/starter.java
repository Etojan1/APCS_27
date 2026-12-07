/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
	 Warrior[] warriors = new Warrior[100];
        Wizard[] wizards = new Wizard[100];
        for (int i = 0; i < 100; i++) {
            warriors[i] = new Warrior();
            wizards[i] = new Wizard();
        }
        int warriorNum = 0;
        int wizardNum = 0;
        while (warriorNum < 100 && wizardNum < 100) {
            wizards[wizardNum].attack(warriors[warriorNum]);

            if (warriors[warriorNum].isDead()) {
                warriorNum++;
            }
            else {
             warriors[warriorNum].attack(wizards[wizardNum]);

             if (wizards[wizardNum].isDead()) {
                wizardNum++;
                }
            }
        }
        if (warriorNum == 100) {
            System.out.println("The Wizards won!");
            System.out.println("Wizards left: " + (100 - wizardNum));
            System.out.println("Warriors left: 0");
        }
        else {
            System.out.println("The Warriors won!");
            System.out.println("Warriors left: " + (100 - warriorNum));
            System.out.println("Wizards left: 0");
        }
    }
}
	