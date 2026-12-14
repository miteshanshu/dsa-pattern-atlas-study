package atlas.addtwo;

/**
 * Adds two chains of digits, least significant digit first, three ways, counting what each route costs.
 * A move is one digit read off a chain. A write is one value stored in a node. A pass is one walk over
 * the input chains or the answer.
 */
public final class Adder {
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

    private void reset() {
        moves = 0;
        writes = 0;
        passes = 0;
    }

    private DigitNode node(int digit) {
        DigitNode made = new DigitNode(digit);
        writes += 2;
        return made;
    }

    /** One walk over both chains, a carry in hand, and a node made per digit of the answer. */
    public DigitNode byCarryLoop(DigitNode a, DigitNode b) {
        reset();
        passes = 1;
        DigitNode dummy = new DigitNode(0);
        DigitNode tail = dummy;
        int carry = 0;
        while (a != null || b != null || carry != 0) {
            int left = 0;
            if (a != null) {
                left = a.digit;
                a = a.next;
                moves++;
            }
            int right = 0;
            if (b != null) {
                right = b.digit;
                b = b.next;
                moves++;
            }
            int sum = left + right + carry;
            carry = sum / 10;
            tail.next = node(sum % 10);
            tail = tail.next;
        }
        return dummy.next;
    }

    /** Copies both chains into arrays, adds the arrays, then builds a new chain from the answer. */
    public DigitNode byArray(DigitNode a, DigitNode b) {
        reset();
        int[] read = new int[1];
        int[] left = DigitChain.toArray(a, read);
        int[] right = DigitChain.toArray(b, read);
        moves = read[0];
        passes = 2;
        int width = Math.max(left.length, right.length) + 1;
        int[] answer = new int[width];
        int carry = 0;
        for (int i = 0; i < width; i++) {
            int sum = carry;
            if (i < left.length) {
                sum += left[i];
            }
            if (i < right.length) {
                sum += right[i];
            }
            answer[i] = sum % 10;
            carry = sum / 10;
            writes++;
            passes += 0;
        }
        passes = 3;
        int used = width;
        while (used > 1 && answer[used - 1] == 0) {
            used--;
        }
        DigitNode head = null;
        for (int i = used - 1; i >= 0; i--) {
            DigitNode made = node(answer[i]);
            made.next = head;
            head = made;
        }
        passes = 4;
        return head;
    }

    /** The carry travels with the call, so no chain is walked twice and no array is made. */
    public DigitNode byRecursion(DigitNode a, DigitNode b) {
        reset();
        passes = 1;
        return recurse(a, b, 0);
    }

    private DigitNode recurse(DigitNode a, DigitNode b, int carry) {
        if (a == null && b == null && carry == 0) {
            return null;
        }
        int left = 0;
        if (a != null) {
            left = a.digit;
            moves++;
        }
        int right = 0;
        if (b != null) {
            right = b.digit;
            moves++;
        }
        int sum = left + right + carry;
        DigitNode made = node(sum % 10);
        made.next = recurse(a == null ? null : a.next, b == null ? null : b.next, sum / 10);
        return made;
    }
}
