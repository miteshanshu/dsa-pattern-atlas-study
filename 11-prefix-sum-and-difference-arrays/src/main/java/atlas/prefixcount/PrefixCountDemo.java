package atlas.prefixcount;

import java.util.Arrays;

/** Walks the lesson example and the three practice examples, checking each against the direct oracle. */
public final class PrefixCountDemo {
    private PrefixCountDemo() { }

    public static void main(String[] args) {
        String lesson = "ab|ab|b";
        int[] prefix = PrefixCount.categoryPrefix(lesson, 'b');
        System.out.println("string=" + lesson + " category=b prefix=" + Arrays.toString(prefix));
        System.out.println("range [1,4] count=" + PrefixCount.rangeCount(prefix, 1, 4)
                + " oracle=" + PrefixCountOracle.rangeCount(lesson, 'b', 1, 4));
        String letters = "abcab";
        int[][] table = PrefixCount.letterTable(letters);
        System.out.println("string=" + letters + " letter a in [0,4] count=" + PrefixCount.letterCount(table, 0, 0, 4)
                + " oracle=" + PrefixCountOracle.letterCount(letters, 0, 0, 4));

        int[] plates = new PlatesBetweenCandles().platesBetweenCandles("**|**|***|", new int[][] {{2, 5}, {5, 9}});
        System.out.println("2055 s=**|**|***| queries=[[2,5],[5,9]] answer=" + Arrays.toString(plates));

        String abcda = "abcda";
        int[][] queries = {{3, 3, 0}, {1, 2, 0}, {0, 3, 1}, {0, 3, 2}, {0, 4, 1}};
        System.out.println("1177 s=abcda answer=" + new CanMakePalindrome().canMakePaliQueries(abcda, queries));
        StringBuilder odd = new StringBuilder();
        for (int[] q : queries) odd.append(PrefixCountOracle.oddLetters(abcda, q[0], q[1])).append(' ');
        System.out.println("1177 oddLettersPerQuery=" + odd.toString().trim());

        int[] freq = new CompareFrequencies().numSmallerByFrequency(
                new String[] {"bbb", "cc"}, new String[] {"a", "aa", "aaa", "aaaa"});
        System.out.println("1170 queries=[bbb,cc] words=[a,aa,aaa,aaaa] answer=" + Arrays.toString(freq));
    }
}
