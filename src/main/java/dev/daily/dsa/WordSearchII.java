package dev.daily.dsa;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Finds dictionary words on a board using orthogonal, non-repeating steps. */
public final class WordSearchII {
    private WordSearchII() {
    }

    public static List<String> findWords(char[][] board, List<String> words) {
        Objects.requireNonNull(board, "board must not be null");
        Objects.requireNonNull(words, "words must not be null");

        int columns = board.length == 0 ? 0 : Objects.requireNonNull(board[0]).length;
        for (char[] row : board) {
            if (Objects.requireNonNull(row).length != columns) {
                throw new IllegalArgumentException("board must be rectangular");
            }
            for (char letter : row) {
                letterIndex(letter);
            }
        }

        Node root = new Node();
        for (String word : words) {
            if (Objects.requireNonNull(word).isEmpty()) {
                throw new IllegalArgumentException("words must not be empty");
            }
            Node node = root;
            for (int index = 0; index < word.length(); index++) {
                int letter = letterIndex(word.charAt(index));
                if (node.children[letter] == null) {
                    node.children[letter] = new Node();
                }
                node = node.children[letter];
            }
            node.word = word;
        }

        List<String> found = new ArrayList<>();
        boolean[][] visited = new boolean[board.length][columns];
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < columns; column++) {
                search(board, visited, row, column, root, found);
            }
        }
        return found;
    }

    private static void search(char[][] board, boolean[][] visited, int row, int column,
            Node prefix, List<String> found) {
        if (row < 0 || row >= board.length || column < 0 || column >= board[row].length
                || visited[row][column]) {
            return;
        }
        Node next = prefix.children[board[row][column] - 'a'];
        if (next == null) {
            return;
        }
        if (next.word != null) {
            found.add(next.word);
            next.word = null;
        }

        visited[row][column] = true;
        search(board, visited, row - 1, column, next, found);
        search(board, visited, row + 1, column, next, found);
        search(board, visited, row, column - 1, next, found);
        search(board, visited, row, column + 1, next, found);
        visited[row][column] = false;
    }

    private static int letterIndex(char letter) {
        if (letter < 'a' || letter > 'z') {
            throw new IllegalArgumentException("only letters a through z are allowed");
        }
        return letter - 'a';
    }

    private static final class Node {
        private final Node[] children = new Node[26];
        private String word;
    }
}
