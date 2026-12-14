package atlas.subseq;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Independent answers for the subsequence lesson, written by a different method than the lesson classes. */
public final class SubseqOracle {
    private SubseqOracle() { }

    /** Every distinct subsequence of the text, built by a mask over the positions. */
    public static List<String> allByMask(String text) {
        Set<String> seen = new HashSet<>();
        for (int mask = 0; mask < (1 << text.length()); mask++) {
            StringBuilder one = new StringBuilder();
            for (int i = 0; i < text.length(); i++) {
                if ((mask & (1 << i)) != 0) {
                    one.append(text.charAt(i));
                }
            }
            seen.add(one.toString());
        }
        return new ArrayList<>(seen);
    }

    /** The number of distinct non-empty subsequences of a short text, counted from the mask answers. */
    public static int distinctCount(String text) {
        Set<String> seen = new HashSet<>();
        for (int mask = 0; mask < (1 << text.length()); mask++) {
            StringBuilder one = new StringBuilder();
            for (int i = 0; i < text.length(); i++) {
                if ((mask & (1 << i)) != 0) {
                    one.append(text.charAt(i));
                }
            }
            if (one.length() > 0) {
                seen.add(one.toString());
            }
        }
        return seen.size();
    }

    /** The longest uncommon subsequence length by trying every subsequence of both strings. */
    public static int longestUncommon(String a, String b) {
        int best = -1;
        for (String candidate : candidates(a, b)) {
            boolean inA = isSubsequence(candidate, a);
            boolean inB = isSubsequence(candidate, b);
            if (inA != inB) {
                best = Math.max(best, candidate.length());
            }
        }
        return best;
    }

    private static Set<String> candidates(String a, String b) {
        Set<String> all = new HashSet<>(allByMask(a));
        all.addAll(allByMask(b));
        return all;
    }

    /** Whether the candidate appears inside the text in order. */
    public static boolean isSubsequence(String candidate, String text) {
        int j = 0;
        for (int i = 0; i < text.length() && j < candidate.length(); i++) {
            if (text.charAt(i) == candidate.charAt(j)) {
                j++;
            }
        }
        return j == candidate.length();
    }

    /** The number of distinct palindromes of length three that are subsequences, by trying every triple. */
    public static int palindromicThree(String text) {
        Set<String> seen = new HashSet<>();
        for (int i = 0; i < text.length(); i++) {
            for (int j = i + 1; j < text.length(); j++) {
                for (int k = j + 1; k < text.length(); k++) {
                    char first = text.charAt(i);
                    char last = text.charAt(k);
                    if (first == last) {
                        seen.add("" + first + text.charAt(j) + last);
                    }
                }
            }
        }
        return seen.size();
    }
}
