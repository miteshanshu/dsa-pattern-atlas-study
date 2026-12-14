package atlas.reorder;

/**
 * Reorders a chain into the order that takes the first node, then the last, then the second,
 * then the second last, and so on. Three routes: split at the middle and merge in place, copy
 * the values out and rebuild, and push the second half on a stack and merge.
 */
public final class Reorderer {
    private int moves;
    private int writes;

    public int moves() {
        return moves;
    }

    public int writes() {
        return writes;
    }

    public void reset() {
        moves = 0;
        writes = 0;
    }

    public RNode bySplitting(RNode head) {
        reset();
        if (head == null || head.next == null) {
            return head;
        }
        RNode slow = head;
        RNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            moves += 2;
        }
        RNode second = slow.next;
        slow.next = null;
        writes++;
        RNode reversed = reverse(second);
        RNode first = head;
        while (reversed != null) {
            RNode nextFirst = first.next;
            RNode nextSecond = reversed.next;
            first.next = reversed;
            reversed.next = nextFirst;
            writes += 2;
            first = nextFirst;
            reversed = nextSecond;
            moves += 2;
        }
        return head;
    }

    public RNode byArray(RNode head) {
        reset();
        int length = RNodeList.size(head);
        moves += length;
        int[] values = RNodeList.values(head);
        int[] order = new int[length];
        int left = 0;
        int right = length - 1;
        int at = 0;
        while (left <= right) {
            order[at++] = values[left++];
            if (left <= right) {
                order[at++] = values[right--];
            }
        }
        RNode dummy = new RNode(0);
        RNode tail = dummy;
        for (int value : order) {
            tail.next = new RNode(value);
            tail = tail.next;
            writes++;
            moves++;
        }
        return dummy.next;
    }

    public RNode byStack(RNode head) {
        reset();
        if (head == null || head.next == null) {
            return head;
        }
        int length = RNodeList.size(head);
        moves += length;
        int half = length / 2;
        int firstLength = length - half;
        RNode[] stack = new RNode[half];
        RNode node = head;
        for (int i = 0; i < firstLength - 1; i++) {
            node = node.next;
            moves++;
        }
        RNode firstTail = node;
        node = node.next;
        moves++;
        int top = 0;
        while (node != null) {
            stack[top++] = node;
            node = node.next;
            moves++;
        }
        firstTail.next = null;
        writes++;
        RNode first = head;
        while (top > 0) {
            RNode take = stack[--top];
            RNode nextFirst = first.next;
            first.next = take;
            take.next = nextFirst;
            writes += 2;
            first = nextFirst;
            moves++;
        }
        return head;
    }

    private RNode reverse(RNode head) {
        RNode previous = null;
        RNode node = head;
        while (node != null) {
            RNode next = node.next;
            node.next = previous;
            previous = node;
            node = next;
            writes++;
            moves++;
        }
        return previous;
    }
}
