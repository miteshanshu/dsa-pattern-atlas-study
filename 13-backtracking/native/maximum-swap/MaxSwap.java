/** Maximum Swap (LeetCode 670), standalone: take the rightmost copy of the largest better digit. */
public final class MaxSwap {
    public static int maximumSwap(int num) {
        char[] digits = Integer.toString(num).toCharArray();
        int[] lastSeen = new int[10];
        for (int index = 0; index < digits.length; index++) lastSeen[digits[index] - '0'] = index;
        for (int index = 0; index < digits.length; index++) {
            for (int digit = 9; digit > digits[index] - '0'; digit--) {
                if (lastSeen[digit] > index) {
                    char held = digits[index];
                    digits[index] = digits[lastSeen[digit]];
                    digits[lastSeen[digit]] = held;
                    return Integer.parseInt(new String(digits));
                }
            }
        }
        return num;
    }

    public static void main(String[] args) {
        System.out.println("2736 -> " + maximumSwap(2736));
        System.out.println("9973 -> " + maximumSwap(9973));
        System.out.println("98368 -> " + maximumSwap(98368));
    }
}
