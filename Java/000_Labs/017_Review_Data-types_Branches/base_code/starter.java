/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.println("What is your name browski?");
	String name = sc.nextLine();
	System.out.println("What is your title? Ex: Dragon $layer");
	String title = sc.nextLine();
	System.out.println("What army do you want to join? There are Zorgs, Green Berrets, and Marinars.");
	String army = sc.nextLine();
	
	String chicken = "unknown";
	if(army.equalsIgnoreCase("Zorgs")){ 
	System.out.println("You have picked the Zorgs!");
	chicken = "Zorgs";	
	}
	else if(army.equalsIgnoreCase("Green Berrets")){
	System.out.println("You have picked the Green Berrets!");
	chicken = "Green Berrets";
	}
	else if(army.equalsIgnoreCase("Marinars")){
	System.out.println("You have picked the Marinars!");
	chicken = "Marinars";
	}
	else{
	System.out.println("You have decided to not choose something booger. Rerun program.");
	}
	System.out.println("You have 20 big bucks to spend on upgrades, such as Strength, Dexterity, Intelligence, and Aura. Spend them freely!");
	System.out.print("Strength 1-10: ");
	int Strength = sc.nextInt();
	int point = 20;
	if(!(Strength <= 10 && Strength <= point)){
	System.out.println("You did it inccorectly, retry");	
    Strength = sc.nextInt();
	}
    point = point - Strength;
	System.out.println("You have " + point + " points left!");
	
	System.out.print("Dexterity 1-10: ");
	int Dexterity = sc.nextInt();
	if(!(Dexterity <= 10 && Dexterity <= point)){
	System.out.println("You did it inccorectly, retry");	
    Dexterity = sc.nextInt();
	}
    point = point - Dexterity;
	System.out.println("You have " + point + " points left!");
	
	System.out.print("Intelligence 1-10: ");
	int Intelligence = sc.nextInt();
	if(!(Intelligence <= 10 && Intelligence <= point)){
	System.out.println("You did it inccorectly, retry");	
    Intelligence = sc.nextInt();
	}
    point = point - Intelligence;
	System.out.println("You have " + point + " points left!");
	
	System.out.print("Aura 1-10: ");
	int Aura = sc.nextInt();
	if(!(Aura <= 10 && Aura <= point)){
	System.out.println("You did it inccorectly, retry");	
    Aura = sc.nextInt();
	}
    point = point - Aura;
	System.out.println("You have " + point + " points left!");
	
	System.out.println("------------------------------------------");
	System.out.println("You are " + name + ", the " + title + " of CVHS.");
	System.out.println("You're a " + chicken + " with the following stats.");
	System.out.println("Strength - " + Strength);
	System.out.println("Dexterity - " + Dexterity);
	System.out.println("Intelligence - " + Intelligence);
	System.out.println("Aura - " + Aura);
	System.out.println(" ");
	System.out.println("Good luck on your quest" + name + "!");
	
	}
	
	
	
	
	
	
	
	
	
	}
