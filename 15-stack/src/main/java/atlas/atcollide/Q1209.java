package atlas.atcollide;

/** 1209: remove every run of k equal letters, repeating until none is left. */
public final class Q1209 {
    private Q1209() {
    }

    public static String removeDuplicates(String s, int k) {
        StringBuilder kept = new StringBuilder();
        int[] run = new int[s.length()];
        int size = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            kept.append(c);
            run[size] = size > 0 && kept.charAt(size - 1) == c ? run[size - 1] + 1 : 1;
            size++;
            if (run[size - 1] == k) {
                kept.setLength(size - k);
                size -= k;
            }
        }
        return kept.toString();
    }
}
