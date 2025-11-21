/**
 * Клас для розділових знаків
 */
public class Punctuation {
    private final char value;

    public Punctuation(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }

    public String toString() {
        return String.valueOf(value);
    }
}
