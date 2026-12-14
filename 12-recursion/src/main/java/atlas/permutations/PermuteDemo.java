package atlas.permutations;

/** Prints actual results of the permutation class and the official examples of the practice problems. */
public final class PermuteDemo {
    private PermuteDemo() { }

    public static void main(String[] args) {
        int[] three = {1, 2, 3};
        System.out.println("swapping " + Permute.text(Permute.bySwapping(three)) + " calls=" + Permute.callsSwapping(3));
        System.out.println("used " + Permute.text(Permute.byUsedArray(three)) + " calls=" + Permute.callsUsedArray(3));
        System.out.println("calls(8) swapping=" + Permute.callsSwapping(8) + " used=" + Permute.callsUsedArray(8));
        int[] dup = {1, 1, 2};
        System.out.println("distinct used [1,1,2] " + Permute.text(Permute.distinctByUsedArray(dup)) + " calls=" + Permute.callsDistinctUsedArray(dup) + " plain=" + Permute.byUsedArray(dup).size());
        System.out.println("distinct swapping [1,1,2] " + Permute.text(Permute.distinctBySwapping(dup)) + " calls=" + Permute.callsDistinctSwapping(dup));
        ParitySwaps p = new ParitySwaps();
        System.out.println("2231 example1 answer=" + p.largestInteger(1234) + " calls=" + p.calls(1234));
        System.out.println("2231 example2 answer=" + p.largestInteger(65875));
        LetterTiles t = new LetterTiles();
        System.out.println("1079 example1 answer=" + t.numTilePossibilities("AAB") + " calls=" + t.calls("AAB"));
        System.out.println("1079 example2 answer=" + t.numTilePossibilities("AAABBC"));
        System.out.println("1079 example3 answer=" + t.numTilePossibilities("V"));
        SquarefulArrays s = new SquarefulArrays();
        System.out.println("996 example1 answer=" + s.numSquarefulPerms(new int[] {1, 17, 8}) + " calls=" + s.calls(new int[] {1, 17, 8}));
        System.out.println("996 example2 answer=" + s.numSquarefulPerms(new int[] {2, 2, 2}));
    }
}
