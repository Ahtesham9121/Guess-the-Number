package com.oasisinfobyte.guessthenumber;
import java.util.Scanner;

public class Game {
    private final Scanner scanner = new Scanner(System.in);
    private final Player player;

    public Game() {
        System.out.println(" Welcome to 'Guess the Number' : ");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        this.player = new Player(name);
    }

    public void start() {
        boolean playAgain;
        do {
            Round round = new Round();
            int roundScore = round.play(scanner);
            player.addScore(roundScore);
            System.out.println(" Round ended. You scored: " + roundScore);
            System.out.println(" Total score: " + player.getTotalScore());

            System.out.print("\nDo you want to play another round? (yes/no): ");
            playAgain = scanner.nextLine().trim().equalsIgnoreCase("yes");
        } while (playAgain);

        System.out.println("\n Thanks for playing, " + player.getName() + "!");
        System.out.println(" Final Score: " + player.getTotalScore());
    }
}

