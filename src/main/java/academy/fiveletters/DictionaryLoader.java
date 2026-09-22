package academy.fiveletters;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class DictionaryLoader {
    public List<String> readDictionary() {
        var resource = DictionaryLoader.class.getResourceAsStream("/dictionary.txt");

        if (resource == null) {
            throw new IllegalStateException("Resource /dictionary not found");
        }

        List<String> dictionary;

        try (var reader = new BufferedReader(new InputStreamReader(resource, StandardCharsets.UTF_8))) {
            dictionary = reader.lines()
                    .map(String::strip)
                    .filter(line -> !line.isEmpty() && !line.startsWith("#"))
                    .map(word -> {
                        if (!word.matches("[а-я]{5}")) {
                            throw new IllegalStateException("Invalid dictionary word: " + word);
                        }
                        return word;
                    })
                    .toList();

        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read dictionary", e);
        }

        if (dictionary.isEmpty()) {
            throw new IllegalStateException("Dictionary resource contains no words");
        }

        return dictionary;
    }
}
