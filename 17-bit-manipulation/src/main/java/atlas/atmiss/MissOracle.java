package atlas.atmiss;

/** Finds the absent value by marking a written-out list, which is the answer a fold must reach. */
public final class MissOracle {

    private MissOracle() {
    }

    public static int missing(String values) {
        if (values == null) {
            throw new IllegalArgumentException("missing values");
        }
        String trimmed = values.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("empty values");
        }
        String[] parts = trimmed.split("\\s+");
        int[] parsed = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            parsed[i] = Integer.parseInt(parts[i]);
        }
        boolean[] seen = new boolean[parsed.length + 1];
        for (int value : parsed) {
            if (value < 0 || value > parsed.length) {
                throw new IllegalArgumentException("value outside the range: " + value);
            }
            seen[value] = true;
        }
        for (int value = 0; value <= parsed.length; value++) {
            if (!seen[value]) {
                return value;
            }
        }
        throw new IllegalStateException("no value is absent");
    }
}
