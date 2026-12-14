package atlas.cycstart;

public final class CycleFinder {
    private int tortoiseSteps;
    private int hareSteps;
    private int tests;
    private int secondPhaseSteps;

    public void reset() {
        tortoiseSteps = 0;
        hareSteps = 0;
        tests = 0;
        secondPhaseSteps = 0;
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

    public int secondPhaseSteps() {
        return secondPhaseSteps;
    }

    public EntryNode meetPoint(EntryNode head) {
        EntryNode slow = head;
        EntryNode fast = head;
        while (fast != null && fast.next != null) {
            tests++;
            slow = slow.next;
            tortoiseSteps++;
            fast = fast.next.next;
            hareSteps += 2;
            if (slow == fast) return slow;
        }
        tests++;
        return null;
    }

    public boolean hasCycle(EntryNode head) {
        return meetPoint(head) != null;
    }

    public EntryNode cycleStart(EntryNode head) {
        EntryNode meet = meetPoint(head);
        if (meet == null) return null;
        EntryNode fromHead = head;
        EntryNode fromMeet = meet;
        while (fromHead != fromMeet) {
            fromHead = fromHead.next;
            fromMeet = fromMeet.next;
            secondPhaseSteps++;
        }
        return fromHead;
    }

    public int tailLength(EntryNode head) {
        EntryNode meet = meetPoint(head);
        if (meet == null) return 0;
        EntryNode fromHead = head;
        EntryNode fromMeet = meet;
        int tail = 0;
        while (fromHead != fromMeet) {
            fromHead = fromHead.next;
            fromMeet = fromMeet.next;
            secondPhaseSteps++;
            tail++;
        }
        return tail;
    }

    public int cycleLength(EntryNode head) {
        EntryNode meet = meetPoint(head);
        if (meet == null) return 0;
        int length = 1;
        EntryNode walk = meet.next;
        while (walk != meet) {
            walk = walk.next;
            length++;
        }
        return length;
    }
}
