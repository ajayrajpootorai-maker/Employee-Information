package com.example.employeesearch;

import dev.langchain4j.data.document.Metadata;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.allminilml6v2.AllMiniLmL6V2EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingMatch;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;

import java.util.List;
import java.util.Scanner;

/**
 * Employee information search using embeddings.
 *
 * Each employee is converted to a natural-language description, embedded with
 * a local all-MiniLM-L6-v2 sentence transformer, and stored in an embedding
 * store. User queries are embedded the same way and matched by cosine
 * similarity, so results are ranked by meaning rather than exact keywords.
 */
public class EmployeeSearchApp {

    private static final int MAX_RESULTS = 5;
    private static final double MIN_SCORE = 0.3;

    public static void main(String[] args) {
        List<Employee> employees = EmployeeDataset.load();

        System.out.println("Loading embedding model (all-MiniLM-L6-v2)...");
        EmbeddingModel embeddingModel = new AllMiniLmL6V2EmbeddingModel();

        EmbeddingStore<TextSegment> embeddingStore = new InMemoryEmbeddingStore<>();

        // Convert employee info to text segments, embed them, and store.
        List<TextSegment> segments = employees.stream()
                .map(EmployeeSearchApp::toSegment)
                .toList();
        List<Embedding> embeddings = embeddingModel.embedAll(segments).content();
        embeddingStore.addAll(embeddings, segments);

        System.out.printf("Indexed %d employee records.%n%n", employees.size());
        System.out.println("Employee Information Search");
        System.out.println("---------------------------");
        System.out.println("Type a natural-language query, e.g.:");
        System.out.println("  \"who knows machine learning\"");
        System.out.println("  \"someone good with databases and data pipelines\"");
        System.out.println("  \"people who handle hiring\"");
        System.out.println("Type 'all' to list every employee, or 'quit' to exit.\n");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("query> ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String query = scanner.nextLine().trim();
                if (query.isEmpty()) {
                    continue;
                }
                if (query.equalsIgnoreCase("quit") || query.equalsIgnoreCase("exit")) {
                    break;
                }
                if (query.equalsIgnoreCase("all")) {
                    printEmployees(employees);
                    continue;
                }
                search(embeddingModel, embeddingStore, query);
            }
        }
        System.out.println("Goodbye.");
    }

    private static void search(EmbeddingModel model, EmbeddingStore<TextSegment> store, String query) {
        Embedding queryEmbedding = model.embed(query).content();

        EmbeddingSearchRequest request = EmbeddingSearchRequest.builder()
                .queryEmbedding(queryEmbedding)
                .maxResults(MAX_RESULTS)
                .minScore(MIN_SCORE)
                .build();

        List<EmbeddingMatch<TextSegment>> matches = store.search(request).matches();

        if (matches.isEmpty()) {
            System.out.println("No relevant employees found (min similarity score "
                    + MIN_SCORE + "). Try rephrasing.%n");
            return;
        }

        System.out.printf("%-4s %-6s %-8s %-20s %-26s %-28s %s%n",
                "Rank", "Score", "ID", "Name", "Department", "Designation", "Skills");
        System.out.println("-".repeat(118));
        int rank = 1;
        for (EmbeddingMatch<TextSegment> match : matches) {
            Metadata m = match.embedded().metadata();
            System.out.printf("%-4d %-6.4f %-8s %-20s %-26s %-28s %s%n",
                    rank++,
                    match.score(),
                    m.getString("employeeId"),
                    m.getString("name"),
                    m.getString("department"),
                    m.getString("designation"),
                    m.getString("skills"));
        }
        System.out.println();
    }

    private static void printEmployees(List<Employee> employees) {
        System.out.printf("%-8s %-20s %-26s %-28s %s%n",
                "ID", "Name", "Department", "Designation", "Skills");
        System.out.println("-".repeat(112));
        for (Employee e : employees) {
            System.out.printf("%-8s %-20s %-26s %-28s %s%n",
                    e.id(), e.name(), e.department(), e.designation(), e.skillsAsString());
        }
        System.out.println();
    }

    private static TextSegment toSegment(Employee e) {
        Metadata metadata = new Metadata()
                .put("employeeId", e.id())
                .put("name", e.name())
                .put("department", e.department())
                .put("designation", e.designation())
                .put("skills", e.skillsAsString());
        return TextSegment.from(e.toSearchableText(), metadata);
    }
}
