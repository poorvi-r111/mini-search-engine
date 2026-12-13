import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        File docsFolder = new File("docs");
        File[] files = docsFolder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            System.out.println("No .txt files found in docs/");
            return;
        }

        InvertedIndex invertedIndex = new InvertedIndex();

        for (File file : files) {
            String content = Files.readString(file.toPath());
            List<String> tokens = Tokenizer.tokenize(content);
            invertedIndex.addDocument(file.getName(), content, tokens);
        }

        System.out.println("Indexed " + invertedIndex.getTotalDocuments() + " documents.");
        System.out.println("Type a search query (or 'exit' to quit):");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("\nsearch> ");
                String query = scanner.nextLine();

                if (query.equalsIgnoreCase("exit")) {
                    break;
                }

                List<Ranker.SearchResult> results = Ranker.search(query, invertedIndex);

                if (results.isEmpty()) {
                    System.out.println("No matching documents found.");
                } else {
                    for (int i = 0; i < results.size(); i++) {
                        Ranker.SearchResult res = results.get(i);
                        System.out.printf("%d. %s (score: %.4f)%n   \"%s\"%n",
                                i + 1, res.docName(), res.score(), res.snippet());
                    }
                }
            }
        }
    }
}