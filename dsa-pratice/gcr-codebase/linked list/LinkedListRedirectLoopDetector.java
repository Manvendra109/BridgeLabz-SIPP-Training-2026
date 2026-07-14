public class LinkedListRedirectLoopDetector {
    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    static boolean hasRedirectLoop(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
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

    static Node nodeAt(Node head, int index) {
        Node current = head;
        for (int i = 0; current != null && i < index; i++) {
            current = current.next;
        }
        return current;
    }

    static void createCycle(Node head, int index) {
        if (head == null) {
            return;
        }

        Node cycleStart = nodeAt(head, index);
        if (cycleStart == null) {
            return;
        }

        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }

        tail.next = cycleStart;
    }

    public static void main(String[] args) {
        Node redirects = buildList(7, 8, 9, 10);
        createCycle(redirects, 1);
        System.out.println(hasRedirectLoop(redirects));
    }
}