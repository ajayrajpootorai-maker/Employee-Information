# Employee Information Search Using Embeddings

A Java console application that lets users search employee information with
natural-language queries. Instead of matching exact keywords, the app converts
employee records and queries into **embeddings** (dense vectors that capture
meaning) and ranks results by cosine similarity.

## Requirements Covered

| # | Requirement | Implementation |
|---|-------------|----------------|
| 1 | Sample employee dataset (ID, name, department, designation, skills) | `EmployeeDataset` — 18 sample employees |
| 2 | Convert employee information into embeddings | `all-MiniLM-L6-v2` sentence embedding model via LangChain4j (`AllMiniLmL6V2EmbeddingModel`) |
| 3 | Store embeddings in an embedding store | `InMemoryEmbeddingStore` (LangChain4j) |
| 4 | Accept natural-language search queries | Interactive console prompt (`query>`) |
| 5 | Retrieve most relevant records by similarity | `EmbeddingStore.search()` with `EmbeddingSearchRequest` (cosine similarity, top-5, min score 0.3) |
| 6 | Display matching employee information | Ranked results table with similarity scores |

## How It Works

1. Each `Employee` is rendered as a natural-language sentence
   (e.g. *"Alice Johnson is a Senior Software Engineer in the Engineering
   department. Skills: Java, Spring Boot, ..."*).
2. All descriptions are embedded in one batch (`embeddingModel.embedAll`)
   and stored in `InMemoryEmbeddingStore` as `TextSegment`s carrying the
   employee fields as metadata.
3. A user query is embedded the same way, and the store returns the
   closest employee vectors by cosine similarity — so *"who knows machine
   learning"* finds the ML engineer even though those words aren't in the record.

The embedding model runs **locally on CPU** (ONNX Runtime + DJL/Hugging Face
tokenizer). No API key or external service is needed; the model files are
downloaded automatically on first run.

## Prerequisites

- Java 17+ (developed on Java 21)
- Maven 3.x
- Internet access on first run (Maven dependencies + ~90 MB model download)

## How to Run

```bash
cd "Employee Information"
mvn compile exec:java
```

## Usage

```
query> who knows machine learning
query> someone good with databases and data pipelines
query> people who handle hiring
query> all      # list every employee
query> quit     # exit
```

Results are printed as a ranked table:

```
Rank Score   ID       Name                 Department                 Designation                  Skills
-----------------------------------------------------------------------------------------------------
1    0.7231  E003     Carla Gomez          Data Science               Machine Learning Engineer    Python, PyTorch, NLP, ...
2    0.5124  E013     Mia Thompson         Data Science               Data Engineer                Apache Spark, Airflow, ...
```

## Project Structure

```
pom.xml                                                        Maven config + dependencies
src/main/java/com/example/employeesearch/
    Employee.java           Employee record + text rendering for embedding
    EmployeeDataset.java    Sample dataset (18 employees)
    EmployeeSearchApp.java  Main: embed -> store -> query loop -> display
```

## Key Dependencies

- `dev.langchain4j:langchain4j` — `EmbeddingStore`, `InMemoryEmbeddingStore`,
  `EmbeddingSearchRequest`/`EmbeddingMatch`
- `dev.langchain4j:langchain4j-embeddings-all-minilm-l6-v2` — local
  `all-MiniLM-L6-v2` embedding model (ONNX)

## Tuning

- `MAX_RESULTS` (default 5) — number of matches returned per query
- `MIN_SCORE` (default 0.3) — minimum cosine similarity; raise it for stricter
  matching, lower it to always get results
