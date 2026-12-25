package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SnapshotArrayTest {
    @Test
    void keepsOnlyTheLastWriteBeforeEachSnapshot() {
        SnapshotArray array = new SnapshotArray(2);
        array.set(0, 5);
        array.set(0, 8);
        assertEquals(0, array.snap());
        array.set(0, -1);
        assertEquals(8, array.get(0, 0));
        assertEquals(0, array.get(1, 0));
        assertEquals(1, array.snap());
        assertEquals(-1, array.get(0, 1));
    }

    @Test
    void carriesValuesAcrossUnchangedSnapshotsAndSupportsResetToZero() {
        SnapshotArray array = new SnapshotArray(1);
        array.snap();
        array.set(0, 9);
        array.snap();
        array.snap();
        array.set(0, 0);
        array.snap();
        assertEquals(0, array.get(0, 0));
        assertEquals(9, array.get(0, 2));
        assertEquals(0, array.get(0, 3));
    }

    @Test
    void rejectsInvalidLengthsIndicesAndUnsavedIds() {
        assertThrows(IllegalArgumentException.class, () -> new SnapshotArray(-1));
        SnapshotArray array = new SnapshotArray(1);
        assertThrows(IndexOutOfBoundsException.class, () -> array.get(0, 0));
        array.snap();
        assertThrows(IndexOutOfBoundsException.class, () -> array.get(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> array.get(0, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> array.set(1, 7));
        assertThrows(IndexOutOfBoundsException.class, () -> array.get(-1, 0));
    }

    @Test
    void matchesFullCopiesUnderMixedOperations() {
        Random random = new Random(147);
        int[] current = new int[12];
        SnapshotArray array = new SnapshotArray(current.length);
        List<int[]> saved = new ArrayList<>();
        for (int step = 0; step < 1_000; step++) {
            int index = random.nextInt(current.length);
            if (random.nextBoolean()) {
                current[index] = random.nextInt();
                array.set(index, current[index]);
            } else {
                assertEquals(saved.size(), array.snap());
                saved.add(current.clone());
            }
            if (!saved.isEmpty()) {
                int id = random.nextInt(saved.size());
                assertEquals(saved.get(id)[index], array.get(index, id));
            }
        }
    }
}
