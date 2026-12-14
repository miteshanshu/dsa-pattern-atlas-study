package atlas.mergetwo;

/** Runs the lesson chain through every route and prints what each route did. */
public final class MergeDemo {
    public static void main(String[] args) {
        SortedMerger merger = new SortedMerger();
        MgNode a = MgNodeArray.of(1, 2, 4);
        MgNode b = MgNodeArray.of(1, 3, 4);

        merger.reset();
        MgNode dummyRoute = merger.mergeTwo(MgNodeArray.of(1, 2, 4), MgNodeArray.of(1, 3, 4));
        System.out.println("dummy route " + MgNodeArray.text(dummyRoute)
                + " comparisons=" + merger.comparisons()
                + " links=" + merger.links()
                + " steps=" + merger.steps());

        merger.reset();
        MgNode headRoute = merger.mergeByHead(MgNodeArray.of(1, 2, 4), MgNodeArray.of(1, 3, 4));
        System.out.println("head route " + MgNodeArray.text(headRoute)
                + " comparisons=" + merger.comparisons()
                + " links=" + merger.links()
                + " steps=" + merger.steps());

        merger.reset();
        MgNode recursive = merger.mergeRecursive(MgNodeArray.of(1, 2, 4), MgNodeArray.of(1, 3, 4));
        System.out.println("recursive route " + MgNodeArray.text(recursive)
                + " comparisons=" + merger.comparisons() + " links=" + merger.links());

        merger.reset();
        MgNode oneSide = merger.mergeTwo(MgNodeArray.of(1, 5, 9), null);
        System.out.println("empty right " + MgNodeArray.text(oneSide) + " links=" + merger.links());

        merger.reset();
        MgNode bothEmpty = merger.mergeTwo(null, null);
        System.out.println("both empty " + (bothEmpty == null ? "null" : MgNodeArray.text(bothEmpty))
                + " links=" + merger.links());

        merger.reset();
        MgNode ties = merger.mergeTwo(MgNodeArray.of(2, 2, 2), MgNodeArray.of(2, 2));
        System.out.println("ties " + MgNodeArray.text(ties) + " comparisons=" + merger.comparisons());

        MgNode spliced = merger.mergeTwo(a, b);
        System.out.println("spliced " + MgNodeArray.text(spliced) + " shares input nodes " + sharesNodes(a, spliced));

        System.out.println("1019 [2,1,5] -> " + java.util.Arrays.toString(NextGreater1019.nextLarger(new int[]{2, 1, 5})));
        System.out.println("1019 [2,7,4,3,5] -> " + java.util.Arrays.toString(NextGreater1019.nextLarger(new int[]{2, 7, 4, 3, 5})));

        int[][] spiral = SpiralMatrix2326.spiral(3, 5, MgNodeArray.of(3, 0, 2, 6, 8, 1, 7, 9, 4, 2, 5, 5, 0));
        System.out.println("2326 3x5 -> " + SpiralMatrix2326.text(spiral));
        System.out.println("2326 1x4 -> " + SpiralMatrix2326.text(SpiralMatrix2326.spiral(1, 4, MgNodeArray.of(0, 1, 2))));
    }

    private static boolean sharesNodes(MgNode a, MgNode merged) {
        for (MgNode left = a; left != null; left = left.next) {
            for (MgNode right = merged; right != null; right = right.next) {
                if (left == right) {
                    return true;
                }
            }
        }
        return false;
    }
}
