package atlas.twopointers.adapters.forward;

public final class Remove27 {
    public int removeElement(int[] nums, int val) {
        int write = 0;
        for (int read = 0; read < nums.length; read++)
            if (nums[read] != val) nums[write++] = nums[read];
        return write;
    }
}
