/**
 * Longest Palindrome (LeetCode 409), standalone: every letter used an even number of times gives all
 * of its copies, and one odd letter gives one more in the middle.
 */
public final class LongestPal {
    private LongestPal() { }

    public static int length(String s) {
        int[] counts = new int[128];
        for (int i = 0; i < s.length(); i++) counts[s.charAt(i)]++;
        int total = 0;
        boolean odd = false;
        for (int count : counts) {
            total += count - (count % 2);
            if (count % 2 == 1) odd = true;
        }
        return total + (odd ? 1 : 0);
    }

    public static void main(String[] args) {
        System.out.println(length("abccccdd"));
    }
}
