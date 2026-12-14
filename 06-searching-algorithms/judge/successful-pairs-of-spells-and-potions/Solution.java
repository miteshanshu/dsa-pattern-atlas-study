import java.util.Arrays;

class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int[] sorted = potions.clone();
        Arrays.sort(sorted);
        int[] result = new int[spells.length];
        for (int i = 0; i < spells.length; i++) {
            int low = 0, high = sorted.length;
            while (low < high) {
                int middle = low + (high - low) / 2;
                if ((long) spells[i] * sorted[middle] >= success) high = middle;
                else low = middle + 1;
            }
            result[i] = sorted.length - low;
        }
        return result;
    }
}
