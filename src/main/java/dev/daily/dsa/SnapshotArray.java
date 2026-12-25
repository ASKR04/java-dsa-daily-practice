package dev.daily.dsa;

import java.util.ArrayList;
import java.util.List;

/** Stores point updates and supports reads from previously saved versions. */
public final class SnapshotArray {
    private record Change(int snapshotId, int value) {}

    private final List<List<Change>> histories;
    private int nextId;

    public SnapshotArray(int length) {
        if (length < 0) {
            throw new IllegalArgumentException("length must be nonnegative");
        }
        histories = new ArrayList<>(length);
        for (int index = 0; index < length; index++) {
            histories.add(new ArrayList<>());
        }
    }

    public void set(int index, int value) {
        List<Change> history = histories.get(index);
        int last = history.size() - 1;
        Change change = new Change(nextId, value);
        if (last >= 0 && history.get(last).snapshotId() == nextId) {
            history.set(last, change);
        } else {
            history.add(change);
        }
    }

    public int snap() {
        int savedId = nextId;
        nextId = Math.incrementExact(nextId);
        return savedId;
    }

    public int get(int index, int snapshotId) {
        List<Change> history = histories.get(index);
        if (snapshotId < 0 || snapshotId >= nextId) {
            throw new IndexOutOfBoundsException("snapshot has not been saved");
        }

        // Find the first change strictly after the requested snapshot.
        int low = 0;
        int high = history.size();
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (history.get(middle).snapshotId() <= snapshotId) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low == 0 ? 0 : history.get(low - 1).value();
    }
}
