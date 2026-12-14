package atlas.atreverse;

/** 91. Decode Ways: count the readings from an index, by recursion with a memo. */
public final class Q91 {
    public int numDecodings(String s) {
        Integer[] memo = new Integer[s.length() + 1];
        return count(s, 0, memo);
    }

    private int count(String s, int index, Integer[] memo) {
        if (index == s.length()) {
            return 1;
        }
        if (s.charAt(index) == '0') {
            return 0;
        }
        if (memo[index] != null) {
            return memo[index];
        }
        int total = count(s, index + 1, memo);
        if (index + 1 < s.length()) {
            int pair = (s.charAt(index) - '0') * 10 + (s.charAt(index + 1) - '0');
            if (pair >= 10 && pair <= 26) {
                total += count(s, index + 2, memo);
            }
        }
        memo[index] = total;
        return total;
    }
}
