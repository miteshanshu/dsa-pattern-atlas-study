package atlas.addtwo;

/** One digit of a number, with the next more significant digit hanging off it. */
public final class DigitNode {
    public int digit;
    public DigitNode next;

    public DigitNode(int digit) {
        this.digit = digit;
    }
}
