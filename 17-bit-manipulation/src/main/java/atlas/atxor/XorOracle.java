package atlas.atxor;

/** Finds the single value by counting a written-out list, which is the answer a fold must reach. */
public final class XorOracle {

    private XorOracle() {
    }

    public static int single(String values) {
        if (values == null) {
            throw new IllegalArgumentException("missing values");
        }
        String trimmed = values.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("empty values");
        }
        int[] parsed = new int[trimmed.split("\\s+").length];
        String[] parts = trimmed.split("\\s+");
        for (int i = 0; i < parts.length; i++) {
            parsed[i] = Integer.parseInt(parts[i]);
        }
        return XorWalk.byFrequency(parsed).survivor();
    }
}
