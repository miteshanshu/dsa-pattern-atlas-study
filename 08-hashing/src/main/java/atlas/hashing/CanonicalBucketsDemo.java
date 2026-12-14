package atlas.hashing;

public final class CanonicalBucketsDemo {
    private CanonicalBucketsDemo() { }
    public static void main(String[] args) {
        String[] words = {"eat", "tea", "tan", "ate", "", "", "bat"};
        System.out.println(CanonicalBuckets.byCounts(words));
        System.out.println(CanonicalBuckets.bySortedLetters(words));
        System.out.println(CanonicalBuckets.byRepresentatives(words));
        var first = CanonicalBuckets.Signature.of("a");
        var second = CanonicalBuckets.Signature.of("b".repeat(31));
        System.out.println(first.hashCode() == second.hashCode());
        System.out.println(first.equals(second));
        System.out.println(CanonicalBuckets.byCounts(new String[]{"a", "b".repeat(31), "a"}));
    }
}
