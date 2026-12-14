package atlas.twopointers.adapters.triples;

public final class Arithmetic2367 {
    public int arithmeticTriplets(int[] nums, int diff) {
        int second = 0, third = 0, count = 0;
        for (int first = 0; first < nums.length; first++) {
            second = Math.max(second, first+1);
            while (second < nums.length && nums[second] < nums[first]+diff) second++;
            third = Math.max(third, second+1);
            while (third < nums.length && nums[third] < nums[first]+2*diff) third++;
            if (second < nums.length && third < nums.length
                    && nums[second] == nums[first]+diff && nums[third] == nums[first]+2*diff) count++;
        }
        return count;
    }
}
