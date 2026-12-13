import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InvertedIndex {
    // term -> (docName -> frequency in that doc)
    private final Map<String, Map<String, Integer>> index = new HashMap<>();
    // docName -> raw document text (used for generating result snippets)
    private final Map<String, String> documents = new HashMap<>();

    public void addDocument(String docName, String rawContent, List<String> tokens) {
        documents.put(docName, rawContent);
        for (String token : tokens) {
            index.computeIfAbsent(token, k -> new HashMap<>())
                 .merge(docName, 1, Integer::sum);
        }
    }

    public Map<String, Integer> getPostings(String term) {
        return index.getOrDefault(term, Collections.emptyMap());
    }

    public String getDocumentContent(String docName) {
        return documents.getOrDefault(docName, "");
    }

    public int getTotalDocuments() {
        return documents.size();
    }
}