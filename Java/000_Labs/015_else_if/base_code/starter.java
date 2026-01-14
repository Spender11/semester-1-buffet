/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.println("I am thinking of a  number between 1 and 1000. Guess your best guess!:)");
	int num2 = sc.nextInt();
	int num1 = 738;
	if(num1 == num2){
    System.out.println("That is correct!");
	}
    else if (num1 > num2){
    System.out.println("You guessed to Low!");
    }
    else if (num1 < num2){
    System.out.println("You guessed to High!");
    }
	System.out.println("The number was 738!");
	
	
	
	}
}
