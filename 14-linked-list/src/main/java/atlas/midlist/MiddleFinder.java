package atlas.midlist;

public final class MiddleFinder {
    private int steps;
    private int fastSteps;
    private int comparisons;
    private int gap;

    public void reset() {
        steps = 0;
        fastSteps = 0;
        comparisons = 0;
        gap = 0;
    }

    public int steps() {
        return steps;
    }

    public int fastSteps() {
        return fastSteps;
    }

    public int comparisons() {
        return comparisons;
    }

    public int widestGap() {
        return gap;
    }

    public MidNode middle(MidNode head) {
        if (head == null) return null;
        MidNode slow = head;
        MidNode fast = head;
        while (true) {
            comparisons++;
            if (fast == null || fast.next == null) break;
            slow = slow.next;
            steps++;
            fast = fast.next.next;
            fastSteps += 2;
            if (fastSteps - steps > gap) gap = fastSteps - steps;
        }
        return slow;
    }

    public MidNode firstMiddle(MidNode head) {
        if (head == null) return null;
        MidNode slow = head;
        MidNode fast = head;
        while (true) {
            comparisons++;
            if (fast.next == null || fast.next.next == null) break;
            slow = slow.next;
            steps++;
            fast = fast.next.next;
            fastSteps += 2;
            if (fastSteps - steps > gap) gap = fastSteps - steps;
        }
        return slow;
    }

    public int length(MidNode head) {
        int n = 0;
        for (MidNode node = head; node != null; node = node.next) {
            n++;
            steps++;
        }
        return n;
    }

    public boolean isEven(MidNode head) {
        MidNode fast = head;
        while (true) {
            comparisons++;
            if (fast == null) return true;
            if (fast.next == null) return false;
            fast = fast.next.next;
            fastSteps += 2;
        }
    }

    public MidNode[] split(MidNode head) {
        MidNode middle = middle(head);
        if (middle == null) return new MidNode[] {null, null};
        MidNode right = middle.next;
        middle.next = null;
        return new MidNode[] {head, right};
    }
}
