package atlas.hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
public final class TwoSum805 {
    public boolean splitArraySameAverage(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        if (nums.length<2) return false;
        if (nums.length>30) throw new IllegalArgumentException("at most 30 values");
        int n=nums.length, leftSize=n/2, rightSize=n-leftSize;
        long total=0;
        for (int x:nums) total+=x;
        long[] left = sums(nums,0,leftSize,n,total);
        long[] right = sums(nums,leftSize,rightSize,n,total);
        Map<Long,Integer> rightCounts = new HashMap<>();
        for (int mask=0;mask<right.length;mask++) {
            int bit=1<<Integer.bitCount(mask);
            rightCounts.merge(right[mask],bit,(a,b)->a|b);
        }
        for (int mask=0;mask<left.length;mask++) {
            int counts=rightCounts.getOrDefault(-left[mask],0);
            // The empty subset and the complete array are not valid sides.
            if (mask==0) counts &= ~1;
            if (mask==left.length-1) counts &= ~(1<<rightSize);
            if (counts!=0) return true;
        }
        return false;
    }
    private long[] sums(int[] nums,int start,int length,int n,long total) {
        long[] result=new long[1<<length];
        for (int mask=1;mask<result.length;mask++) {
            int bit=Integer.numberOfTrailingZeros(mask);
            result[mask]=result[mask&(mask-1)]+(long)n*nums[start+bit]-total;
        }
        return result;
    }
}
