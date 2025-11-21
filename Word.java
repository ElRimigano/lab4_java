import java.util.ArrayList;
import java.util.List;

/**
 * Клас для представлення слова
 */
public class Word {
    private final List<Letter> letters = new ArrayList<>();

    public Word(String s) {
        for (char c : s.toCharArray()) {
            letters.add(new Letter(c));
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Letter l : letters)
            sb.append(l.getValue());
        return sb.toString();
    }

    public boolean startsWithVowel() {
        String vowels = "аеєиіїоуюяaeiouy";
        char first = Character.toLowerCase(letters.get(0).getValue());
        return vowels.indexOf(first) >= 0;
    }

    public char secondLetter() {
        if (letters.size() > 1)
            return Character.toLowerCase(letters.get(1).getValue());
        return 0;
    }
}
