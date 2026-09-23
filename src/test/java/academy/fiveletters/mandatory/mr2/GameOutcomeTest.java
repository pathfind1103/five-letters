package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import academy.fiveletters.GameSession;
import academy.fiveletters.Status;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: завершение партии. */
@DisplayName("MR2. Победа и поражение")
class GameOutcomeTest {
    private static final Set<String> DICTIONARY = Set.of("озеро", "арбуз");

    @Test
    @DisplayName("Угаданное слово переводит сессию в статус WIN")
    void correctGuessWinsTheGame() {
        GameSession session = new GameSession("озеро", 6, DICTIONARY);

        session.applyGuess("озеро");

        assertEquals(Status.WIN, session.getStatus());
    }

    @Test
    @DisplayName("После 6 неудачных попыток сессия переходит в статус LOSE")
    void sixFailedAttemptsLoseTheGame() {
        GameSession session = new GameSession("озеро", 6, DICTIONARY);

        for (int i = 0; i < 6; i++) {
            session.applyGuess("арбуз");
        }

        assertEquals(Status.LOSE, session.getStatus());
    }

    @Test
    @DisplayName("При поражении показывается загаданное слово")
    void answerIsRevealedOnLoss() {
        GameSession session = new GameSession("озеро", 1, DICTIONARY);

        session.applyGuess("арбуз");

        assertEquals(Status.LOSE, session.getStatus());
        assertEquals("озеро", session.getAnswer());
    }

    @Test
    @DisplayName("Завершённая партия больше не принимает попытки")
    void finishedGameRejectsFurtherGuesses() {
        GameSession session = new GameSession("озеро", 1, DICTIONARY);

        session.applyGuess("арбуз");

        assertThrows(IllegalStateException.class, () -> session.applyGuess("арбуз"));
    }
}
