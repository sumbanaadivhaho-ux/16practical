// This code was developed with assistance from Microsoft Copilot.
// No paid version of an AI tool was used.

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;



public class tryHeapsort {
    private static class Node {
        String key;   // the word itself
        Node(String k) { key = k; }
    }

    private Node[] A;   // heap array
    private int n;      // size of heap

    public tryHeapsort(int maxSize) {
        A = new Node[maxSize + 1]; // 1-based indexing
        n = 0;
    }

    // Utility methods
    private int left(int i) { return 2 * i; }
    private int right(int i) { return 2 * i + 1; }
    private int parent(int i) { return i / 2; }

    private void swap(int i, int j) {
        Node temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }

    private void heapify(int i) {
        int l = left(i), r = right(i), top;
        if (l <= n && A[l].key.compareTo(A[i].key) > 0) top = l;
        else top = i;
        if (r <= n && A[r].key.compareTo(A[top].key) > 0) top = r;
        if (top != i) {
            swap(i, top);
            heapify(top);
        }
    }

    public void buildUp(Node[] X, int sizeX) {
        for (int i = 1; i <= sizeX; i++) A[i] = X[i];
        n = sizeX;
        for (int i = n / 2; i > 0; i--) heapify(i);
    }

    public void insert(Node N) {
        n++;
        int i = n;
        while (i > 1 && A[parent(i)].key.compareTo(N.key) < 0) {
            A[i] = A[parent(i)];
            i = parent(i);
        }
        A[i] = N;
    }
    public Node[] sort(Node[] X, int sizeX) {
        buildUp(X, sizeX);
        for (int i = n; i > 1; i--) {
            swap(1, i);
            n--;
            heapify(1);
        }
        return A;
    }

    public static void main(String[] args) throws IOException {
    // (c) First test with a short array of ~20 words
    String[] testWords = {"apple","banana","pear","grape","orange","melon","kiwi",
                          "plum","peach","berry","date","fig","lime","mango",
                          "apricot","papaya","guava","coconut","lemon","cherry"};

    Node[] testNodes = new Node[testWords.length + 1];
    for (int i = 0; i < testWords.length; i++) testNodes[i+1] = new Node(testWords[i]);

    tryHeapsort testHeap = new tryHeapsort(testWords.length);
    Node[] testSorted = testHeap.sort(testNodes, testWords.length);

    System.out.println("Test run (20 words, bottom-up):");
    for (int i = 1; i <= testWords.length; i++) System.out.print(testSorted[i].key + " ");
    System.out.println("\n");

    // (c) Now run on full Ulysses dataset
    List<Node> words = new ArrayList<>();
    BufferedReader br = new BufferedReader(new FileReader("theAnagrams.tex"));
    String line;
    while ((line = br.readLine()) != null) {
        line = line.replaceAll("[^a-zA-Z ]", ""); // keep only letters and spaces
        for (String w : line.split("\\s+")) {
            if (!w.isEmpty()) words.add(new Node(w.toLowerCase()));
        }
    }
    br.close();

    Node[] X = new Node[words.size() + 1];
    for (int i = 0; i < words.size(); i++) X[i+1] = words.get(i);

    // (d) Timing bottom-up
    tryHeapsort heap1 = new tryHeapsort(words.size());
    long start = System.nanoTime();
    Node[] sortedBottomUp = heap1.sort(X, words.size());
    long end = System.nanoTime();
    long bottomUpTime = end - start;

    // (d) Timing top-down
    tryHeapsort heap2 = new tryHeapsort(words.size());
    for (int i = 1; i <= words.size(); i++) heap2.insert(X[i]);
    start = System.nanoTime();
    Node[] sortedTopDown = heap2.sort(X, words.size());
    end = System.nanoTime();
    long topDownTime = end - start;

    // (e) Display results clearly
    System.out.println("\nBottom-up time: " + bottomUpTime + " ns");
    System.out.println("\nTop-down time: " + topDownTime + " ns");
    System.out.println("");

    System.out.println("Bottom-up sorted words:");
    for (int i = 1; i <= words.size(); i++) System.out.print(sortedBottomUp[i].key + " ");
    System.out.println("\nBottom-up time: " + bottomUpTime + " ns");

    System.out.println("\nTop-down sorted words:");
    for (int i = 1; i <= words.size(); i++) System.out.print(sortedTopDown[i].key + " ");
    System.out.println("\nTop-down time: " + topDownTime + " ns");
}



}