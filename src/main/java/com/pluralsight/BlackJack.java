package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;

public class BlackJack {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Player1 name: ");
        String playerOne = scanner.nextLine();

        System.out.println("Enter Player2 name: ");
        String playerTwo = scanner.nextLine();

        Deck newDeck = new Deck();
        newDeck.shuffle();

        Hand playerOneHand = new Hand();

        Hand playerTwoHand = new Hand();

        for (int i = 0; i < 2; i++) {
            playerOneHand.deal(newDeck.deal());
            playerTwoHand.deal(newDeck.deal());
        }

        System.out.println(playerOne + " : " + playerOneHand.getValue());
        System.out.println(playerTwo + " : " + playerTwoHand.getValue());

        if (playerOneHand.getValue() > 21 && playerTwoHand.getValue() > 21){
            System.out.println("NO WINNER");
            return;
        } else if (playerTwoHand.getValue() > 21) {
            System.out.println(playerOne + "winner");
            return;
        } else if (playerOneHand.getValue() > 21) {
            System.out.println(playerTwo + "winner");
            return;
        }else if(playerOneHand.getValue() == playerTwoHand.getValue()){
            System.out.println("DRAW!");
            return;
        }

        if (playerOneHand.getValue() > playerTwoHand.getValue()){
            System.out.println(playerOne + " is Winner!");
        }else {
            System.out.println(playerTwo + " is Winner!");
        }


    }
}
