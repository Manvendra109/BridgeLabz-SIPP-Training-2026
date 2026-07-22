public class PacketBuffer {
    private final int[] data;
    private int front;
    private int count;

    public PacketBuffer(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }

        data = new int[capacity];
        front = 0;
        count = 0;
    }

    public boolean enqueue(int packetId) {
        if (count == data.length) {
            return false;
        }

        data[(front + count) % data.length] = packetId;
        count++;
        return true;
    }

    public int dequeue() {
        if (count == 0) {
            throw new RuntimeException("Buffer empty");
        }

        int packetId = data[front];
        front = (front + 1) % data.length;
        count--;
        return packetId;
    }

    public int peek() {
        if (count == 0) {
            throw new RuntimeException("Buffer empty");
        }

        return data[front];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int size() {
        return count;
    }

    public static void main(String[] args) {
        PacketBuffer buffer = new PacketBuffer(3);

        System.out.println(buffer.enqueue(101));
        System.out.println(buffer.enqueue(102));
        System.out.println(buffer.enqueue(103));
        System.out.println(buffer.enqueue(104));
        System.out.println(buffer.dequeue());
        System.out.println(buffer.dequeue());
        System.out.println(buffer.peek());
    }
}