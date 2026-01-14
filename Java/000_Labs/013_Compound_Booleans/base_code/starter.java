/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
Scanner sc = new Scanner(System.in);
System.out.println("Please input your first number");
int num1 = sc.nextInt();
System.out.println("Please input your second number");
int num2 = sc.nextInt();
System.out.println("Please input your third number");
int num3 = sc.nextInt();
if((num1>num2) && (num1>num3)){
	System.out.println("The greatest number is " + num1);
}
if((num2>num1) && (num2>num3)){
	System.out.println("The greatest number is " + num2);
}
if((num3>num2) && (num3>num1)){
	System.out.println("The greatest number is " + num3);
}	
if((num1<num2) && (num1<num3)){
	System.out.println("The smallest number is " + num1);
}
if((num2<num3) && (num2<num1)){
	System.out.println("The smallest number is " + num2);
}
if((num3<num2) && (num3<num1)){
	System.out.println("The smallest number is " + num3);
}



}
}

