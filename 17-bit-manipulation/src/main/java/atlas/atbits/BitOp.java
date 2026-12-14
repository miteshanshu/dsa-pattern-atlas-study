package atlas.atbits;

/** The four operations of the row, each one named so a walk can say what it did. */
public enum BitOp {

    AND("and"),
    OR("or"),
    XOR("xor"),
    NOT("not");

    private final String label;

    BitOp(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    /** Applies the operation to a value and an operand, and NOT ignores the operand and uses the width. */
    public int apply(int value, int operand) {
        return switch (this) {
            case AND -> Bits.and(value, operand);
            case OR -> Bits.or(value, operand);
            case XOR -> Bits.xor(value, operand);
            case NOT -> Bits.not(value, operand);
        };
    }
}
