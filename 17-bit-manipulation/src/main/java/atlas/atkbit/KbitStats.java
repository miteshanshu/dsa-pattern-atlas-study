package atlas.atkbit;

/** The counters one pass of bit questions keeps. */
public final class KbitStats {

    private int checks;
    private int ones;
    private int zeros;
    private int highest = -1;

    void record(int position, boolean set) {
        checks++;
        if (set) {
            ones++;
            if (position > highest) {
                highest = position;
            }
        } else {
            zeros++;
        }
    }

    public int checks() {
        return checks;
    }

    public int ones() {
        return ones;
    }

    public int zeros() {
        return zeros;
    }

    /** The highest position that answered set, and minus one when none did. */
    public int highest() {
        return highest;
    }

    @Override
    public String toString() {
        return "checks " + checks + " ones " + ones + " zeros " + zeros + " highest " + highest;
    }
}
