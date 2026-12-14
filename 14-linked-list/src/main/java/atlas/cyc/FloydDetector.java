package atlas.cyc;

public final class FloydDetector {
    private int tortoiseSteps;
    private int hareSteps;
    private int tests;

    public void reset() {
        tortoiseSteps = 0;
        hareSteps = 0;
        tests = 0;
    }

    public int tortoiseSteps() {
        return tortoiseSteps;
    }

    public int hareSteps() {
        return hareSteps;
    }

    public int tests() {
        return tests;
    }

    public boolean hasCycle(CycNode head) {
        CycNode slow = head;
        CycNode fast = head;
        while (true) {
            tests++;
            if (fast == null || fast.next == null) return false;
            slow = slow.next;
            tortoiseSteps++;
            fast = fast.next.next;
            hareSteps += 2;
            tests++;
            if (slow == fast) return true;
        }
    }

    public CycNode meetPoint(CycNode head) {
        CycNode slow = head;
        CycNode fast = head;
        while (true) {
            tests++;
            if (fast == null || fast.next == null) return null;
            slow = slow.next;
            tortoiseSteps++;
            fast = fast.next.next;
            hareSteps += 2;
            tests++;
            if (slow == fast) return slow;
        }
    }

    public CycNode cycleStart(CycNode head) {
        CycNode meet = meetPoint(head);
        if (meet == null) return null;
        CycNode fromHead = head;
        CycNode fromMeet = meet;
        while (fromHead != fromMeet) {
            fromHead = fromHead.next;
            fromMeet = fromMeet.next;
            tortoiseSteps++;
            hareSteps++;
        }
        return fromHead;
    }

    public int cycleLength(CycNode head) {
        CycNode meet = meetPoint(head);
        if (meet == null) return 0;
        int length = 1;
        for (CycNode node = meet.next; node != meet; node = node.next) length++;
        return length;
    }
}
