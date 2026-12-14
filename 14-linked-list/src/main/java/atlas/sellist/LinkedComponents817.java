package atlas.sellist;

import java.util.HashSet;
import java.util.Set;

public final class LinkedComponents817 {
    private LinkedComponents817() {
    }

    public static int numComponents(SelNode head, int[] nums) {
        Set<Integer> wanted = new HashSet<>();
        for (int value : nums) wanted.add(value);
        int components = 0;
        boolean inside = false;
        for (SelNode node = head; node != null; node = node.next) {
            if (wanted.contains(node.value)) {
                if (!inside) components++;
                inside = true;
            } else {
                inside = false;
            }
        }
        return components;
    }
}
