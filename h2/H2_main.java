package h2;

class Node {
    Node next;
    int value;

    Node(int value) {
        this.value = value;
    }
}

public class SimpleList {
    private final Node head = new Node(Integer.MIN_VALUE);

    public Node getFirst() {
        return head.next;
    }

    public Node getLast() {
        Node cur = head.next;
        if (cur == null) return null;
        while (cur.next != null) cur = cur.next;
        return cur;
    }

    public void append(int v) {
        Node n = new Node(v);
        Node cur = head;
        while (cur.next != null) cur = cur.next;
        cur.next = n;
    }

    public Node findFirst(int v) {
        Node cur = head.next;
        while (cur != null && cur.value != v) cur = cur.next;
        return cur;
    }

    public boolean insertAfter(int pre, int v) {
        Node cur = head.next;
        while (cur != null) {
            if (cur.value == pre) {
                Node n = new Node(v);
                n.next = cur.next;
                cur.next = n;
                return true;
            }
            cur = cur.next;
        }
        return false;
    }

    public boolean delete(int v) {
        Node prev = head;
        Node cur = head.next;
        while (cur != null) {
            if (cur.value == v) {
                prev.next = cur.next;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }
}
