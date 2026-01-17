package game;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean playAgain = true;

        while (playAgain) {
            Game game = new Game();
            game.play(scanner);

            System.out.print("Начат ь новую игру? (y/n): ");
            String answer = scanner.next();

            playAgain = answer.equalsIgnoreCase("y");
            System.out.println();
        }

        scanner.close();
        System.out.println("Игра завершена.");
    }
}
