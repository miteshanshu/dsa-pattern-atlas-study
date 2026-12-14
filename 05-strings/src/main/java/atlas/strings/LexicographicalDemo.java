package atlas.strings;

public final class LexicographicalDemo {
    private LexicographicalDemo() { }
    public static void main(String[] args) {
        System.out.println(Lexicographical.compareUtf16("app", "apple") < 0);
        System.out.println(Lexicographical.isAlienSorted(new String[]{"hello", "leetcode"},
                "hlabcdefgijkmnopqrstuvwxyz"));
        System.out.println(Lexicographical.largestConcatenation(new int[]{3, 30, 34, 5, 9}));
        System.out.println(Lexicographical.smallestDistinctSubsequence("cbacdcbc"));
    }
}
