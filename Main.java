import java.util.*;

public class Main {

    public static void main(String[] args) {

        // Вхідний текст
        String input = "Ось приклад тексту. Інші слова: Око, яблуко, університет, Індія, авто.";

        try {
            Text text = new Text(input);
            List<Word> allWords = text.getAllWords();

            // Слова на голосну
            List<Word> vowelWords = new ArrayList<>();
            for (Word w : allWords)
                if (w.startsWithVowel())
                    vowelWords.add(w);

            // Сортування за другою літерою
            vowelWords.sort(Comparator.comparing(Word::secondLetter));

            if (vowelWords.isEmpty()) {
                System.out.println("Немає слів, що починаються на голосну.");
            } else {
                System.out.println("Відсортовані слова:");
                for (Word w : vowelWords)
                    System.out.println(w);
            }

        } catch (Exception e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}
