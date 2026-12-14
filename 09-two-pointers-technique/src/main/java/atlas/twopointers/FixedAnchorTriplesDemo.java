package atlas.twopointers;

public final class FixedAnchorTriplesDemo {
    private FixedAnchorTriplesDemo() {}
    public static void main(String[] args) {
        int[] values = {-1,0,1,2,-1,-4};
        System.out.println("Index triples equal to 0: " + FixedAnchorTriples.equalByPointers(values, 0));
        System.out.println("Index triples below 0: " + FixedAnchorTriples.below(values, 0));
        System.out.println("Index triples in [-1,0]: " + FixedAnchorTriples.inRange(values, -1, 0));
        System.out.println("Four zeros equal to 0: " + FixedAnchorTriples.equalByPointers(new int[4], 0));
    }
}
