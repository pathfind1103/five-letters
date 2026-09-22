package academy.fiveletters.mandatory.mr1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.GameSession;
import academy.fiveletters.GameSessionFactory;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: одинаковый seed обязан давать одинаковое загаданное слово. */
@DisplayName("MR1. Воспроизводимость по seed")
class SeedTest {
    private static final List<String> DICTIONARY = List.of("арбуз", "берег", "вишня", "город", "доска");

    @Test
    @DisplayName("Одинаковый seed даёт одинаковое загаданное слово")
    void sameSeedProducesSameAnswer() {
        GameSessionFactory factory = new GameSessionFactory();

        GameSession game1 = factory.startGame(DICTIONARY, 6, 30);
        GameSession game2 = factory.startGame(DICTIONARY, 6, 30);

        assertEquals(game1.getAnswer(), game2.getAnswer());
    }

    @Test
    @DisplayName("Разные seed'ы дают разные слова хотя бы иногда")
    void differentSeedsProduceDifferentAnswers() {
        GameSessionFactory factory = new GameSessionFactory();
        Set<String> answers = new HashSet<>();

        for (int i = 0; i < 50; i++) {
            GameSession game = factory.startGame(DICTIONARY, 6, i);
            answers.add(game.getAnswer());
        }

        assertTrue(answers.size() > 1, "Different seeds always produced the same answer");
    }
}
