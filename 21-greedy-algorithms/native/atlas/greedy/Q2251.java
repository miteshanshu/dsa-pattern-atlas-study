package atlas.greedy;

import java.util.Arrays;

/** LeetCode 2251. Number of Flowers in Full Bloom. */
public final class Q2251 {

    private Q2251() {
    }

    /**
     * Returns, for every person, how many flowers are in bloom at the time they arrive.
     *
     * @param flowers the first and the last instant of every flower's bloom, both included
     * @param people the instant each person arrives
     * @return one count per person, in the order the people were given
     */
    public static int[] fullBloomFlowers(int[][] flowers, int[] people) {
        int[] starts = new int[flowers.length];
        int[] ends = new int[flowers.length];
        for (int i = 0; i < flowers.length; i++) {
            starts[i] = flowers[i][0];
            ends[i] = flowers[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        int[] answer = new int[people.length];
        for (int i = 0; i < people.length; i++) {
            answer[i] = countAtMost(starts, people[i]) - countBefore(ends, people[i]);
        }
        return answer;
    }

    /** How many entries are at most the given time. */
    private static int countAtMost(int[] sorted, int time) {
        int low = 0;
        int high = sorted.length;
        while (low < high) {
            int middle = (low + high) >>> 1;
            if (sorted[middle] <= time) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }

    /** How many entries are strictly before the given time. */
    private static int countBefore(int[] sorted, int time) {
        int low = 0;
        int high = sorted.length;
        while (low < high) {
            int middle = (low + high) >>> 1;
            if (sorted[middle] < time) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }
}
