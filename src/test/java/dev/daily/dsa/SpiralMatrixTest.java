package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpiralMatrixTest {
    @Test
    void visitsACompleteRingThenAnInnerRow() {
        int[][] matrix = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        assertEquals(List.of(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7),
                SpiralMatrix.traverse(matrix));
        assertArrayEquals(new int[][] {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}},
                matrix);
    }

    @Test
    void avoidsDuplicatesInThinMatrices() {
        assertEquals(List.of(1, 2, 3), SpiralMatrix.traverse(new int[][] {{1, 2, 3}}));
        assertEquals(List.of(1, 2, 3), SpiralMatrix.traverse(new int[][] {{1}, {2}, {3}}));
        assertEquals(List.of(1, 2, 3, 6, 9, 12, 11, 10, 7, 4, 5, 8),
                SpiralMatrix.traverse(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}, {10, 11, 12}}));
        assertEquals(List.of(42), SpiralMatrix.traverse(new int[][] {{42}}));
    }

    @Test
    void handlesEmptyAndRejectsRaggedMatrices() {
        assertEquals(List.of(), SpiralMatrix.traverse(new int[0][]));
        assertEquals(List.of(), SpiralMatrix.traverse(new int[2][0]));
        assertThrows(IllegalArgumentException.class,
                () -> SpiralMatrix.traverse(new int[][] {{1, 2}, {3}}));
        assertThrows(NullPointerException.class, () -> SpiralMatrix.traverse(null));
    }
}
