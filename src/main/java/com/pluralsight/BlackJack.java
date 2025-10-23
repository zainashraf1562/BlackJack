package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;

public class BlackJack {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Player1 name: ");
        String player1 = scanner.nextLine();

        System.out.print("Enter Player2 name: ");
        String player2 = scanner.nextLine();

        Deck newDeck = new Deck();
        newDeck.shuffle();

        Hand player1Hand = new Hand();
        Hand player2Hand = new Hand();

        for (int i = 0; i < 2; i++) {
            player1Hand.deal(newDeck.deal());
            player2Hand.deal(newDeck.deal());
        }

        int player1val = player1Hand.getValue();
        int player2val = player2Hand.getValue();

        System.out.print(player1 + " ");
        player1Hand.print();
        System.out.print(player2 + " ");
        player2Hand.print();

        System.out.println("----------------------------");

        if (player1val > 21 && player2val > 21){
            System.out.println("NO WINNER");
            return;
        } else if (player2val > 21) {
            System.out.println(player1 + "Winner");
            return;
        } else if (player1val > 21) {
            System.out.println(player2 + "Winner");
            return;
        }else if(player1val == player2val){
            System.out.println("DRAW!");
            return;
        }

        if (player1val > player2val){
            System.out.println(player1 + " is Winner!");
        }else {
            System.out.println(player2 + " is Winner!");
        }


    }
}
