import java.util.ArrayList;
import java.util.List;
class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        int less=0,equal=0;
        for(int value:nums){if(value<target)less++;else if(value==target)equal++;}
        List<Integer> answer=new ArrayList<>();
        for(int i=less;i<less+equal;i++)answer.add(i);
        return answer;
    }
}
