public class LinkedListMiddleServerFinder {
    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    static Node findMiddleServer(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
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

    public static void main(String[] args) {
        Node servers = buildList(5, 10, 15, 20, 25);
        Node middle = findMiddleServer(servers);
        System.out.println(middle != null ? middle.val : "null");
    }
}