package atlas.cycremove;

public final class LoopRemover {
    private int tortoiseSteps;
    private int hareSteps;
    private int tests;
    private int writes;
    private int walkSteps;

    public void reset() {
        tortoiseSteps = 0;
        hareSteps = 0;
        tests = 0;
        writes = 0;
        walkSteps = 0;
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

    public int writes() {
        return writes;
    }

    public int walkSteps() {
        return walkSteps;
    }

    public RmNode meetPoint(RmNode head) {
        RmNode slow = head;
        RmNode fast = head;
        while (fast != null && fast.next != null) {
            tests++;
            slow = slow.next;
            tortoiseSteps++;
            fast = fast.next.next;
            hareSteps += 2;
            if (slow == fast) return slow;
        }
        return null;
    }

    public boolean hasCycle(RmNode head) {
        return meetPoint(head) != null;
    }

    public RmNode entry(RmNode head) {
        RmNode meet = meetPoint(head);
        if (meet == null) return null;
        RmNode fromHead = head;
        RmNode fromMeet = meet;
        while (fromHead != fromMeet) {
            fromHead = fromHead.next;
            fromMeet = fromMeet.next;
            walkSteps++;
        }
        return fromHead;
    }

    public int loopLength(RmNode head) {
        RmNode meet = meetPoint(head);
        if (meet == null) return 0;
        int length = 1;
        RmNode walk = meet.next;
        while (walk != meet) {
            walk = walk.next;
            length++;
        }
        return length;
    }

    public RmNode removeByEntry(RmNode head) {
        RmNode entry = entry(head);
        if (entry == null) return null;
        RmNode last = entry;
        while (last.next != entry) {
            last = last.next;
            walkSteps++;
        }
        last.next = null;
        writes++;
        return entry;
    }

    public RmNode removeByLoopLength(RmNode head) {
        int length = loopLength(head);
        if (length == 0) return null;
        RmNode ahead = head;
        for (int i = 0; i < length; i++) {
            ahead = ahead.next;
            walkSteps++;
        }
        RmNode behind = head;
        while (ahead != behind) {
            ahead = ahead.next;
            behind = behind.next;
            walkSteps += 2;
        }
        RmNode last = behind;
        while (last.next != behind) {
            last = last.next;
            walkSteps++;
        }
        last.next = null;
        writes++;
        return behind;
    }
}
