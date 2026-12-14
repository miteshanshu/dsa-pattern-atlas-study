package atlas.addtwo;

/** Builds chains of digits and reads them back. The head is the least significant digit. */
public final class DigitChain {
    private DigitChain() {
    }

    public static DigitNode of(int... digits) {
        DigitNode head = null;
        for (int i = digits.length - 1; i >= 0; i--) {
            DigitNode node = new DigitNode(digits[i]);
            node.next = head;
            head = node;
        }
        return head;
    }

    public static DigitNode ofNumber(long number) {
        DigitNode head = new DigitNode((int) (number % 10));
        long rest = number / 10;
        DigitNode tail = head;
        while (rest > 0) {
            DigitNode node = new DigitNode((int) (rest % 10));
            tail.next = node;
            tail = node;
            rest /= 10;
        }
        return head;
    }

    public static int length(DigitNode head) {
        int count = 0;
        for (DigitNode walk = head; walk != null; walk = walk.next) {
            count++;
        }
        return count;
    }

    /** Digits from the head, least significant first, as they are stored. */
    public static String toText(DigitNode head) {
        StringBuilder out = new StringBuilder();
        for (DigitNode walk = head; walk != null; walk = walk.next) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(walk.digit);
        }
        return out.length() == 0 ? "empty" : out.toString();
    }

    /** The number the chain spells, most significant first, as a reader would write it. */
    public static String toNumberText(DigitNode head) {
        StringBuilder out = new StringBuilder();
        for (DigitNode walk = head; walk != null; walk = walk.next) {
            out.append(walk.digit);
        }
        return out.length() == 0 ? "empty" : out.reverse().toString();
    }

    public static int[] toArray(DigitNode head, int[] counter) {
        int[] digits = new int[length(head)];
        int at = 0;
        for (DigitNode walk = head; walk != null; walk = walk.next) {
            digits[at++] = walk.digit;
            counter[0]++;
        }
        return digits;
    }
}
