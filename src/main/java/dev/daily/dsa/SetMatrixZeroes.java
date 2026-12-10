package dev.daily.dsa;

import java.util.Arrays;
import java.util.Objects;

/** Zeroes rows and columns containing an original zero. */
public final class SetMatrixZeroes {
    private SetMatrixZeroes() {
    }

    public static void apply(int[][] matrix) {
        Objects.requireNonNull(matrix, "matrix must not be null");
        if (matrix.length == 0) {
            return;
        }
        if (matrix[0] == null) {
            throw new IllegalArgumentException("matrix must be rectangular");
        }
        int columns = matrix[0].length;
        for (int[] row : matrix) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException("matrix must be rectangular");
            }
        }
        if (columns == 0) {
            return;
        }

        boolean zeroFirstRow = false;
        for (int value : matrix[0]) {
            zeroFirstRow |= value == 0;
        }
        boolean zeroFirstColumn = false;
        for (int[] row : matrix) {
            zeroFirstColumn |= row[0] == 0;
        }

        for (int row = 1; row < matrix.length; row++) {
            for (int column = 1; column < columns; column++) {
                if (matrix[row][column] == 0) {
                    matrix[row][0] = 0;
                    matrix[0][column] = 0;
                }
            }
        }
        for (int row = 1; row < matrix.length; row++) {
            for (int column = 1; column < columns; column++) {
                if (matrix[row][0] == 0 || matrix[0][column] == 0) {
                    matrix[row][column] = 0;
                }
            }
        }

        if (zeroFirstRow) {
            Arrays.fill(matrix[0], 0);
        }
        if (zeroFirstColumn) {
            for (int[] row : matrix) {
                row[0] = 0;
            }
        }
    }
}
