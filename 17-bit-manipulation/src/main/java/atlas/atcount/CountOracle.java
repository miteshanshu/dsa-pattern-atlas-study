package atlas.atcount;

/** The ones counted from the value written out as bits. */
public final class CountOracle {

    private CountOracle() {
    }

    public static int run(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("the value is zero or more");
        }
        int count = 0;
        for (char c : Integer.toBinaryString(value).toCharArray()) {
            if (c == '1') {
                count++;
            }
        }
        return count;
    }
}
