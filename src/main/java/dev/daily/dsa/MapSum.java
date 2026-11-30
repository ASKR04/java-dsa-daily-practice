package dev.daily.dsa;

import java.util.Objects;

/** Maps lowercase keys to values and sums the values under a prefix. */
public final class MapSum {
    private final Node root = new Node();

    public void insert(String key, int value) {
        validate(key);

        Node node = root;
        for (int index = 0; index < key.length(); index++) {
            int letter = key.charAt(index) - 'a';
            if (node.children[letter] == null) {
                node.children[letter] = new Node();
            }
            node = node.children[letter];
        }

        long delta = (long) value - node.value;
        node.value = value;

        node = root;
        node.total += delta;
        for (int index = 0; index < key.length(); index++) {
            node = node.children[key.charAt(index) - 'a'];
            node.total += delta;
        }
    }

    public long sum(String prefix) {
        validate(prefix);
        Node node = root;
        for (int index = 0; index < prefix.length(); index++) {
            node = node.children[prefix.charAt(index) - 'a'];
            if (node == null) {
                return 0;
            }
        }
        return node.total;
    }

    private static void validate(String text) {
        Objects.requireNonNull(text, "text must not be null");
        for (int index = 0; index < text.length(); index++) {
            char letter = text.charAt(index);
            if (letter < 'a' || letter > 'z') {
                throw new IllegalArgumentException("text must contain only letters a through z");
            }
        }
    }

    private static final class Node {
        private final Node[] children = new Node[26];
        private int value;
        private long total;
    }
}
