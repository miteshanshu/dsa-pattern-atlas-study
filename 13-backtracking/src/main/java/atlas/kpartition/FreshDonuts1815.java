package atlas.kpartition;

import java.util.HashMap;

/**
 * Problem 1815: the most groups that find the counter empty when they arrive, with batches of batchSize and one
 * donut per customer. Groups are bucketed by remainder: a group whose size is a multiple of batchSize is always
 * happy, two groups whose remainders add to batchSize make one happy group between them, and the rest are searched
 * by trying one group of each remaining remainder at a time and remembering the state.
 */
public final class FreshDonuts1815 {
    private int batchSize;
    private int[] counts;
    private HashMap<Long, Integer> memo;

    public int maxHappyGroups(int batchSize, int[] groups) {
        this.batchSize = batchSize;
        counts = new int[batchSize];
        for (int size : groups) {
            counts[size % batchSize]++;
        }
        int happy = counts[0];
        for (int i = 1; i * 2 < batchSize; i++) {
            int pairs = Math.min(counts[i], counts[batchSize - i]);
            happy += pairs;
            counts[i] -= pairs;
            counts[batchSize - i] -= pairs;
        }
        if (batchSize % 2 == 0) {
            happy += counts[batchSize / 2] / 2;
            counts[batchSize / 2] %= 2;
        }
        memo = new HashMap<>();
        return happy + best(0);
    }

    private int best(int remainder) {
        long key = encode() * 16L + remainder;
        Integer cached = memo.get(key);
        if (cached != null) {
            return cached;
        }
        int top = 0;
        for (int i = 1; i < batchSize; i++) {
            if (counts[i] == 0) {
                continue;
            }
            counts[i]--;
            int gain = (remainder == 0 ? 1 : 0) + best((remainder + i) % batchSize);
            counts[i]++;
            if (gain > top) {
                top = gain;
            }
        }
        memo.put(key, top);
        return top;
    }

    private long encode() {
        long key = 0L;
        for (int i = 0; i < batchSize; i++) {
            key = key * 31L + counts[i];
        }
        return key;
    }
}
