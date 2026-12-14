package atlas.sorting.nativeadapters;

import java.util.Arrays;

public class WaveCandy135 {
    public int candy(int[] ratings) {
        int[] needed = new int[ratings.length];
        Arrays.fill(needed, 1);
        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > ratings[i - 1]) needed[i] = needed[i - 1] + 1;
        }
        for (int i = ratings.length - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) needed[i] = Math.max(needed[i], needed[i + 1] + 1);
        }
        int total = 0;
        for (int count : needed) total += count;
        return total;
    }
}
