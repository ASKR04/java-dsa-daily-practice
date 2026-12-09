package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class RotateImageTest {
    @Test
    void rotatesClockwiseWithoutReplacingRows() {
        int[][] image = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] rows = image.clone();

        RotateImage.rotate(image);

        assertArrayEquals(new int[][] {{7, 4, 1}, {8, 5, 2}, {9, 6, 3}}, image);
        for (int index = 0; index < rows.length; index++) {
            assertSame(rows[index], image[index]);
        }
    }

    @Test
    void handlesEvenDimensionsAndFourTurnsRestoreTheOriginal() {
        int[][] image = {{-1, 2}, {3, 0}};
        RotateImage.rotate(image);
        assertArrayEquals(new int[][] {{3, -1}, {0, 2}}, image);
        for (int turn = 0; turn < 3; turn++) {
            RotateImage.rotate(image);
        }
        assertArrayEquals(new int[][] {{-1, 2}, {3, 0}}, image);
    }

    @Test
    void handlesEmptyAndSingletonMatrices() {
        RotateImage.rotate(new int[0][]);
        int[][] image = {{42}};
        RotateImage.rotate(image);
        assertArrayEquals(new int[] {42}, image[0]);
    }

    @Test
    void rejectsInvalidShapeBeforeChangingAnyValues() {
        int[][] image = {{1, 2}, {3}};
        assertThrows(IllegalArgumentException.class, () -> RotateImage.rotate(image));
        assertArrayEquals(new int[][] {{1, 2}, {3}}, image);
        assertThrows(IllegalArgumentException.class, () -> RotateImage.rotate(new int[][] {null}));
        assertThrows(NullPointerException.class, () -> RotateImage.rotate(null));
    }
}
