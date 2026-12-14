package atlas.subseq;

/** Prints the numbers the lesson uses and the official examples of problems 521, 1930 and 940. */
public final class SubseqDemo {
    private SubseqDemo() { }

    public static void main(String[] args) {
        Subsequences.Result two = Subsequences.all("ab");
        Subsequences.Result three = Subsequences.all("aba");
        System.out.println("lesson ab answers=" + two.subsequences().size() + " calls=" + two.calls() + " depth=" + two.depth());
        System.out.println("lesson ab order " + two.subsequences());
        System.out.println("lesson aba answers=" + three.subsequences().size() + " calls=" + three.calls() + " depth=" + three.depth());
        System.out.println("lesson aba distinct=" + Subsequences.distinct("aba"));
        System.out.println("lesson aba distinctCount=" + Subsequences.distinctCount("aba"));
        System.out.println("lesson empty answers=" + Subsequences.all("").subsequences().size() + " calls=" + Subsequences.all("").calls());
        System.out.println("lesson callsFormula(3)=" + Subsequences.callsFormula(3));
        System.out.println("lesson trace ab " + String.join(" | ", Subsequences.trace("ab")));
        System.out.println("521 example1 answer=" + UncommonSubsequence.findLUSlength("aba", "cdc"));
        System.out.println("521 example2 answer=" + UncommonSubsequence.findLUSlength("aaa", "bbb"));
        System.out.println("521 example3 answer=" + UncommonSubsequence.findLUSlength("aaa", "aaa"));
        System.out.println("1930 example1 answer=" + PalindromicSubseq.countPalindromicSubsequence("aabca"));
        System.out.println("1930 example2 answer=" + PalindromicSubseq.countPalindromicSubsequence("adc"));
        System.out.println("1930 example3 answer=" + PalindromicSubseq.countPalindromicSubsequence("bbcbaba"));
        System.out.println("940 example1 answer=" + DistinctSubseqCount.distinctSubseqII("abc"));
        System.out.println("940 example2 answer=" + DistinctSubseqCount.distinctSubseqII("aba"));
        System.out.println("940 example3 answer=" + DistinctSubseqCount.distinctSubseqII("aaa"));
    }
}
