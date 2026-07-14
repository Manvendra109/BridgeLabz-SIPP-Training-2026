public class LinkedListInsertionAfterTrack {
    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    static void insertAfter(Node current, int trackId) {
        if (current == null) {
            return;
        }

        Node newNode = new Node(trackId);
        newNode.next = current.next;
        current.next = newNode;
    }

    static Node buildList(int... values) {
        Node dummy = new Node(0);
        Node tail = dummy;

        for (int value : values) {
            tail.next = new Node(value);
            tail = tail.next;
        }

        return dummy.next;
    }

    static String listToString(Node head) {
        StringBuilder builder = new StringBuilder();
        Node current = head;

        while (current != null) {
            builder.append(current.val);
            if (current.next != null) {
                builder.append(" -> ");
            }
            current = current.next;
        }

        return builder.toString();
    }

    public static void main(String[] args) {
        Node queue = buildList(101, 102, 103);
        insertAfter(queue, 999);
        System.out.println(listToString(queue));
    }
}