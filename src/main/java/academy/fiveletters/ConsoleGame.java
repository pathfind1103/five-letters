package academy.fiveletters;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;

public class ConsoleGame {
    private static final int FEW_ATTEMPTS_UPPER_BOUND = 4;
    private final Supplier<GameSession> sessionSupplier;

    public ConsoleGame(Supplier<GameSession> sessionSupplier) {
        this.sessionSupplier = sessionSupplier;
    }

    public void run() throws IOException {
        try (var reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            while (true) {
                printMenu();
                String input = reader.readLine();

                if (input == null) {
                    return;
                }

                switch (input) {
                    case "1" -> {
                        GameSession gameSession = sessionSupplier.get();
                        playGame(gameSession, reader);
                    }

                    case "2" -> {
                        return;
                    }

                    default -> System.out.println("Неизвестный пункт меню");
                }
            }
        }
    }

    private void printMenu() {
        System.out.println("Меню:");
        System.out.println("1 - Новая игра");
        System.out.println("2 - Выход");
    }

    private void playGame(GameSession session, BufferedReader reader) throws IOException {
        while (session.getStatus() == Status.IN_PROGRESS) {
            System.out.println("Введите слово:");
            String input = reader.readLine();

            if (input == null) {
                return;
            }

            try {
                GuessResult result = session.applyGuess(input);
                printGuessResult(result);

                if (session.getStatus() == Status.IN_PROGRESS) {
                    System.out.println("Осталось попыток: " + session.getRemainingAttempts());
                }

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        if (session.getStatus() == Status.LOSE) {
            System.out.println("Неудача. Загаданное слово: " + session.getAnswer());
        } else {
            int attempts = session.getAttemptsUsed();

            System.out.println("Победа! Слово угадано за " + attempts + " " + attemptWordForm(attempts));
        }

        System.out.println();
    }

    private void printGuessResult(GuessResult result) {
        StringBuilder sb = new StringBuilder();

        for (LetterStatus status : result.letterStatuses()) {
            sb.append(status.getSymbol());
        }

        sb.append(" ").append(result.guess());
        System.out.println(sb);
    }

    private String attemptWordForm(int attempts) {
        if (attempts == 1) {
            return "попытку";
        }
        if (attempts <= FEW_ATTEMPTS_UPPER_BOUND) {
            return "попытки";
        }
        return "попыток";
    }
}
