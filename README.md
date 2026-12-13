# Mini Search Engine

A lightweight, inverted-index search engine built from scratch in Java that indexes local text documents, processes multi-term queries, and ranks results using TF-IDF with contextual snippet previews.

## Core Features
- **Document Ingestion & Tokenization:** Reads `.txt` files, normalizes casing, strips punctuation, and filters out common stopwords via an $O(1)$ `HashSet`.
- **Inverted Index:** Maps each unique vocabulary term to a postings map (`Map<String, Map<String, Integer>>`) storing document names and term frequencies for fast lookup.
- **TF-IDF Relevance Ranking:** Scores and ranks matching documents using Term Frequency–Inverse Document Frequency so rarer, high-signal query terms carry higher weight.
- **Contextual Snippet Previews:** Extracts and displays the matching sentence from each ranked document alongside its relevance score.
- **Interactive CLI:** Command-line search loop supporting single-term and multi-term queries.

## Project Structure
```text
mini-search-engine/
├── docs/                  # Sample .txt document corpus
├── src/
│   ├── Main.java          # CLI entry point & interactive search loop
│   ├── Tokenizer.java     # Text normalization & stopword filtering
│   ├── InvertedIndex.java # Inverted index & document store
│   └── Ranker.java        # TF-IDF scoring, sorting & snippet extraction
├── .gitignore
└── README.md