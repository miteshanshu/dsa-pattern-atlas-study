/** Exact judge adapter for LeetCode 940. */
class Solution {
    public int distinctSubseqII(String s) {
        final int mod = 1_000_000_007;
        long[] ending = new long[26];
        long total = 0;
        for (int i = 0; i < s.length(); i++) {
            int letter = s.charAt(i) - 'a';
            long previous = ending[letter];
            ending[letter] = (total + 1) % mod;
            total = ((total - previous + ending[letter]) % mod + mod) % mod;
        }
        return (int) total;
    }
}
