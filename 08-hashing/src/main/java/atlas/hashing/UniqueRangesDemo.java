package atlas.hashing;
public final class UniqueRangesDemo {
    private UniqueRangesDemo() { }
    public static void main(String[] args) {
        int[] tokens = {4, 7, 7, 4};
        System.out.println(UniqueRanges.byLastSeen(tokens));
        System.out.println(UniqueRanges.byFrequencies(new int[]{8, 2, 2, 3, 5, 6, 8}));
        String faces = "\uD83D\uDE00\uD83D\uDE42";
        System.out.println(UniqueRanges.byDecodedCodePoints(faces));
        System.out.println(new GoodTriples1876().countGoodSubstrings("aababcabc"));
    }
}
