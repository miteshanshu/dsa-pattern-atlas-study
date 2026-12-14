package atlas.palindrome;

/**
 * Checks whether a chain reads the same in both directions, three ways: by copying the values
 * into an array and comparing from both ends, by pushing the first half onto a stack, and by
 * finding the middle, reversing the second half in place and comparing the two halves.
 */
public final class PalindromeChecker {
    private int moves;
    private int writes;
    private int comparisons;

    public int moves() {
        return moves;
    }

    public int writes() {
        return writes;
    }

    public int comparisons() {
        return comparisons;
    }

    public void reset() {
        moves = 0;
        writes = 0;
        comparisons = 0;
    }

    public boolean byArray(PNode head) {
        reset();
        int[] values = PNodeList.values(head);
        moves += values.length;
        int left = 0;
        int right = values.length - 1;
        while (left < right) {
            comparisons++;
            if (values[left] != values[right]) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public boolean byStack(PNode head) {
        reset();
        int length = PNodeList.size(head);
        moves += length;
        PNode[] stack = new PNode[(length + 1) / 2];
        PNode node = head;
        int top = 0;
        for (int i = 0; i < length / 2; i++) {
            stack[top++] = node;
            node = node.next;
            moves++;
        }
        if (length % 2 == 1) {
            node = node.next;
            moves++;
        }
        while (top > 0) {
            comparisons++;
            if (stack[--top].value != node.value) {
                return false;
            }
            node = node.next;
            moves++;
        }
        return true;
    }

    public boolean byReversedHalf(PNode head) {
        return byReversedHalf(head, true);
    }

    public boolean byReversedHalf(PNode head, boolean restore) {
        reset();
        PNode slow = head;
        PNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            moves += 2;
        }
        PNode reversed = reverse(slow);
        PNode left = head;
        PNode right = reversed;
        boolean answer = true;
        while (right != null) {
            comparisons++;
            if (left.value != right.value) {
                answer = false;
                break;
            }
            left = left.next;
            right = right.next;
            moves += 2;
        }
        if (restore) {
            reverse(reversed);
        }
        return answer;
    }

    private PNode reverse(PNode head) {
        PNode previous = null;
        PNode node = head;
        while (node != null) {
            PNode next = node.next;
            node.next = previous;
            previous = node;
            node = next;
            writes++;
            moves++;
        }
        return previous;
    }
}
