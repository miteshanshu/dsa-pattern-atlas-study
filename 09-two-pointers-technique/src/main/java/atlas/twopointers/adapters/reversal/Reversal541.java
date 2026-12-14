package atlas.twopointers.adapters.reversal;

public class Reversal541 {
    public String reverseStr(String s, int k) {
        java.util.Objects.requireNonNull(s, "s");
        if (k <= 0) throw new IllegalArgumentException("k must be positive");
        char[] items = s.toCharArray();
        int from = 0;
        while (from < items.length) {
            int count = Math.min(k, items.length - from);
            for (int left = from, right = from + count - 1; left < right; left++, right--) {
                char saved = items[left];
                items[left] = items[right];
                items[right] = saved;
            }
            from += count;
            from += Math.min(k, items.length - from);
        }
        return new String(items);
    }
}
