package academy.fiveletters;

import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Точка входа в игру «5 букв». */
public final class Main {

    private static final Logger LOG = LoggerFactory.getLogger(Main.class);
    private static final int MAX_ATTEMPTS = 6;

    private Main() {}

    public static void main(String[] args) throws IOException {
        LOG.debug("Аргументы запуска: {}", String.join(" ", args));

        List<String> dictionary = new DictionaryLoader().readDictionary();
        GameSessionFactory factory = new GameSessionFactory();
        Random random = new Random();

        Supplier<GameSession> sessionSupplier;

        if (args.length == 0) {
            sessionSupplier = () -> {
                long seed = random.nextLong();
                return factory.startGame(dictionary, MAX_ATTEMPTS, seed);
            };
        } else if (args.length == 2) {
            if (!"--seed".equals(args[0])) {
                throw new IllegalArgumentException(
                        "Unknown option: " + args[0] + ". Usage: five-letters [--seed <long>]");
            }

            long fixedSeed;
            try {
                fixedSeed = Long.parseLong(args[1]);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Seed must be a valid long integer: " + args[1], e);
            }

            sessionSupplier = () -> {
                return factory.startGame(dictionary, MAX_ATTEMPTS, fixedSeed);
            };
        } else {
            throw new IllegalArgumentException("Usage: five-letters [--seed <long>]");
        }

        ConsoleGame consoleGame = new ConsoleGame(sessionSupplier);
        consoleGame.run();
    }
}
