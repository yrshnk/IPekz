package game;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Logger {

    private BufferedWriter writer;

    public Logger(String fileName) {
        try {
            writer = new BufferedWriter(new FileWriter(fileName, true));
        } catch (IOException e) {
            System.out.println("Ошибка открытия файла логов.");
        }
    }

    public void logAttempt(int attemptNumber, int value) {
        try {
            writer.write("Попытка " + attemptNumber + ": " + value);
            writer.newLine();
            writer.flush();
        } catch (IOException e) {
            System.out.println("Ошибка записи попытки в файл.");
        }
    }

    public void logResult(int attempts) {
        try {
            writer.write("Угадано за " + attempts + " попыток");
            writer.newLine();
            writer.flush();
        } catch (IOException e) {
            System.out.println("Ошибка записи результата.");
        }
    }

    public void close() {
        try {
            if (writer != null) {
                writer.close();
            }
        } catch (IOException e) {
            System.out.println("Ошибка закрытия файла.");
        }
    }
}
