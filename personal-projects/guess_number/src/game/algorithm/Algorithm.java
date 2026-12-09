package game.algorithm;

import game.input.Input;

import java.util.Random;

import static java.lang.IO.print;

public class Algorithm {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;

    private static final String GREETINGS = "Welcome to our game \"Guess the number from "+ MIN_NUMBER + " to "
            + MAX_NUMBER + "!\"";
    private static final String RULES = "\n So here are the rules: \n 1. I am thinking of some number from "+ MIN_NUMBER
            + ", and you need to guess it. \n 2. I am gonna tell you if it's more or less. \n 3. When I say \"Almost!\" " +
            "that means that my number is close up to 3 numbers. For example if you say 50 and my number is 51-53 " +
            "or 47-49, I'm gonna say \"Almost!\" \n\n ";

    public static void start() {
        print(GREETINGS);
        print(RULES);
        guess();
    }

    public static void guess() {
        Random random = new Random();
        do {
            int answer = random.nextInt(100) + 1;
            print("Okay, let's start! What's your first guess?\n");

            while (true) {
                int guess = Input.readInt();

                if (guess < 1 || guess > 100) {
                    print("Your guess is out of range! The number must be from 1 to 100\n");
                    continue;
                }

                if (guess == answer) {
                    print("Well done! You've guessed it! The answer is " + answer + "\n");
                    break;
                }

                if (Math.abs(guess - answer) <= 3) {
                    print("Almost!\n");
                    continue;
                }
                print(guess < answer ? "Too low, try again\n" : "Too high, try again\n");
            }
            print("Do you want to play again? (yes/no)\n");
        } while (Input.readYesNo());
    }

}

