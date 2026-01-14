/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Please enter a number");
	int chicken = sc.nextInt();
	int chicken1 = chicken + 1;
	int chicken2 = chicken + 2;
	int chicken3 = chicken + 3;
	int chicken4 = chicken + 4;
	int chicken5 = chicken + 5;
	System.out.println("Here are the next 5 numbers");
	System.out.println(chicken1 + "," + chicken2 + "," + chicken3 + "," + chicken4 + "," + chicken5);
    int chicken6 = chicken*1;
	int chicken7 = chicken*2;
	int chicken8 = chicken*3;
	int chicken9 = chicken*4;
	int chicken10 = chicken*5;
	System.out.println("Here are the next 5 multiples");
	System.out.println(chicken6 + "," + chicken7 + "," + chicken8 + "," + chicken9 + "," + chicken10);
    System.out.println("Here is " + chicken + "divided by 100!");
    double chicken11 = chicken/100.0;
    System.out.println(chicken11);
    System.out.println("Here is " + chicken + "divided by 10!");
    double chicken12 = chicken/10;
    System.out.println(chicken12);
	}
}
