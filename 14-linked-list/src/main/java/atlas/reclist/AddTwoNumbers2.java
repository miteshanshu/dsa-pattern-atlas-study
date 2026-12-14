package atlas.reclist;

public final class AddTwoNumbers2 {
    private AddTwoNumbers2() {
    }

    public static RecNode addTwoNumbers(RecNode a, RecNode b) {
        return add(a, b, 0);
    }

    private static RecNode add(RecNode a, RecNode b, int carry) {
        if (a == null && b == null && carry == 0) return null;
        int sum = carry + (a == null ? 0 : a.value) + (b == null ? 0 : b.value);
        RecNode node = new RecNode(sum % 10);
        node.next = add(a == null ? null : a.next, b == null ? null : b.next, sum / 10);
        return node;
    }
}
