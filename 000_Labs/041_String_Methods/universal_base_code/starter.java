/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a first name and last name with a space in the middle.");
		String name = sc.nextLine();
        int num = name.indexOf(" ");
		System.out.println(name.substring(num + 1));


		
	}
}
