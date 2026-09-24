package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.fiveletters.GameSession;
import academy.fiveletters.GuessResult;
import academy.fiveletters.LetterStatus;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: раскраска букв. */
@DisplayName("MR2. Проверка букв")
class LetterMatchingTest {
    private static final Set<String> DICTIONARY = Set.of("озеро", "арбуз", "сорок", "оооом", "клещи");

    @Test
    @DisplayName("Базовый случай: загадано \"озеро\", ввод \"арбуз\" -> ❌🟡❌❌🟡")
    void basicCase() {
        GameSession session = new GameSession("озеро", 6, DICTIONARY);
        GuessResult result = session.applyGuess("арбуз");

        List<LetterStatus> statuses = List.of(
                LetterStatus.ABSENT,
                LetterStatus.PRESENT,
                LetterStatus.ABSENT,
                LetterStatus.ABSENT,
                LetterStatus.PRESENT);
        GuessResult expectedResult = new GuessResult("арбуз", statuses);

        assertEquals(expectedResult, result);
    }

    @Test
    @DisplayName("Полное совпадение: загадано \"озеро\", ввод \"озеро\" -> ✅✅✅✅✅")
    void exactMatch() {
        GameSession session = new GameSession("озеро", 6, DICTIONARY);
        GuessResult result = session.applyGuess("озеро");

        List<LetterStatus> statuses = List.of(
                LetterStatus.CORRECT,
                LetterStatus.CORRECT,
                LetterStatus.CORRECT,
                LetterStatus.CORRECT,
                LetterStatus.CORRECT);
        GuessResult expectedResult = new GuessResult("озеро", statuses);

        assertEquals(expectedResult, result);
    }

    @Test
    @DisplayName("Повторяющиеся буквы: загадано \"сорок\", ввод \"оооом\" -> ❌✅❌✅❌")
    void repeatedLettersAreNotDoubleCounted() {
        GameSession session = new GameSession("сорок", 6, DICTIONARY);
        GuessResult result = session.applyGuess("оооом");

        List<LetterStatus> statuses = List.of(
                LetterStatus.ABSENT,
                LetterStatus.CORRECT,
                LetterStatus.ABSENT,
                LetterStatus.CORRECT,
                LetterStatus.ABSENT);
        GuessResult expectedResult = new GuessResult("оооом", statuses);

        assertEquals(expectedResult, result);
    }

    @Test
    @DisplayName("Ни одна буква не подошла: все позиции ❌")
    void noMatchingLetters() {
        GameSession session = new GameSession("арбуз", 6, DICTIONARY);
        GuessResult result = session.applyGuess("клещи");

        List<LetterStatus> statuses = List.of(
                LetterStatus.ABSENT,
                LetterStatus.ABSENT,
                LetterStatus.ABSENT,
                LetterStatus.ABSENT,
                LetterStatus.ABSENT);
        GuessResult expectedResult = new GuessResult("клещи", statuses);

        assertEquals(expectedResult, result);
    }
}
