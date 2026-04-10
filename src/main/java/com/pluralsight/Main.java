package com.pluralsight;
import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("What size do you want your sandwich to be (1/2): ");
        int size = Integer.parseInt(myScanner.nextLine());

        double basePrice = 0;
        if (size == 1)
        {
            basePrice = 5.45;
        }
        else
        {
            basePrice = 8.95;
        }

        System.out.println("Would you like the sandwich loaded (yes/no): ");
        String loaded = myScanner.nextLine();

        if(loaded.equals("yes"))
        {
            if(size == 1) basePrice += 1;
            else basePrice += 1.75;
        }

        System.out.print("What is your age: ");
        int userAge = Integer.parseInt(myScanner.nextLine());
        double discount = 0;
        if (userAge <= 17)
        {
            discount = 0.1;
        } else if (userAge >= 65)
        {
            discount = 0.2;
        }

        double finalCost = basePrice * (1 - discount);
        System.out.printf("The cost of the sandwich is %.2f", finalCost);

    }
}
