package atlas.addtwo;

/** LeetCode 66. Plus One: the carry that walks left through the nines. */
public final class PlusOne66 {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] wider = new int[digits.length + 1];
        wider[0] = 1;
        return wider;
    }
}
