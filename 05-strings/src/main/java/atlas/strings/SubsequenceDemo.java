package atlas.strings;

import java.util.Arrays;

public final class SubsequenceDemo {
    private SubsequenceDemo() {}
    public static void main(String[] args) {
        System.out.println(Subsequences.isSubsequence("ace", "abcde"));
        System.out.println(Arrays.toString(Subsequences.embedding("ace", "abcde")));
        System.out.println(new Subsequences.Index("abcde").contains("aec"));
        System.out.println(MatchingSubsequences.countLowercase("a", new String[]{"a", "aa", "", "a"}));
    }
}
