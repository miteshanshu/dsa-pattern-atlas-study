package atlas.permutations;

import java.util.Arrays;

/** Standalone solution: sort the numbers, then one call places the next number with a used array. A number is refused when it equals the one before it and that one is not used, and when its sum with the number just placed is not a perfect square. A full path counts one. */
public final class SquarefulArrays {
    public int numSquarefulPerms(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        return count(a, new boolean[a.length], 0, 0, new int[1]);
    }

    /** The calls made for these numbers, counted by running the search. */
    public int calls(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int[] calls = new int[1];
        count(a, new boolean[a.length], 0, 0, calls);
        return calls[0];
    }

    private int count(int[] a, boolean[] used, long last, int placed, int[] calls) {
        calls[0]++;
        if (placed == a.length) return 1;
        int total = 0;
        for (int i = 0; i < a.length; i++) {
            if (used[i]) continue;
            if (i > 0 && a[i] == a[i - 1] && !used[i - 1]) continue;
            if (placed > 0 && !square(last + a[i])) continue;
            used[i] = true;
            total += count(a, used, a[i], placed + 1, calls);
            used[i] = false;
        }
        return total;
    }

    private static boolean square(long s) {
        long r = (long) Math.sqrt((double) s);
        while (r * r > s) r--;
        while ((r + 1) * (r + 1) <= s) r++;
        return r * r == s;
    }
}
