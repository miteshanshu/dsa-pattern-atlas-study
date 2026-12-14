import java.util.PriorityQueue;

class Solution {
    public void nearlySorted(int[] arr, int k) {
        PriorityQueue<Integer> candidates = new PriorityQueue<>();
        int width = Math.min(arr.length, k + 1);
        for (int i = 0; i < width; i++) candidates.offer(arr[i]);
        int read = width;
        for (int write = 0; write < arr.length; write++) {
            arr[write] = candidates.remove();
            if (read < arr.length) candidates.offer(arr[read++]);
        }
    }
}
