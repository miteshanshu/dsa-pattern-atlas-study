package atlas.atmorris;

/** A balanced search tree the lesson and the demo share. */
final class MorTree {

    private MorTree() {
    }

    /** A balanced search tree of the given height, holding the values one up to two to the height minus one. */
    static MorNode of(int height) {
        return build(1, (1 << height) - 1);
    }

    private static MorNode build(int low, int high) {
        if (low > high) {
            return null;
        }
        int mid = (low + high) / 2;
        return new MorNode(mid, build(low, mid - 1), build(mid + 1, high));
    }
}
