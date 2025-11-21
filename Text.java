import java.util.ArrayList;
import java.util.List;

/**
 * Клас для тексту що складається з масиву речень
 */
public class Text {

    private final List<Sentence> sentences = new ArrayList<>();

    public Text(String raw) {
        raw = raw.replaceAll("[ \\t]+", " ");

        String[] split = raw.split("(?<=[.!?])");
        for (String s : split) {
            if (!s.trim().isEmpty())
                sentences.add(new Sentence(s.trim()));
        }
    }

    public List<Word> getAllWords() {
        List<Word> words = new ArrayList<>();
        for (Sentence s : sentences)
            words.addAll(s.extractWords());
        return words;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Sentence s : sentences)
            sb.append(s.toString()).append(" ");
        return sb.toString().trim();
    }
}
