package academy.fiveletters;

import java.util.List;

public record GuessResult(List<LetterStatus> letterStatuses) {
    public GuessResult {
        letterStatuses = List.copyOf(letterStatuses);
    }
}
