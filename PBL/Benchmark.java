import java.util.*;
import java.io.*;

public class Benchmark {

    private static final int ITERATIONS = 2000;   // how many times we repeat a search to get a fair average
    private static final int WARMUP = 200;         // extra runs first, so JVM "warm-up" doesn't skew results

    public static void main(String[] args) {
        System.out.println("===== TASK 5: BENCHMARKING REPORT =====\n");

        benchmarkTask1And2();
        benchmarkTask3();
        benchmarkTask4();
    }

    // ---------- TASK 1 & 2: Text parsing + structure building ----------
    public static void benchmarkTask1And2() {
        Runtime rt = Runtime.getRuntime();
        rt.gc();
        long memBefore = rt.totalMemory() - rt.freeMemory();

        long start = System.nanoTime();
        BookEngine.loadBook("PBL/book.txt");   // also calls buildGraph() inside
        long end = System.nanoTime();

        long memAfter = rt.totalMemory() - rt.freeMemory();

        System.out.println("---- Task 1 & 2: Parsing + Structure Building ----");
        System.out.println("Time taken: " + (end - start) / 1_000_000 + " ms");
        System.out.println("Memory used: " + (memAfter - memBefore) / 1024 + " KB");
        System.out.println("Words stored: " + BookEngine.allWords.size());
        System.out.println("Unique words: " + BookEngine.frequency.size());
        System.out.println();
    }

    // ---------- TASK 3: Prefix Search (Trie) vs Linear Scan ----------
    public static void benchmarkTask3() {
        String prefix = "ka";

        long memBefore = usedMemory();
        BookEngine.WordTrie trie = new BookEngine.WordTrie();
        for (String word : BookEngine.frequency.keySet()) trie.insert(word);
        long memAfter = usedMemory();
        System.out.println("Trie memory: " + (memAfter - memBefore) / 1024 + " KB");

        // Warm-up: run both methods a few times first so JVM optimizes them
        for (int i = 0; i < WARMUP; i++) {
            linearPrefixSearch(prefix);
            trie.getWordsWithPrefix(prefix);
        }

        long linearTotal = 0;
        for (int i = 0; i < ITERATIONS; i++) {
            long s = System.nanoTime();
            linearPrefixSearch(prefix);
            linearTotal += System.nanoTime() - s;
        }

        long trieTotal = 0;
        for (int i = 0; i < ITERATIONS; i++) {
            long s = System.nanoTime();
            trie.getWordsWithPrefix(prefix);
            trieTotal += System.nanoTime() - s;
        }

        System.out.println("---- Task 3: Prefix Search (average over " + ITERATIONS + " runs) ----");
        System.out.println("Linear scan avg time: " + (linearTotal / ITERATIONS) + " ns");
        System.out.println("Trie search avg time: " + (trieTotal / ITERATIONS) + " ns");
        System.out.println();
    }

    private static long usedMemory() {
        Runtime rt = Runtime.getRuntime();
        rt.gc();
        return rt.totalMemory() - rt.freeMemory();
    }

    // Checks every unique word one by one (no Trie)
    private static List<String> linearPrefixSearch(String prefix) {
        List<String> result = new ArrayList<>();
        for (String word : BookEngine.frequency.keySet()) {
            if (word.startsWith(prefix)) result.add(word);
        }
        return result;
    }

    // ---------- TASK 4: Inverted Index lookup vs Raw text search ----------
    public static void benchmarkTask4() {
        String word = "kadem";
        int startPage = 1, endPage = 3;
        int PAGE_SIZE = 50;

        long memBefore = usedMemory();
        WordIndexer indexer = new WordIndexer();
        indexer.loadBook("PBL/book.txt");
        long memAfter = usedMemory();
        System.out.println("Inverted index memory: " + (memAfter - memBefore) / 1024 + " KB");

        // Warm-up
        for (int i = 0; i < WARMUP; i++) indexer.searchInPageRange(word, startPage, endPage);
        for (int i = 0; i < 20; i++) rawSearchInPageRange(word, startPage, endPage, PAGE_SIZE);

        long indexTotal = 0;
        for (int i = 0; i < ITERATIONS; i++) {
            long s = System.nanoTime();
            indexer.searchInPageRange(word, startPage, endPage);
            indexTotal += System.nanoTime() - s;
        }

        int rawIterations = 50;   // kept small, raw search opens the file every time (slow)
        long rawTotal = 0;
        for (int i = 0; i < rawIterations; i++) {
            long s = System.nanoTime();
            rawSearchInPageRange(word, startPage, endPage, PAGE_SIZE);
            rawTotal += System.nanoTime() - s;
        }

        System.out.println("---- Task 4: Word-in-Page-Range Search ----");
        System.out.println("Inverted Index avg time (" + ITERATIONS + " runs): " + (indexTotal / ITERATIONS) + " ns");
        System.out.println("Raw text search avg time (" + rawIterations + " runs): " + (rawTotal / rawIterations) + " ns");
    }

    // Reads the file line by line every single time it is called, no index used
    private static boolean rawSearchInPageRange(String word, int startPage, int endPage, int PAGE_SIZE) {
        try (BufferedReader br = new BufferedReader(new FileReader("PBL/book.txt"))) {
            String line;
            int lineNumber = 0;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                int page = ((lineNumber - 1) / PAGE_SIZE) + 1;
                if (page > endPage) break;          // past the range, stop early

                if (page >= startPage) {
                    String cleaned = line.toLowerCase().replaceAll("[^a-z0-9\\s]", " ");
                    for (String w : cleaned.split("\\s+")) {
                        if (w.equals(word)) return true;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading book: " + e.getMessage());
        }
        return false;
    }
}