package dev.daily.dsa;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Reads a rectangular matrix in clockwise spiral order. */
public final class SpiralMatrix {
    private SpiralMatrix() {
    }

    public static List<Integer> traverse(int[][] matrix) {
        Objects.requireNonNull(matrix, "matrix must not be null");
        int columns = matrix.length == 0 ? 0 : Objects.requireNonNull(matrix[0]).length;
        for (int[] row : matrix) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException("matrix must be rectangular");
            }
        }

        List<Integer> result = new ArrayList<>();
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = columns - 1;
        while (top <= bottom && left <= right) {
            for (int column = left; column <= right; column++) {
                result.add(matrix[top][column]);
            }
            top++;
            for (int row = top; row <= bottom; row++) {
                result.add(matrix[row][right]);
            }
            right--;

            if (top <= bottom) {
                for (int column = right; column >= left; column--) {
                    result.add(matrix[bottom][column]);
                }
                bottom--;
            }
            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    result.add(matrix[row][left]);
                }
                left++;
            }
        }
        return result;
    }
}
