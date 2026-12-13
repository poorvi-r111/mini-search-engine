import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Tokenizer {
    // Common glue words that don't carry meaningful search intent
    private static final Set<String> STOPWORDS = Set.of(
        "a", "an", "and", "are", "as", "at", "be", "by", "for",
        "from", "has", "he", "in", "is", "it", "its", "of", "on",
        "that", "the", "to", "was", "were", "will", "with", "than"
    );

    public static List<String> tokenize(String text) {
        List<String> tokens = new ArrayList<>();
        if (text == null || text.isBlank()) {
            return tokens;
        }

        // 1. Lowercase and replace non-alphanumeric characters (keep hyphens inside words if needed, or split cleanly)
        String cleaned = text.toLowerCase().replaceAll("[^a-z0-9\\s-]", " ");

        // 2. Split on one or more whitespace characters
        String[] rawWords = cleaned.trim().split("\\s+");

        // 3. Keep non-empty words that aren't stopwords
        for (String word : rawWords) {
            if (!word.isEmpty() && !STOPWORDS.contains(word)) {
                tokens.add(word);
            }
        }

        return tokens;
    }
}