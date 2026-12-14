package atlas.palpart;

import java.util.List;

/** Prints the lesson text walked three ways and the official examples of the three problems. */
public final class PalindromeDemo {
    private PalindromeDemo() { }

    public static void main(String[] args) {
        for (String text : new String[] {"aab", "aabbaa"}) {
            PalindromePart.Result r = PalindromePart.walk(text);
            System.out.println(text + " partitions=" + r.count() + " calls=" + r.calls() + " depth=" + r.depth()
                    + " work=" + r.work() + " minCuts=" + r.minCuts());
        }
        for (List<String> partition : PalindromePart.partitions("aab")) {
            System.out.println("  " + partition);
        }
        System.out.println("oracle same=" + (PalindromePart.count("aabbaa") == PalindromeOracle.count("aabbaa")));
        System.out.println("409 -> " + LongestPalindrome.longestPalindrome("abccccdd"));
        System.out.println("2002 -> " + MaxProductPalindromic.maxProduct("leetcodecom"));
        System.out.println("1278 -> " + PartitionCost.palindromePartition("abc", 2));
        System.out.println("1278 aabbc -> " + PartitionCost.palindromePartition("aabbc", 3));
    }
}
