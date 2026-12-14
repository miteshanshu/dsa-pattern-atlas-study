package atlas.hashing;

import java.util.Objects;
public final class TwoSum167 {
    public int[] twoSum(int[] numbers, int target) {
        Objects.requireNonNull(numbers, "numbers");
        int left=0,right=numbers.length-1;
        while (left<right) {
            long sum = (long)numbers[left]+numbers[right];
            if (sum<target) left++;
            else if (sum>target) right--;
            else return new int[]{left+1,right+1};
        }
        throw new IllegalArgumentException("no pair in sorted input");
    }
}
