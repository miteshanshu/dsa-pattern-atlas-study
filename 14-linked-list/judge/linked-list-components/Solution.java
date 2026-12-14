import java.util.HashSet;
import java.util.Set;

class Solution {
    public int numComponents(ListNode head, int[] nums) {
        Set<Integer> wanted = new HashSet<>();
        for (int value : nums) {
            wanted.add(value);
        }
        int components = 0;
        boolean inside = false;
        for (ListNode node = head; node != null; node = node.next) {
            boolean here = wanted.contains(node.val);
            if (here && !inside) {
                components++;
            }
            inside = here;
        }
        return components;
    }
}
