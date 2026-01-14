/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	int num = 100;
	int bet = 0;
	int ran = 0;
	int ram = 0;
	int rad = 0;
	String pork = "pork";
	System.out.println("Slot Machine Rules:");
	System.out.println("1. Each player starts with $100.");
	System.out.println("2. Input a wager less than your total amount of money.");
	System.out.println("3. The slot machine will roll 3 numbers from 1 to 10.");
	System.out.println("	a. If two numbers match, you double your money.");
	System.out.println("	b. If three numbers match, you triple your money.");
	System.out.println("	c. If none match, you lose your money.");
	System.out.println();
while(num > 0){
System.out.println("Would you like to gamble your life away in utter despair? (Yes/yes/Y/y) : ");
pork = sc.nextLine();
if(pork.equalsIgnoreCase("N")){
break;
}
else if (!(pork.equalsIgnoreCase("y") )&& !(pork.equalsIgnoreCase("n"))){
System.out.println("Put it in correctly.");
pork = sc.nextLine();
if(pork.equalsIgnoreCase("N")){
break;}
else if (!(pork.equalsIgnoreCase("y") )&& !(pork.equalsIgnoreCase("n"))){
break;
}
}
System.out.println("What is your wager");
bet = sc.nextInt();
if(num < bet){
System.out.println("You dont got that much man. Please enter a new gamble");	
bet = sc.nextInt();
if(num < bet){
break;
}
}
System.out.println("Great lets Gamble!");
ran = (int)(Math.random()*10);
ram = (int)(Math.random()*10);
rad = (int)(Math.random()*10);
System.out.println("Your rolls are...");
System.out.println("(" + ran +" " + ram +" " + rad +")");
if(ran == ram || ram == rad && !(ran == ram && ram == rad)){
System.out.println("Your money has been doubled!");	
num = bet*2 + num;
}
else if (ran == ram && ram == rad){
System.out.println("Your money has been tripled!!!");
num = bet*3 + num;
}
else{
System.out.println("You lose...");
num = num - bet;
}
System.out.println("You have $" + num);
}
if(num < 0){
System.out.println("You have run out of money!");
}
else{
System.out.println("You still have $" + num + ". goodbye.");	
}
}
}
