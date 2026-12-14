/** Beautiful Arrangement II (LeetCode 667), standalone: a zigzag over 1..k+1 gives k gap sizes. */
public final class ArrangementDiff {
    public static int[] constructArray(int n, int k) {
        int[] out = new int[n];
        int smallest = 1;
        int largest = k + 1;
        for (int slot = 0; slot <= k; slot++) {
            out[slot] = slot % 2 == 0 ? smallest++ : largest--;
        }
        for (int slot = k + 1; slot < n; slot++) {
            out[slot] = slot + 1;
        }
        return out;
    }

    /** How many different gap sizes the arrangement shows. */
    public static int gapSizes(int[] arrangement) {
        boolean[] present = new boolean[arrangement.length + 1];
        int distinct = 0;
        for (int slot = 1; slot < arrangement.length; slot++) {
            int gap = Math.abs(arrangement[slot] - arrangement[slot - 1]);
            if (!present[gap]) {
                present[gap] = true;
                distinct++;
            }
        }
        return distinct;
    }

    /** True when the arrangement holds 1..n once each. */
    public static boolean isArrangementOfOneToN(int[] arrangement) {
        boolean[] seen = new boolean[arrangement.length + 1];
        for (int value : arrangement) {
            if (value < 1 || value > arrangement.length || seen[value]) return false;
            seen[value] = true;
        }
        return true;
    }

    public static void main(String[] args) {
        int[] answer = constructArray(3, 2);
        System.out.println("n=3 k=2 -> " + java.util.Arrays.toString(answer)
                + " gaps " + gapSizes(answer) + " arrangement " + isArrangementOfOneToN(answer));
    }
}
