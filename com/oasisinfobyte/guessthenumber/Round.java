package com.oasisinfobyte.guessthenumber;

import java.util.Random;
import java.util.Scanner;

public class Round {
    private static final int MAX_ATTEMPTS = 7;
    private static final int MIN = 1;
    private static final int MAX = 100;
    private final int secretNumber;

    public Round() {
        this.secretNumber = new Random().nextInt(MAX - MIN + 1) + MIN;
    }

    public int play(Scanner scanner) {
        System.out.println("\n Guess the number between " + MIN + " and " + MAX);
        int attempts = 0;

        while (attempts < MAX_ATTEMPTS) {
            System.out.print("Enter your guess (" + (MAX_ATTEMPTS - attempts) + " attempts left): ");
            int guess;

            try {
                guess = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input! Please enter a number.");
                continue;
            }

            attempts++;

            if (guess == secretNumber) {
                System.out.println(" Congratulations! You guessed it right.");
                return calculateScore(attempts);
            } else if (guess < secretNumber) {
                System.out.println(" Too low!");
            } else {
                System.out.println(" Too high!");
            }
        }

        System.out.println(" You've used all attempts! The correct number was: " + secretNumber);
        return 0;
    }

    private int calculateScore(int attempts) {
        return Math.max(100 - (attempts - 1) * 10, 30);
    }
}
