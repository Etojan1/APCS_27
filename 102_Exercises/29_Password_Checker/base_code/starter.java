import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];	


        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		String[] stuff = {"!", "@", "#", "$", "%", "^", "&", "*"};
        int strength1 = 0;
        int strength2 = 0;
        int strength3 = 0;

          for (String a : passwords) {
    boolean longEnough = a.length() >= 8;
    boolean hasSymbol = false;

    for (String symbol : stuff) {
        if (a.contains(symbol)) {
            hasSymbol = true;
        }
    }
    if (longEnough) {
        strength1++;
    }
    if (hasSymbol) {
        strength2++;
    }
    if (longEnough && hasSymbol) {
        strength3++;
    }
}
 System.out.println("Strength 1: " + strength1);
 System.out.println("Strength 2: " + strength2);
 System.out.println("Strength 3: " + strength3);
}
}

          
