package atlas.rotatelist;

/**
 * Rotates a chain to the right by k places. Three routes: count the length, close the chain into a
 * circle and cut it again; copy the values out and rebuild; or turn the chain round three times.
 */
public final class Rotator {
    private int moves;
    private int writes;
    private int passes;

    public int moves() {
        return moves;
    }

    public int writes() {
        return writes;
    }

    public int passes() {
        return passes;
    }

    public void reset() {
        moves = 0;
        writes = 0;
        passes = 0;
    }

    public TNode byCircular(TNode head, int k) {
        reset();
        if (head == null || head.next == null || k < 0 || k == 0) {
            return head;
        }
        int length = 1;
        TNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
            moves++;
        }
        passes++;
        int shift = k % length;
        if (shift == 0) {
            return head;
        }
        tail.next = head;
        writes++;
        TNode newTail = head;
        for (int i = 0; i < length - shift - 1; i++) {
            newTail = newTail.next;
            moves++;
        }
        TNode newHead = newTail.next;
        newTail.next = null;
        writes++;
        return newHead;
    }

    public TNode byArray(TNode head, int k) {
        reset();
        if (head == null || head.next == null || k < 0 || k == 0) {
            return head;
        }
        int length = TNodeList.size(head);
        moves += length;
        passes++;
        int shift = k % length;
        if (shift == 0) {
            return head;
        }
        int[] values = new int[length];
        int at = 0;
        for (TNode node = head; node != null; node = node.next) {
            values[at++] = node.value;
            writes++;
        }
        int[] out = new int[length];
        for (int i = 0; i < length; i++) {
            out[(i + shift) % length] = values[i];
            writes++;
        }
        TNode rebuilt = null;
        for (int i = length - 1; i >= 0; i--) {
            rebuilt = new TNode(out[i], rebuilt);
            writes++;
            moves++;
        }
        return rebuilt;
    }

    public TNode byReversals(TNode head, int k) {
        reset();
        if (head == null || head.next == null || k < 0 || k == 0) {
            return head;
        }
        int length = TNodeList.size(head);
        moves += length;
        passes++;
        int shift = k % length;
        if (shift == 0) {
            return head;
        }
        TNode whole = reverse(head, length);
        TNode second = whole;
        for (int i = 1; i < shift; i++) {
            second = second.next;
            moves++;
        }
        TNode rest = second.next;
        second.next = null;
        writes++;
        TNode front = reverse(whole, shift);
        TNode back = reverse(rest, length - shift);
        TNode tail = front;
        while (tail.next != null) {
            tail = tail.next;
            moves++;
        }
        tail.next = back;
        writes++;
        return front;
    }

    private TNode reverse(TNode head, int count) {
        TNode previous = null;
        TNode node = head;
        for (int i = 0; i < count && node != null; i++) {
            TNode next = node.next;
            node.next = previous;
            previous = node;
            node = next;
            writes++;
            moves++;
        }
        if (head != null) {
            head.next = node;
            writes++;
        }
        return previous;
    }
}
