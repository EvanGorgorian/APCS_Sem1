/*
    Lecture note example - Input!!
*/
import java.util.Scanner;
class LectureInput{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        double food = 140.0;
        double Ffood = 130.0;
        double Bfood = 180.0;
        
        System.out.println("Welcome to the CV cafe");
        System.out.println("This is our menu:");
        System.out.println("1. 🍖 Food $" + food);
        System.out.println("2. 🥩 Flavored Food $" + Ffood);
        System.out.println("3. 🍗 Bland Food $" + Bfood);
        
        System.out.println();
        System.out.println("What's the name for the order?");
        String name = sc.nextLine();
        
        System.out.println();
        System.out.println("How may food do you want?");
        int quant1 = sc.nextInt();
        
        System.out.println();
        System.out.println("How may flavored food do you want?");
        int quant2 = sc.nextInt();
        
        System.out.println();
        System.out.println("How may bland food do you want?");
        int quant3 = sc.nextInt();
        
        System.out.println();
        double total1 = food * quant1;
        double total2 = food * quant2;
        double total3 = food * quant3;
        double total = total1 + total2 + total3;
        System.out.println("Your total is $" + total);
        System.out.println("What percent would you like to tip?");
        double tipPercent = sc.nextDouble();
        
        double tip = total * (tipPercent/100);
        double grandTotal = tip + total;
        
        System.out.println();
        System.out.println("Your Receipt:");
        System.out.println(quant1 + " * Food = " + total1);
        System.out.println(quant2 + " * Flavored food = " + total2);
        System.out.println(quant3 + " * Bland food = " + total3);
        System.out.println("Tip (" + tipPercent + ") = $" + tip);
        System.out.println("------------------------");
        System.out.println("Grand Total = $" + grandTotal);
        System.out.println("------------------------");
        System.out.println("Thanks for coming");
        
	}
}
