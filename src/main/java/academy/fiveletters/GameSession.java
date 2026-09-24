package academy.fiveletters;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class GameSession {
    private final String answer;
    private final int maxAttempts;
    private int attemptsUsed;
    private final List<String> attemptsHistory;
    private Status status;
    private final Set<String> dictionary;

    public GameSession(String answer, int maxAttempts, Set<String> dictionary) {
        if (!WordRules.isValid(answer)) {
            throw new IllegalArgumentException(
                    "Answer must contain exactly " + WordRules.WORD_LENGTH + " lowercase Russian letters");
        }
        if (maxAttempts <= 0) {
            throw new IllegalArgumentException("Max attempts must be positive");
        }
        if (dictionary == null || !dictionary.contains(answer)) {
            throw new IllegalArgumentException("Dictionary must contain the answer");
        }

        this.answer = answer;
        this.maxAttempts = maxAttempts;
        this.dictionary = Set.copyOf(dictionary);
        this.attemptsUsed = 0;
        this.attemptsHistory = new ArrayList<>();
        this.status = Status.IN_PROGRESS;
    }

    public GuessResult applyGuess(String guess) {
        if (status != Status.IN_PROGRESS) {
            throw new IllegalStateException("Game is already finished");
        }
        if (guess == null) {
            throw new IllegalArgumentException("Guess must not be null");
        }

        String normalizedGuess = guess.toLowerCase(Locale.ROOT);
        validateGuess(normalizedGuess);

        List<LetterStatus> letterStatuses = matchLetters(normalizedGuess);

        attemptsHistory.add(normalizedGuess);
        attemptsUsed++;

        if (normalizedGuess.equals(answer)) {
            status = Status.WIN;
        } else if (attemptsUsed >= maxAttempts) {
            status = Status.LOSE;
        }

        return new GuessResult(normalizedGuess, letterStatuses);
    }

    public String getAnswer() {
        return answer;
    }

    public Status getStatus() {
        return status;
    }

    public int getAttemptsUsed() {
        return attemptsUsed;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public int getRemainingAttempts() {
        return getMaxAttempts() - getAttemptsUsed();
    }

    private void validateGuess(String guess) {
        if (!WordRules.hasCorrectLength(guess)) {
            throw new IllegalArgumentException("Guess must contain exactly " + WordRules.WORD_LENGTH + " letters");
        }

        if (!WordRules.containsOnlyRussianLetters(guess)) {
            throw new IllegalArgumentException("Guess must contain only Russian letters");
        }

        if (!dictionary.contains(guess)) {
            throw new IllegalArgumentException("Guess must be present in the dictionary");
        }
    }

    private List<LetterStatus> matchLetters(String guess) {
        List<LetterStatus> result = new ArrayList<>();
        boolean[] usedAnswerPositions = new boolean[answer.length()];

        for (int i = 0; i < answer.length(); i++) {
            if (answer.charAt(i) == guess.charAt(i)) {
                result.add(LetterStatus.CORRECT);
                usedAnswerPositions[i] = true;
            } else {
                result.add(LetterStatus.ABSENT);
            }
        }

        for (int i = 0; i < answer.length(); i++) {
            if (result.get(i) != LetterStatus.CORRECT) {
                for (int j = 0; j < answer.length(); j++) {
                    if (guess.charAt(i) == answer.charAt(j) && !usedAnswerPositions[j]) {
                        result.set(i, LetterStatus.PRESENT);
                        usedAnswerPositions[j] = true;
                        break;
                    }
                }
            }
        }

        return result;
    }
}
