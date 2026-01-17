package game;

import java.util.Random;
import java.util.Scanner;

public class Game {

    private final int secretNumber;
    private int attempts;
    private final Logger logger;

    public Game() {
        secretNumber = new Random().nextInt(100) + 1;
        attempts = 0;
        logger = new Logger("log.txt");
    }

    public void play(Scanner scanner) {
        System.out.println("Компьютер загадал число от 1 до 100.");

        while (true) {
            System.out.print("Введите число: ");

            try {
                int guess = scanner.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Ошибка: число должно быть от 1 до 100.");
                    continue;
                }

                attempts++;
                logger.logAttempt(attempts, guess);

                if (guess < secretNumber) {
                    System.out.println("Загаданное число больше.");
                } else if (guess > secretNumber) {
                    System.out.println("Загаданное число меньше.");
                } else {
                    System.out.println("Поздравляем! Вы угадали число.");
                    System.out.println("Количество попыток: " + attempts);

                    logger.logResult(attempts);
                    break;
                }

            } catch (Exception e) {
                System.out.println("Ошибка: введите целое число.");
                scanner.nextLine();
            }
        }

        logger.close();
    }
}
