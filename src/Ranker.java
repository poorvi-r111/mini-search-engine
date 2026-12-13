import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Ranker {

    public record SearchResult(String docName, double score, String snippet) {}

    public static List<SearchResult> search(String query, InvertedIndex index) {
        List<String> queryTokens = Tokenizer.tokenize(query);
        Map<String, Double> docScores = new HashMap<>();

        int totalDocs = index.getTotalDocuments();

        for (String term : queryTokens) {
            Map<String, Integer> postings = index.getPostings(term);
            if (postings.isEmpty()) {
                continue;
            }

            double idf = Math.log((double) totalDocs / (1 + postings.size())) + 1.0;

            for (Map.Entry<String, Integer> entry : postings.entrySet()) {
                String docName = entry.getKey();
                int tf = entry.getValue();
                docScores.merge(docName, tf * idf, Double::sum);
            }
        }

        List<SearchResult> results = new ArrayList<>();
        for (Map.Entry<String, Double> entry : docScores.entrySet()) {
            String docName = entry.getKey();
            String snippet = extractSnippet(index.getDocumentContent(docName), queryTokens);
            results.add(new SearchResult(docName, entry.getValue(), snippet));
        }

        results.sort((a, b) -> Double.compare(b.score(), a.score()));
        return results;
    }

    // Finds the first sentence containing any query token, or falls back to the opening line
    private static String extractSnippet(String content, List<String> queryTokens) {
        if (content == null || content.isBlank()) {
            return "";
        }

        String[] sentences = content.split("(?<=[.!?])\\s+|\\R+");
        for (String sentence : sentences) {
            String lower = sentence.toLowerCase();
            for (String token : queryTokens) {
                if (lower.contains(token)) {
                    String trimmed = sentence.trim();
                    return trimmed.length() > 110 ? trimmed.substring(0, 107) + "..." : trimmed;
                }
            }
        }

        String fallback = sentences[0].trim();
        return fallback.length() > 110 ? fallback.substring(0, 107) + "..." : fallback;
    }
}