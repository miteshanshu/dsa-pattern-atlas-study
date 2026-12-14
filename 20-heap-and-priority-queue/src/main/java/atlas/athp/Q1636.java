package atlas.athp;

/** LeetCode 1636. Sort Array by Increasing Frequency. */
public final class Q1636 {

    private Q1636() {
    }

    /**
     * The values ordered by how often they appear, rarest first, and the larger value first when
     * two values appear equally often.
     *
     * <p>Only the distinct values need ordering, so they are collected once and sorted in place by
     * building a max heap over them and extracting it. Extracting the top to the end leaves the
     * values that rank lowest at the front, so the heap ranks a value as larger when it appears more
     * often, or equally often and has the smaller value: the frequent and the small values are taken
     * off first and end up at the back, and the array finishes rarest first with the larger value
     * ahead on a tie. Each value is then repeated as many times as it was counted.</p>
     */
    public static int[] frequencySort(int[] nums) {
        int[] counts = new int[201];
        for (int value : nums) {
            counts[value + 100]++;
        }
        int distinct = 0;
        for (int count : counts) {
            if (count > 0) {
                distinct++;
            }
        }
        int[] values = new int[distinct];
        int at = 0;
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0) {
                values[at++] = i - 100;
            }
        }
        for (int i = values.length / 2 - 1; i >= 0; i--) {
            siftDown(values, i, values.length, counts);
        }
        for (int end = values.length - 1; end > 0; end--) {
            int held = values[0];
            values[0] = values[end];
            values[end] = held;
            siftDown(values, 0, end, counts);
        }
        int[] answer = new int[nums.length];
        int out = 0;
        for (int value : values) {
            for (int repeat = counts[value + 100]; repeat > 0; repeat--) {
                answer[out++] = value;
            }
        }
        return answer;
    }

    private static void siftDown(int[] values, int index, int size, int[] counts) {
        int i = index;
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int largest = i;
            if (left < size && ranksAbove(values[left], values[largest], counts)) {
                largest = left;
            }
            if (right < size && ranksAbove(values[right], values[largest], counts)) {
                largest = right;
            }
            if (largest == i) {
                return;
            }
            int held = values[i];
            values[i] = values[largest];
            values[largest] = held;
            i = largest;
        }
    }

    private static boolean ranksAbove(int first, int second, int[] counts) {
        int firstCount = counts[first + 100];
        int secondCount = counts[second + 100];
        if (firstCount != secondCount) {
            return firstCount > secondCount;
        }
        return first < second;
    }
}
