package com.pluralsight;

import java.util.Random;
import java.util.Scanner;

public class FamousQuotesApp {
    private static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {

        String[] quotes = {
                "The secret of getting ahead is getting started.",
                "You can’t use up creativity. The more you use, the more you have.",
                "Courage is grace under pressure.",
                "I declare after all there is no enjoyment like reading!",
                "In a time of deceit telling the truth is a revolutionary act.",
                "It is our choices that show what we truly are, far more than our abilities.",
                "Everyone thinks of changing the world, but no one thinks of changing himself.",
                "Do not go where the path may lead, go instead where there is no path and leave a trail.",
                "You cannot find peace by avoiding life.",
                "When you want something, all the universe conspires in helping you to achieve it."
        };
        boolean answer = true;
        while (answer) {
            System.out.print("""
                    1. Please choose from 1 to 10 or random
                    2. Get a random quote
                    Please enter your choice: """);
            int choice = input.nextInt();
            input.nextLine();
            try {
                if (choice == 1) {
                    getChoice1To10(quotes);
                } else if (choice == 2) {
                    getRandomQuote(quotes);
                }else {
                    System.out.println("Please only enter 1 or 2");
                }
            } catch (Exception e) {
                System.out.println("Error.");
            }
            System.out.print("\nWould you like to try again? ");
            String anotherQuote = input.nextLine();
            answer = anotherQuote.equalsIgnoreCase("yes");
        }
    }

    private static void getRandomQuote(String[] quotes) {
        Random random = new Random();
        int num = random.nextInt(quotes.length); // 0 to 9
        System.out.println(quotes[num]);
    }

    private static void getChoice1To10( String[] quotes) {
        System.out.print("\nPlease enter you choice from 1 to 10: ");
        int choice = input.nextInt();
        input.nextLine();
        try {
            if (choice >= 1 && choice <= 10) {
                System.out.println(quotes[choice - 1]);
            }
        } catch (Exception e) {
            System.out.print("Please enter 1 to 10 only.");
        }
    }
}
