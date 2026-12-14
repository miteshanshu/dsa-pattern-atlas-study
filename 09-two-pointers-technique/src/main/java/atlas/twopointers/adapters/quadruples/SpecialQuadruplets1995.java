package atlas.twopointers.adapters.quadruples;

public final class SpecialQuadruplets1995 {
    public int countQuadruplets(int[] nums) {
        // Original order matters. Sorting would change the permitted positions.
        int[] differences = new int[201];
        int answer = 0;
        for (int second = nums.length - 3; second >= 1; second--) {
            int third = second + 1;
            for (int fourth = third + 1; fourth < nums.length; fourth++)
                differences[nums[fourth] - nums[third] + 100]++;
            for (int first = 0; first < second; first++) {
                int sum = nums[first] + nums[second];
                if (sum <= 100) answer += differences[sum + 100];
            }
        }
        return answer;
    }
}
