package atlas.twopointers.adapters.reversal;

public class Words151 {
    public String reverseWords(String s) {
        java.util.Objects.requireNonNull(s, "s");
        char[] items = s.toCharArray();
        reverse(items, 0, items.length);
        int read = 0;
        int write = 0;
        while (read < items.length) {
            while (read < items.length && items[read] == ' ') read++;
            if (read == items.length) break;
            int start = read;
            while (read < items.length && items[read] != ' ') read++;
            reverse(items, start, read);
            if (write != 0) items[write++] = ' ';
            for (int at = start; at < read; at++) items[write++] = items[at];
        }
        return new String(items, 0, write);
    }

    private void reverse(char[] items, int from, int to) {
        for (int left = from, right = to - 1; left < right; left++, right--) {
            char saved = items[left];
            items[left] = items[right];
            items[right] = saved;
        }
    }
}
