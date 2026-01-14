/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
    System.out.println("Enter 2 numbers to create a range for your random number");
    System.out.print("Please enter an integer ");
    Scanner sc = new Scanner(System.in);
    int small = sc.nextInt();
    System.out.print("Please enter another integer (bigger than first integer)");
    int big = sc.nextInt();
    
    System.out.println("Your range is between " + small + " to " + big);
    System.out.println("Here are 5 numbers generated in that range.");
    System.out.print((int)(Math.random()*(big-small) + small) + ", ");
    System.out.print((int)(Math.random()*(big-small) + small) + ", ");
    System.out.print((int)(Math.random()*(big-small) + small) + ", ");
    System.out.print((int)(Math.random()*(big-small) + small) + ", ");
    System.out.print((int)(Math.random()*(big-small) + small));
    
	}
}
