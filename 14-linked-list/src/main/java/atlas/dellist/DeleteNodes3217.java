package atlas.dellist;

public final class DeleteNodes3217 {
    private DeleteNodes3217() {
    }

    public static DelNode removeNodes(DelNode head, int[] nums) {
        boolean[] present = new boolean[100001];
        for (int value : nums) present[value] = true;
        DelNode dummy = new DelNode(0);
        dummy.next = head;
        DelNode previous = dummy;
        DelNode current = head;
        while (current != null) {
            if (present[current.value]) {
                previous.next = current.next;
            } else {
                previous = current;
            }
            current = current.next;
        }
        return dummy.next;
    }
}
