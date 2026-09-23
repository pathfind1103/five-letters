package academy.fiveletters;

import java.util.List;
import java.util.Random;
import java.util.Set;

public class GameSessionFactory {
    public GameSession startGame(List<String> dictionary, int maxAttempts, long seed) {
        if (dictionary == null || dictionary.isEmpty()) {
            throw new IllegalArgumentException("Dictionary must not be null or empty");
        }

        Random random = new Random(seed);
        int index = random.nextInt(dictionary.size());

        return new GameSession(dictionary.get(index), maxAttempts, Set.copyOf(dictionary));
    }
}
