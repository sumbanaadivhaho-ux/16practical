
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
}