package atlas.cycremove;

public final class InsertGcd2807 {
    private InsertGcd2807() {
    }

    public static RmNode insertGreatestCommonDivisors(RmNode head) {
        RmNode node = head;
        while (node != null && node.next != null) {
            int divisor = gcd(node.value, node.next.value);
            RmNode between = new RmNode(divisor);
            between.next = node.next;
            node.next = between;
            node = between.next;
        }
        return head;
    }

    public static int gcd(int a, int b) {
        while (b != 0) {
            int rest = a % b;
            a = b;
            b = rest;
        }
        return Math.abs(a);
    }
}
