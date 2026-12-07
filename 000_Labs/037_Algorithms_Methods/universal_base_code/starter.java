/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		BaseClass test = new BaseClass();
        Random rand = new Random();
        int[] numbers = new int[100];
        for (int i = 0; i < numbers.length; i++) {
         numbers[i] = rand.nextInt(100) + 1;
        }
        System.out.print(test.toStringArray(numbers));
        System.out.println("The maximum of 100 random numbers is: " + test.getArrayMax(numbers));
        System.out.println("The minimum of 100 random numbers is: " + test.getArrayMin(numbers));
        System.out.println("The average of 100 random numbers is: " + (int)test.getArrayAverage(numbers));
    }
}