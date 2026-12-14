package atlas.athp;

import java.util.PriorityQueue;

/** LeetCode 786. K-th Smallest Prime Fraction. */
public final class Q786 {

    private Q786() {
    }

    /**
     * The kth smallest fraction made of two places of the sorted array, the smaller place on top.
     *
     * <p>For a fixed top place the fractions grow as the bottom place moves left, so each top place
     * starts a sorted stream whose front is the fraction with the last place. A min heap keeps the
     * front of every stream, the smallest front is taken, and that stream moves one place left. The
     * fractions are compared by cross multiplication, so no division is needed.</p>
     */
    public static int[] kthSmallestPrimeFraction(int[] arr, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((one, other) -> {
            long left = (long) arr[one[0]] * arr[other[1]];
            long right = (long) arr[other[0]] * arr[one[1]];
            return Long.compare(left, right);
        });
        for (int top = 0; top + 1 < arr.length; top++) {
            heap.add(new int[] {top, arr.length - 1});
        }
        for (int taken = 1; taken < k; taken++) {
            int[] front = heap.poll();
            if (front[1] - 1 > front[0]) {
                heap.add(new int[] {front[0], front[1] - 1});
            }
        }
        int[] front = heap.poll();
        return new int[] {arr[front[0]], arr[front[1]]};
    }
}
