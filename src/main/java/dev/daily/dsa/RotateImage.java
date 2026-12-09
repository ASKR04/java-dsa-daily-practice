package dev.daily.dsa;

import java.util.Objects;

/** Rotates a square matrix of independent rows clockwise in place. */
public final class RotateImage {
    private RotateImage() {
    }

    public static void rotate(int[][] image) {
        Objects.requireNonNull(image, "image must not be null");
        int size = image.length;
        for (int[] row : image) {
            if (row == null || row.length != size) {
                throw new IllegalArgumentException("image must be square");
            }
        }

        for (int row = 0; row < size; row++) {
            for (int column = row + 1; column < size; column++) {
                int value = image[row][column];
                image[row][column] = image[column][row];
                image[column][row] = value;
            }
        }

        for (int[] row : image) {
            for (int left = 0, right = size - 1; left < right; left++, right--) {
                int value = row[left];
                row[left] = row[right];
                row[right] = value;
            }
        }
    }
}
