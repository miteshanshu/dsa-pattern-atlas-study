package atlas.athp;

import java.util.Arrays;

/** LeetCode 2099. Find Subsequence of Length K With the Largest Sum. */
public final class Q2099 {

    private Q2099() {
    }

    /**
     * A subsequence of length k with the largest possible sum, in the order the values appear.
     *
     * <p>The sum of a subsequence is the sum of the values chosen, so the answer always takes the k
     * largest values and nothing else. A min heap of size k keeps those values together with where
     * they came from, and the places are then sorted so the answer keeps the original order.</p>
     */
    public static int[] maxSubsequence(int[] nums, int k) {
        int[] heapValue = new int[k];
        int[] heapIndex = new int[k];
        int size = 0;
        for (int i = 0; i < nums.length; i++) {
            if (size < k) {
                heapValue[size] = nums[i];
                heapIndex[size] = i;
                size++;
                siftUp(heapValue, heapIndex, size);
            } else if (nums[i] > heapValue[0]) {
                heapValue[0] = nums[i];
                heapIndex[0] = i;
                siftDown(heapValue, heapIndex, size);
            }
        }
        int[] order = Arrays.copyOf(heapIndex, k);
        Arrays.sort(order);
        int[] answer = new int[k];
        for (int i = 0; i < k; i++) {
            answer[i] = nums[order[i]];
        }
        return answer;
    }

    private static void siftUp(int[] value, int[] index, int size) {
        int i = size - 1;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (value[parent] <= value[i]) {
                break;
            }
            int heldValue = value[parent];
            value[parent] = value[i];
            value[i] = heldValue;
            int heldIndex = index[parent];
            index[parent] = index[i];
            index[i] = heldIndex;
            i = parent;
        }
    }

    private static void siftDown(int[] value, int[] index, int size) {
        int i = 0;
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int smallest = i;
            if (left < size && value[left] < value[smallest]) {
                smallest = left;
            }
            if (right < size && value[right] < value[smallest]) {
                smallest = right;
            }
            if (smallest == i) {
                return;
            }
            int heldValue = value[i];
            value[i] = value[smallest];
            value[smallest] = heldValue;
            int heldIndex = index[i];
            index[i] = index[smallest];
            index[smallest] = heldIndex;
            i = smallest;
        }
    }
}
