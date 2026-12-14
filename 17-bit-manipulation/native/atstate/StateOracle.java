package atlas.atstate;

/** Reads a state from a written-out bit string, which is what a mask must match. */
public final class StateOracle {

    private StateOracle() {
    }

    public static boolean holds(String bits, int item) {
        if (bits == null) {
            throw new IllegalArgumentException("missing bits");
        }
        if (bits.isEmpty()) {
            throw new IllegalArgumentException("empty bits");
        }
        if (item < 0 || item >= bits.length()) {
            throw new IllegalArgumentException("item outside the state: " + item);
        }
        int mask = 0;
        for (int i = 0; i < bits.length(); i++) {
            char c = bits.charAt(i);
            if (c == '1') {
                mask = StateWalk.add(mask, bits.length() - 1 - i);
            } else if (c != '0') {
                throw new IllegalArgumentException("not a bit: " + c);
            }
        }
        return StateWalk.test(mask, item);
    }

    public static int mask(String bits) {
        if (bits == null || bits.isEmpty()) {
            throw new IllegalArgumentException("missing bits");
        }
        int mask = 0;
        for (int i = 0; i < bits.length(); i++) {
            char c = bits.charAt(i);
            if (c == '1') {
                mask = StateWalk.add(mask, bits.length() - 1 - i);
            } else if (c != '0') {
                throw new IllegalArgumentException("not a bit: " + c);
            }
        }
        return mask;
    }
}
