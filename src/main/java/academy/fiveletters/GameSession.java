package academy.fiveletters;

import java.util.List;

public class GameSession {
    private final String answer;
    private final int maxAttempts;
    private int attemptsUsed;
    private final List<String> attemptsHistory;
    private Status status;

    public GameSession(String answer, int maxAttempts) {
        if (answer == null) {
            throw new IllegalArgumentException("Answer must be not null.");
        }

        if (!answer.matches("[а-я]{5}")) {
            throw new IllegalArgumentException("Answer must contain exactly 5 lowercase Russian letters");
        }

        if (maxAttempts <= 0) {
            throw new IllegalArgumentException("Max attempts must be a positive integer.");
        }

        this.answer = answer;
        this.maxAttempts = maxAttempts;
        this.attemptsUsed = 0;
        this.attemptsHistory = new java.util.ArrayList<>();
        this.status = Status.IN_PROGRESS;
    }

    public String getAnswer() {
        return answer;
    }
}
