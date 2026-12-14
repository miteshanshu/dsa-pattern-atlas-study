package atlas.intersect;

/**
 * Finds the first node two chains share, two ways: by counting both lengths and advancing the
 * longer chain by the difference, and by letting each pointer walk its own chain and then the
 * other's until the two pointers meet. A null result means the chains share no node.
 */
public final class IntersectionFinder {
    private int moves;
    private int comparisons;
    private int switches;

    public int moves() {
        return moves;
    }

    public int comparisons() {
        return comparisons;
    }

    public int switches() {
        return switches;
    }

    public void reset() {
        moves = 0;
        comparisons = 0;
        switches = 0;
    }

    public INode byAlignment(INode first, INode second) {
        reset();
        int firstLength = 0;
        for (INode node = first; node != null; node = node.next) {
            firstLength++;
            moves++;
        }
        int secondLength = 0;
        for (INode node = second; node != null; node = node.next) {
            secondLength++;
            moves++;
        }
        INode longer = firstLength >= secondLength ? first : second;
        INode shorter = firstLength >= secondLength ? second : first;
        for (int step = 0; step < Math.abs(firstLength - secondLength); step++) {
            longer = longer.next;
            moves++;
        }
        while (longer != shorter) {
            comparisons++;
            longer = longer.next;
            moves++;
            shorter = shorter.next;
            moves++;
        }
        comparisons++;
        return longer;
    }

    public INode bySwitching(INode first, INode second) {
        reset();
        INode left = first;
        INode right = second;
        while (left != right) {
            comparisons++;
            if (left == null) {
                left = second;
                switches++;
            } else {
                left = left.next;
                moves++;
            }
            if (right == null) {
                right = first;
                switches++;
            } else {
                right = right.next;
                moves++;
            }
        }
        comparisons++;
        return left;
    }
}
