/** Permutation Difference between Two Strings (LeetCode 3146), standalone: total distance of each letter. */
public final class PermDiff {
    public static int permutationDifference(String s, String t) {
        int[] at = new int[26];
        for (int index = 0; index < t.length(); index++) at[t.charAt(index) - 'a'] = index;
        int total = 0;
        for (int index = 0; index < s.length(); index++) total += Math.abs(index - at[s.charAt(index) - 'a']);
        return total;
    }

    public static void main(String[] args) {
        System.out.println("abc/bac -> " + permutationDifference("abc", "bac"));
        System.out.println("abcd/badc -> " + permutationDifference("abcd", "badc"));
    }
}
