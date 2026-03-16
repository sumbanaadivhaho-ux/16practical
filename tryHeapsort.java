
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

}