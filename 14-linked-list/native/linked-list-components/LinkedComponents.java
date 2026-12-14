import java.util.HashSet;
import java.util.Set;

public final class LinkedComponents {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static int numComponents(Node head, int[] nums) {
        Set<Integer> wanted = new HashSet<>();
        for (int value : nums) wanted.add(value);
        int components = 0;
        boolean inside = false;
        for (Node node = head; node != null; node = node.next) {
            boolean here = wanted.contains(node.value);
            if (here && !inside) components++;
            inside = here;
        }
        return components;
    }
}
