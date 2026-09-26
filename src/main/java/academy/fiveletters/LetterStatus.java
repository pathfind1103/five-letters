package academy.fiveletters;

public enum LetterStatus {
    CORRECT("✅"),
    PRESENT("\uD83D\uDFE1"),
    ABSENT("❌");

    private final String symbol;

    LetterStatus(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }
}
