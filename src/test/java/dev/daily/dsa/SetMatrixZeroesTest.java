package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SetMatrixZeroesTest {
    @Test
    void usesOnlyOriginalZeroesAndPreservesRowIdentity() {
        int[][] matrix = {{1, 2, 3}, {4, 0, 6}, {7, 8, 9}};
        int[] row = matrix[1];
        SetMatrixZeroes.apply(matrix);
        assertArrayEquals(new int[][] {{1, 0, 3}, {0, 0, 0}, {7, 0, 9}}, matrix);
        assertSame(row, matrix[1]);
    }

    @Test
    void distinguishesFirstRowAndFirstColumnMarkers() {
        assertZeroed(new int[][] {{1, 0, 3}, {4, 5, 6}},
                new int[][] {{0, 0, 0}, {4, 0, 6}});
        assertZeroed(new int[][] {{1, 2, 3}, {0, 5, 6}},
                new int[][] {{0, 2, 3}, {0, 0, 0}});
        assertZeroed(new int[][] {{0, 2, 3}, {4, 5, 6}},
                new int[][] {{0, 0, 0}, {0, 5, 6}});
    }

    @Test
    void handlesThinEmptyAndZeroFreeMatrices() {
        assertZeroed(new int[][] {{1, 0, 3}}, new int[][] {{0, 0, 0}});
        assertZeroed(new int[][] {{1}, {0}, {3}}, new int[][] {{0}, {0}, {0}});
        assertZeroed(new int[][] {{-1, 2}}, new int[][] {{-1, 2}});
        SetMatrixZeroes.apply(new int[0][]);
        SetMatrixZeroes.apply(new int[2][0]);
    }

    @Test
    void checksShapeBeforeMutatingTheMatrix() {
        int[][] matrix = {{0, 1}, {2}};
        assertThrows(IllegalArgumentException.class, () -> SetMatrixZeroes.apply(matrix));
        assertArrayEquals(new int[][] {{0, 1}, {2}}, matrix);
        assertThrows(IllegalArgumentException.class, () -> SetMatrixZeroes.apply(new int[][] {null}));
        assertThrows(NullPointerException.class, () -> SetMatrixZeroes.apply(null));
    }

    private static void assertZeroed(int[][] matrix, int[][] expected) {
        SetMatrixZeroes.apply(matrix);
        assertArrayEquals(expected, matrix);
    }
}
