package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class WordSearchIITest {
    @Test
    void findsWordsAlongDifferentPathsWithoutChangingTheBoard() {
        char[][] board = {"oaan".toCharArray(), "etae".toCharArray(),
                "ihkr".toCharArray(), "iflv".toCharArray()};
        assertEquals(List.of("oath", "eat"),
                WordSearchII.findWords(board, List.of("oath", "pea", "eat", "rain")));
        assertArrayEquals(new char[][] {"oaan".toCharArray(), "etae".toCharArray(),
                "ihkr".toCharArray(), "iflv".toCharArray()}, board);
    }

    @Test
    void reportsPrefixesAndDuplicateWordsOnlyOnce() {
        char[][] board = {{'a', 'a'}, {'a', 'a'}};
        assertEquals(List.of("a", "aa", "aaaa"),
                WordSearchII.findWords(board, List.of("aa", "aaaa", "aa", "a", "aaaaa")));
    }

    @Test
    void disallowsDiagonalMovesAndCellReuse() {
        char[][] board = {{'a', 'b'}, {'c', 'd'}};
        assertEquals(List.of("abd"), WordSearchII.findWords(board, List.of("ad", "aba", "abd")));
    }

    @Test
    void handlesEmptyInputsAndRejectsInvalidOnes() {
        assertEquals(List.of(), WordSearchII.findWords(new char[0][], List.of("a")));
        assertEquals(List.of(), WordSearchII.findWords(new char[][] {{'a'}}, List.of()));
        assertThrows(IllegalArgumentException.class,
                () -> WordSearchII.findWords(new char[][] {{'a'}, {}}, List.of("a")));
        assertThrows(IllegalArgumentException.class,
                () -> WordSearchII.findWords(new char[][] {{'a'}}, List.of("A")));
    }
}
