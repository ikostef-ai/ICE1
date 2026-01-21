/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package card;



/**
 * This class models a magic hand of 7 cards with random Card Objects
 * and then asks the user to pick a card and searches the array of cards
 * for the match to the user's card. To be used as starting code in ICE 1
 * @author ikostef
 * @modifier Stefan Ikonomovski
 * @studentNumber 991523660
 * @date 2026-01-21
 */

import java.util.Scanner;

public class CardTrick {
    
    public static void main(String[] args)
    {
        
        
        Card[] magicHand = new Card[7];
        
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        
        for (int i=0; i<magicHand.length; i++)
        {
            Card c = new Card();
            //c.setValue(insert call to random number generator here)
            //c.setSuit(Card.SUITS[insert call to random number between 0-3 here])
            int value = (int) (Math.random() * 13) + 1;
            int suitIndex = (int) (Math.random() * suits.length);
            
            c.setValue(value);
            c.setSuit(suits[suitIndex]);
            
            magicHand[i]=c;
            
        }

        Card luckyCard = new Card();
        luckyCard.setValue(7);
        luckyCard.setSuit("Clubs");
        
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("Pick a card value (1-13): ");
        int userValue = input.nextInt();
        input.nextLine();
        
        System.out.println("Pick a suit (0-3 where 0=Hearts, 1=Diamonds, 2=Clubs, 3=Spades): ");
        String userSuit = input.nextLine();
        
        boolean found = false;
        
        for (int i = 0; i < magicHand.length; i++) {
           Card c = magicHand[i];
           if (c.getValue() == userValue && c.getSuit().equalsIgnoreCase(userSuit)) {
                found = true;
                break;
           }
        }
        
        if (found) {
           System.out.println("Your card is in the magic hand! You win");
        } else {
           System.out.println("Sorry, your card is NOT in the magic hand.");
        }
        
        
        
        
        
        
        
        
        
        //insert code to ask the user for Card value and suit, create their card
        // and search magicHand here
        //Then report the result here
        // add one luckcard hard code 2,clubs
    }
    
}
