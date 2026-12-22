package dev.daily.dsa;

import java.util.HashMap;
import java.util.Map;

/** A bounded cache that evicts the least recently accessed key. */
public final class LRUCache {
    private final int capacity;
    private final Map<Integer, Node> entries = new HashMap<>();
    private final Node head = new Node(0, 0);
    private final Node tail = new Node(0, 0);

    public LRUCache(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("capacity must be nonnegative");
        }
        this.capacity = capacity;
        head.next = tail;
        tail.previous = head;
    }

    public int get(int key) {
        Node node = entries.get(key);
        if (node == null) {
            return -1;
        }
        moveToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = entries.get(key);
        if (node != null) {
            node.value = value;
            moveToFront(node);
            return;
        }
        if (capacity == 0) {
            return;
        }
        if (entries.size() == capacity) {
            Node oldest = tail.previous;
            unlink(oldest);
            entries.remove(oldest.key);
        }
        node = new Node(key, value);
        entries.put(key, node);
        insertAtFront(node);
    }

    private void moveToFront(Node node) {
        unlink(node);
        insertAtFront(node);
    }

    private static void unlink(Node node) {
        node.previous.next = node.next;
        node.next.previous = node.previous;
    }

    private void insertAtFront(Node node) {
        node.previous = head;
        node.next = head.next;
        head.next.previous = node;
        head.next = node;
    }

    private static final class Node {
        private final int key;
        private int value;
        private Node previous;
        private Node next;

        private Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }
}
