package atlas.atpair;

/** Finds the two singles by counting a written-out list, which is the answer a split must reach. */
public final class PairOracle {

    private PairOracle() {
    }

    public static PairStats pair(String values) {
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
        return PairWalk.byCounting(parsed);
    }
}
