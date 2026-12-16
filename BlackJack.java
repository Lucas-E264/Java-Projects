import java.util.Random;
import java.util.Scanner;

public class BlackJack {
    public static int total = 0;
    public static boolean gameEnd = true;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to BlackJack!");
        System.out.println("Let's start the game!");
        initialHand();
        while(gameEnd) {
        System.out.println("Your total is: " + total);
        System.out.println("Would you like to hit or stand? (h/s)");
        String choice = scanner.nextLine();
        if (choice.equals("h")) {
            drawCard();
        }
        else if (choice.equals("s")) {
            System.out.println("You chose to stand.");
            gameEnd = false;
        }
        else {
            System.out.println("Invalid choice. Please enter 'hit' or 'stand'.");
        }
        System.out.println("Your total is: " + total);
        if(total > 21) {
            System.out.println("You busted!");
            gameEnd = false;
        }
        else if(total == 21) {
            System.out.println("You have Blackjack!");
            gameEnd = false;
        }
    }
    System.out.println("Thanks for playing!");
    }
    public static void initialHand() {
        
        Random rand = new Random();

        int card = rand.nextInt(13) + 1;

        System.out.println("You drew two cards!");

        for(int i = 0; i < 2; i++) {
            if (card == 1) {
                System.out.println("Ace");
            }
            else if (card == 11) {
                System.out.println("Jack");
            }
            else if (card == 12) {
                System.out.println("Queen");
            }
            else if (card == 13) {
                System.out.println("King");
            }
            else {
                System.out.println(card);
            }
            card = rand.nextInt(13) + 1;
            total += card;
        }
    }
    public static void drawCard() {
        Random rand = new Random();
        int card = rand.nextInt(13) + 1;

        if (card == 1) {
            System.out.println("Ace");
        }
        else if (card == 11) {
            System.out.println("Jack");
        }
        else if (card == 12) {
            System.out.println("Queen");
        }
        else if (card == 13) {
            System.out.println("King");
        }
        else {
            System.out.println(card);
        }
        total += card;
    }
}