package academy.fiveletters;

import java.util.regex.Pattern;

final class WordRules {
    static final int WORD_LENGTH = 5;

    private static final Pattern RUSSIAN_LETTERS = Pattern.compile("[а-я]+");

    private WordRules() {}

    static boolean hasCorrectLength(String word) {
        return word != null && word.length() == WORD_LENGTH;
    }

    static boolean containsOnlyRussianLetters(String word) {
        return word != null && RUSSIAN_LETTERS.matcher(word).matches();
    }

    static boolean isValid(String word) {
        return hasCorrectLength(word) && containsOnlyRussianLetters(word);
    }
}
