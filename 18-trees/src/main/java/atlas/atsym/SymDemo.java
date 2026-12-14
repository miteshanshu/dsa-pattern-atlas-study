package atlas.atsym;

/** The 18.21 lesson: the mirror check on two trees, and the two problems. */
public final class SymDemo {

    private SymDemo() {
    }

    private static SymNode lesson() {
        return new SymNode(1,
                new SymNode(2, new SymNode(4), new SymNode(5)),
                new SymNode(3, null, new SymNode(6)));
    }

    private static SymNode mirrorTree() {
        return new SymNode(1,
                new SymNode(2, new SymNode(3), new SymNode(4)),
                new SymNode(2, new SymNode(4), new SymNode(3)));
    }

    public static void main(String[] args) {
        SymMirror check = new SymMirror();
        System.out.println("lesson: six node symmetric " + check.symmetric(lesson()) + " pairs " + check.pairs());
        System.out.println("lesson: mirror tree symmetric " + check.symmetric(mirrorTree()) + " pairs " + check.pairs());
        System.out.println("951 first -> " + Q951.flipEquiv(
                SymOracle.fromQueue(new Integer[] {1, 2, 3, 4, 5, 6, null, null, null, 7, 8}),
                SymOracle.fromQueue(new Integer[] {1, 3, 2, null, 6, 4, 5, null, null, null, null, 8, 7})));
        System.out.println("951 second -> " + Q951.flipEquiv(null, null));
        System.out.println("951 third -> " + Q951.flipEquiv(null, new SymNode(1)));
        System.out.println("1372 first -> " + Q1372.longestZigZag(SymOracle.fromQueue(
                new Integer[] {1, null, 1, 1, 1, null, null, 1, 1, null, 1, null, null, null, 1})));
        System.out.println("1372 second -> " + Q1372.longestZigZag(SymOracle.fromQueue(
                new Integer[] {1, 1, 1, null, 1, null, null, 1, 1, null, 1})));
        System.out.println("1372 third -> " + Q1372.longestZigZag(new SymNode(1)));
        System.out.println("oracle -> symmetric " + SymOracle.symmetric(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " flip " + SymOracle.flipEquiv(new Integer[] {1, 2, 3}, new Integer[] {1, 3, 2})
                + " zigzag " + SymOracle.zigzag(new Integer[] {1, 2, null, null, 4}));
    }
}
