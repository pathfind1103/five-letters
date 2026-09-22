package academy.fiveletters.mandatory.mr1;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.DictionaryLoader;
import academy.fiveletters.GameSessionFactory;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: словарь. */
@DisplayName("MR1. Словарь")
class DictionaryTest {

    @Test
    @DisplayName("Словарь содержит не меньше 50 слов")
    void dictionaryContainsAtLeastFiftyWords() {
        List<String> dictionary = new DictionaryLoader().readDictionary();
        assertTrue(dictionary.size() >= 50, "Expected at least 50 words, but got " + dictionary.size());
    }

    @Test
    @DisplayName("Все слова словаря состоят ровно из 5 букв")
    void allWordsAreExactlyFiveLettersLong() {
        List<String> dictionary = new DictionaryLoader().readDictionary();
        for (String word : dictionary) {
            assertTrue(word.matches("[а-я]{5}"), "There is wrong word in dictionary " + word);
        }
    }

    @Test
    @DisplayName("Пустой словарь приводит к ошибке, а не к запуску игры без слова")
    void emptyDictionaryIsRejected() {
        List<String> dictionary = List.of();
        GameSessionFactory factory = new GameSessionFactory();
        assertThrows(IllegalArgumentException.class, () -> factory.startGame(dictionary, 6, 10));
    }
}
