public class UndoBuffer {
    private final String[] data;
    private int start;
    private int top;
    private int size;

    public UndoBuffer(int maxDepth) {
        if (maxDepth <= 0) {
            throw new IllegalArgumentException("maxDepth must be positive");
        }

        data = new String[maxDepth];
        start = 0;
        top = -1;
        size = 0;
    }

    public String push(String edit) {
        if (edit == null) {
            throw new IllegalArgumentException("edit cannot be null");
        }

        String evicted = null;

        if (size == data.length) {
            evicted = data[start];
            data[start] = edit;
            top = start;
            start = (start + 1) % data.length;
        } else {
            int insertIndex = (start + size) % data.length;
            data[insertIndex] = edit;
            top = insertIndex;
            size++;
        }

        return evicted;
    }

    public String pop() {
        if (isEmpty()) {
            throw new RuntimeException("Nothing to undo");
        }

        String edit = data[top];
        data[top] = null;

        if (size == 1) {
            start = 0;
            top = -1;
            size = 0;
            return edit;
        }

        top = (top - 1 + data.length) % data.length;
        size--;
        return edit;
    }

    public String peek() {
        if (isEmpty()) {
            throw new RuntimeException("Nothing to undo");
        }

        return data[top];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return data.length;
    }

    public static void main(String[] args) {
        UndoBuffer undoBuffer = new UndoBuffer(3);

        System.out.println("Evicted on push: " + undoBuffer.push("type A"));
        System.out.println("Evicted on push: " + undoBuffer.push("type B"));
        System.out.println("Evicted on push: " + undoBuffer.push("type C"));
        System.out.println("Evicted on push: " + undoBuffer.push("type D"));
        System.out.println("Peek: " + undoBuffer.peek());
        System.out.println("Undo: " + undoBuffer.pop());
        System.out.println("Undo: " + undoBuffer.pop());
        System.out.println("Undo: " + undoBuffer.pop());
    }
}