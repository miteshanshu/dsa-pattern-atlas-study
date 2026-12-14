public final class ArrayNesting {
    public int arrayNesting(int[] nums) {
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
}
