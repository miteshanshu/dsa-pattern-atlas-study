package atlas.hashing;

import atlas.hashing.IsomorphicTokens;
import java.util.*;

class IsomorphicTokensTest {
    private static void require(boolean b) { if (!b) throw new AssertionError(); }
    private static int[] sequence(int code, int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) { a[i] = code % 3 - 1; code /= 3; }
        return a;
    }
    private static void check(int[] a, int[] b) {
        int[] beforeA = a.clone(), beforeB = b.clone();
        boolean expected = IsomorphicTokens.byPositionPairs(a, b);
        require(expected == IsomorphicTokens.byBidirectionalMaps(a, b));
        require(expected == IsomorphicTokens.byPreviousPositions(a, b));
        require(expected == Arrays.equals(IsomorphicTokens.canonicalPattern(a), IsomorphicTokens.canonicalPattern(b)));
        require(expected == IsomorphicTokens.byBidirectionalMaps(b, a));
        Optional<Map<Integer,Integer>> witness = IsomorphicTokens.mapping(a, b);
        require(expected == witness.isPresent());
        if (witness.isPresent()) {
            Map<Integer,Integer> m = witness.orElseThrow();
            require(new HashSet<>(m.values()).size() == m.size());
            for (int i = 0; i < a.length; i++) require(m.get(a[i]).intValue() == b[i]);
            try { m.put(17, 28); throw new AssertionError(); } catch (UnsupportedOperationException ok) { }
        }
        require(Arrays.equals(a, beforeA) && Arrays.equals(b, beforeB));
    }
    @org.junit.jupiter.api.Test
    void independentOracleCases() {
        int cases = 0, size = 1;
        for (int n = 0; n <= 6; n++) {
            for (int a = 0; a < size; a++) for (int b = 0; b < size; b++) {
                check(sequence(a,n), sequence(b,n)); cases++;
            }
            size *= 3;
        }
        Random rnd = new Random(81420589030L);
        int[] pool = {Integer.MIN_VALUE, Integer.MAX_VALUE, -1, 0, 1, 128, 1000000};
        for (int k = 0; k < 20000; k++) {
            int[] a = new int[rnd.nextInt(100)], b = new int[a.length];
            for (int i = 0; i < a.length; i++) { a[i] = pool[rnd.nextInt(pool.length)]; b[i] = pool[rnd.nextInt(pool.length)]; }
            check(a,b); cases++;
        }
        check(new int[]{1}, new int[]{});
        require(IsomorphicTokens.byUtf16Units("egg", "add"));
        require(!IsomorphicTokens.byUtf16Units("ab", "xx"));
        String faces = "\uD83D\uDE00\uD83D\uDE42";
        require(!IsomorphicTokens.byUtf16Units(faces, "ab"));
        require(IsomorphicTokens.byDecodedCodePoints(faces, "ab"));
        require(IsomorphicTokens.byDecodedCodePoints("\uD800\uD800b", "aab"));
        require(IsomorphicTokens.byUtf16Units("\u0000a\u0000", "bcb"));
        int[] longA = new int[500000], longB = new int[500000];
        for (int i = 0; i < longA.length; i++) { longA[i] = i % 999; longB[i] = Integer.MAX_VALUE - i % 999; }
        require(IsomorphicTokens.byBidirectionalMaps(longA, longB));
        require(IsomorphicTokens.byPreviousPositions(longA, longB));
        int[] pattern = IsomorphicTokens.canonicalPattern(new int[]{4, 7, 4}); pattern[0] = 9;
        require(Arrays.equals(new int[]{0,1,0}, IsomorphicTokens.canonicalPattern(new int[]{4,7,4})));
        Optional<Map<Integer,Integer>> saved = IsomorphicTokens.mapping(new int[]{4}, new int[]{7});
        require(saved.orElseThrow().equals(Map.of(4,7)));
        int nullChecks = 0;
        for (Runnable r : List.<Runnable>of(
                () -> IsomorphicTokens.byPositionPairs(null,new int[0]),
                () -> IsomorphicTokens.mapping(new int[0],null),
                () -> IsomorphicTokens.byBidirectionalMaps(null,new int[0]),
                () -> IsomorphicTokens.byPreviousPositions(new int[0],null),
                () -> IsomorphicTokens.canonicalPattern(null),
                () -> IsomorphicTokens.byUtf16Units(null,""),
                () -> IsomorphicTokens.byDecodedCodePoints("",null))) {
            try { r.run(); throw new AssertionError(); } catch (NullPointerException ok) { nullChecks++; }
        }
        System.out.println(cases + " exhaustive/random token pairs,500000tokens,immutable witnesses,detachment,UTF16/decoded units,unpaired surrogates," + nullChecks + "null checks passed");
    }
}
