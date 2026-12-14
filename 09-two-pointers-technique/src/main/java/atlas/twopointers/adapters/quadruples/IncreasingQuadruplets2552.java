package atlas.twopointers.adapters.quadruples;

public final class IncreasingQuadruplets2552 {
    public long countQuadruplets(int[] nums) {
        // triples[middle] counts completed i,middle,k states waiting for a later l.
        long[] triples = new long[nums.length];
        long answer = 0;
        for (int last = 0; last < nums.length; last++) {
            long smallerBefore = 0;
            for (int middle = 0; middle < last; middle++) {
                if (nums[middle] < nums[last]) {
                    answer += triples[middle];
                    smallerBefore++;
                } else if (nums[middle] > nums[last]) {
                    // last is now k, not l. Earlier indices with smaller values supply i.
                    triples[middle] += smallerBefore;
                }
            }
        }
        return answer;
    }
}
