package atlas.reduction;

/** Standalone solution: each letter becomes its position in the alphabet, the digits of all the positions are added to give the first transform, and each further transform is one recursive call that replaces the number with the sum of its digits and counts k down to 0. */
public final class ConvertedDigitSum {
    public int getLucky(String s, int k) {
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            int position = s.charAt(i) - 'a' + 1;
            total += position / 10 + position % 10;
        }
        return again(total, k - 1);
    }

    private int again(int n, int k) {
        if (k == 0) return n;
        return again(digitSum(n), k - 1);
    }

    private int digitSum(int n) {
        if (n == 0) return 0;
        return n % 10 + digitSum(n / 10);
    }
}
