/*
    Lecture note example - Input!!
*/
import java.util.Scanner;
class LectureInput{
    public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
  System.out.println("🍕Welcome To Linguini's Pizzeria and More!");
  System.out.println("Here's our menu");
  System.out.println("1. 🍕Linguini's Handmade Pizza- $20.99");
  System.out.println("2. 🍕Create your own pizza- $14.25");
  System.out.println("3. 🍕🍕🍕Bacon Brolied Extra Large Big Boy Pizza (serves 3)-$39.99"); 
  System.out.println("🥖Bread Sticks with Marinara sauce-$8.99");
  System.out.println("🥫More marinara sauce-$1.99");
  System.out.println("🥗Make your own salad-$12.99");  
  
  System.out.println("Who's order is this?");
  String name = sc.nextLine();
  System.out.println("How many Linguini's Handmade Piza would you like?");
  int item1 = sc.nextInt();
  System.out.println("How many Create your own pizzas would you like?");
  int item2 = sc.nextInt();
  System.out.println("Bacon Brolied Extra Large Big Boy Pizzas would you like");
  int item3 = sc.nextInt();
  System.out.println("Bread Sticks with Marinara sauce");
  int item4 = sc.nextInt();
  System.out.println("More marinara sauce");
  int item5 = sc.nextInt();
  System.out.println("Make your own salad");
  int item6 = sc.nextInt();
  
  double price1 = item1 * 20.99;
  double price2 = item2 * 14.25;
  double price3 = item3 * 39.99;
  double price4 = item4 * 8.99;
  double price5 = item5 * 1.99;
  double price6 = item6 * 12.99;
  System.out.println("How much do you want to tip?");
  double tip = sc.nextDouble();
  
  double total = price1 + price2 + price3 + price4 + price5 + price6 + tip;
  
  System.out.println(name + "s Recepit");
  System.out.println(item1+ " x Linguini's Handmade Pizza = $" + price1);
  System.out.println(item2+ " x Create your own Pizzas = $" + price2);
  System.out.println(item3+ " x Bacon Brolied Extra Large Big Boy Pizzas = $" + price3);
  System.out.println(item4+ " x Bread Sticks with Marinara sauce = $" + price4);
  System.out.println(item5+ " x More marinara sauce = $" + price5);
  System.out.println(item6+ " x Make your own salad = $" + price6);
  System.out.println("Order total = " + total );
	}
}


