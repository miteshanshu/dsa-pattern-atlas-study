package atlas.atfreq;

/** A frequency array for the twenty-six lowercase letters, counting every bump and every first repeat. */
public final class CountTable {
    private final int[] counts = new int[26];
    private int bumps;
    private int repeats;

    public void bump(char value) {
        int slot = slot(value);
        counts[slot]++;
        bumps++;
        if (counts[slot] == 2) {
            repeats++;
        }
    }

    public int count(char value) {
        return counts[slot(value)];
    }

    public int bumps() {
        return bumps;
    }

    public int repeats() {
        return repeats;
    }

    private int slot(char value) {
        if (value < 'a' || value > 'z') {
            throw new IllegalArgumentException("only lowercase letters are counted: " + value);
        }
        return value - 'a';
    }
}
