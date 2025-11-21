import java.util.ArrayList;
import java.util.List;

/**
 * Клас для представлення слова речення що складається зі слів та розділових
 * знаків
 */
public class Sentence {

    private final List<Object> parts = new ArrayList<>();

    public Sentence(String raw) {
        StringBuilder tempWord = new StringBuilder();

        for (char c : raw.toCharArray()) {
            if (Character.isLetter(c)) {
                tempWord.append(c);
            } else {
                if (tempWord.length() > 0) {
                    parts.add(new Word(tempWord.toString()));
                    tempWord.setLength(0);
                }
                if (!Character.isWhitespace(c)) {
                    parts.add(new Punctuation(c));
                }
            }
        }

        if (tempWord.length() > 0)
            parts.add(new Word(tempWord.toString()));
    }

    public List<Word> extractWords() {
        List<Word> words = new ArrayList<>();
        for (Object obj : parts)
            if (obj instanceof Word)
                words.add((Word) obj);
        return words;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Object p : parts)
            sb.append(p.toString());
        return sb.toString();
    }
}
