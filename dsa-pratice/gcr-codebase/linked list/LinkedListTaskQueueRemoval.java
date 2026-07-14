public class LinkedListTaskQueueRemoval {
    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    static Node removeTask(Node head, int taskId) {
        if (head == null) {
            return null;
        }

        if (head.val == taskId) {
            return head.next;
        }

        Node prev = head;
        Node curr = head.next;

        while (curr != null && curr.val != taskId) {
            prev = curr;
            curr = curr.next;
        }

        if (curr != null) {
            prev.next = curr.next;
        }

        return head;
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
        Node taskQueue = buildList(1, 2, 3, 4);
        taskQueue = removeTask(taskQueue, 1);
        System.out.println(listToString(taskQueue));
    }
}