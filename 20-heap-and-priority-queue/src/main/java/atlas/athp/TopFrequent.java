package atlas.athp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Finds the k most frequent values of an array in two ways: by keeping a bounded heap of the counts,
 * and by dropping every count into a bucket and reading the buckets from the top.
 *
 * <p>Both readings start with the same pass, which turns the array into a map from value to count,
 * because the counts are what the question is about and the order of the values is not. After that
 * the two readings differ in where the ordering happens: the heap orders the counts as it goes and
 * holds only k of them, while the buckets order nothing and place each value at the index of its own
 * count.</p>
 */
public final class TopFrequent {

    private TopFrequent() {
    }

    /** The answer together with what the reading counted. */
    public static final class Run {

        private final int[] values;
        private final int comparisons;
        private final int moves;

        Run(int[] values, int comparisons, int moves) {
            this.values = values;
            this.comparisons = comparisons;
            this.moves = moves;
        }

        /** The k values, most frequent first and the smaller value first on a tie. */
        public int[] values() {
            return values.clone();
        }

        /** How many comparisons the reading made after counting. */
        public int comparisons() {
            return comparisons;
        }

        /** How many values the reading moved or placed after counting. */
        public int moves() {
            return moves;
        }
    }

    /** The k most frequent values, found with a min heap of size k over the counts. */
    public static Run byHeap(int[] values, int k) {
        check(values, k);
        Map<Integer, Integer> counts = count(values);
        int[] heapValue = new int[k];
        int[] heapCount = new int[k];
        int size = 0;
        int comparisons = 0;
        int moves = 0;
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            int value = entry.getKey();
            int count = entry.getValue();
            if (size < k) {
                heapValue[size] = value;
                heapCount[size] = count;
                size++;
                moves++;
                int i = size - 1;
                while (i > 0) {
                    int parent = (i - 1) / 2;
                    comparisons++;
                    if (!weaker(heapValue[i], heapCount[i], heapValue[parent], heapCount[parent])) {
                        break;
                    }
                    swap(heapValue, heapCount, i, parent);
                    moves++;
                    i = parent;
                }
            } else {
                comparisons++;
                if (!weaker(heapValue[0], heapCount[0], value, count)) {
                    continue;
                }
                heapValue[0] = value;
                heapCount[0] = count;
                moves++;
                int i = 0;
                while (true) {
                    int left = 2 * i + 1;
                    int right = left + 1;
                    int smallest = i;
                    if (left < size) {
                        comparisons++;
                        if (weaker(heapValue[left], heapCount[left], heapValue[smallest], heapCount[smallest])) {
                            smallest = left;
                        }
                    }
                    if (right < size) {
                        comparisons++;
                        if (weaker(heapValue[right], heapCount[right], heapValue[smallest], heapCount[smallest])) {
                            smallest = right;
                        }
                    }
                    if (smallest == i) {
                        break;
                    }
                    swap(heapValue, heapCount, i, smallest);
                    moves++;
                    i = smallest;
                }
            }
        }
        int[] answer = new int[k];
        for (int taken = k - 1; taken >= 0; taken--) {
            answer[taken] = heapValue[0];
            int last = size - 1;
            heapValue[0] = heapValue[last];
            heapCount[0] = heapCount[last];
            size--;
            moves++;
            int i = 0;
            while (true) {
                int left = 2 * i + 1;
                int right = left + 1;
                int smallest = i;
                if (left < size) {
                    comparisons++;
                    if (weaker(heapValue[left], heapCount[left], heapValue[smallest], heapCount[smallest])) {
                        smallest = left;
                    }
                }
                if (right < size) {
                    comparisons++;
                    if (weaker(heapValue[right], heapCount[right], heapValue[smallest], heapCount[smallest])) {
                        smallest = right;
                    }
                }
                if (smallest == i) {
                    break;
                }
                swap(heapValue, heapCount, i, smallest);
                moves++;
                i = smallest;
            }
        }
        return new Run(answer, comparisons, moves);
    }

    /** The k most frequent values, found by placing each value in the bucket of its own count. */
    public static Run byBuckets(int[] values, int k) {
        check(values, k);
        Map<Integer, Integer> counts = count(values);
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i <= values.length; i++) {
            buckets.add(new ArrayList<>());
        }
        int moves = 0;
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            buckets.get(entry.getValue()).add(entry.getKey());
            moves++;
        }
        List<Integer> chosen = new ArrayList<>();
        for (int frequency = buckets.size() - 1; frequency >= 1 && chosen.size() < k; frequency--) {
            List<Integer> bucket = buckets.get(frequency);
            bucket.sort((x, y) -> Integer.compare(x, y));
            for (int value : bucket) {
                if (chosen.size() == k) {
                    break;
                }
                chosen.add(value);
                moves++;
            }
        }
        int[] answer = new int[k];
        for (int i = 0; i < k; i++) {
            answer[i] = chosen.get(i);
        }
        return new Run(answer, 0, moves);
    }

    private static boolean weaker(int firstValue, int firstCount, int secondValue, int secondCount) {
        if (firstCount != secondCount) {
            return firstCount < secondCount;
        }
        return firstValue > secondValue;
    }

    private static void swap(int[] value, int[] count, int i, int j) {
        int heldValue = value[i];
        value[i] = value[j];
        value[j] = heldValue;
        int heldCount = count[i];
        count[i] = count[j];
        count[j] = heldCount;
    }

    private static Map<Integer, Integer> count(int[] values) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : values) {
            counts.merge(value, 1, Integer::sum);
        }
        return counts;
    }

    private static void check(int[] values, int k) {
        if (values.length == 0) {
            throw new IllegalArgumentException("an empty array has no frequent values");
        }
        int distinct = (int) java.util.Arrays.stream(values).distinct().count();
        if (k < 1 || k > distinct) {
            throw new IllegalArgumentException("k must be between one and the number of distinct values");
        }
    }
}
