package atlas.strings;

public final class LcsDemo {
    private LcsDemo() {}
    public static void main(String[] args) {
        System.out.println(LongestCommonSubsequence.length("abcde", "ace"));
        System.out.println(LongestCommonSubsequence.oneSequence("abcde", "ace"));
        System.out.println(LongestCommonSubsequence.oneSequence("ab", "ba"));
        System.out.println(LongestCommonSubsequence.minimumDeletions("sea", "eat"));
    }
}
