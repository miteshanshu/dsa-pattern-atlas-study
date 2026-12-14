package atlas.cyc;

public final class ArrayNesting565 {
    private ArrayNesting565() {
    }

    public static int maxLength(int[] nums) {
        boolean[] seen = new boolean[nums.length];
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            if (seen[i]) continue;
            int length = 0;
            int at = i;
            while (!seen[at]) {
                seen[at] = true;
                at = nums[at];
                length++;
            }
            if (length > best) best = length;
        }
        return best;
    }

    public static int cycleLengthFrom(int[] nums, int start) {
        int at = start;
        int length = 0;
        while (true) {
            at = nums[at];
            length++;
            if (at == start) return length;
        }
    }
}
