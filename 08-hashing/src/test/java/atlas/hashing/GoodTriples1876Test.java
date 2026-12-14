package atlas.hashing;
import java.util.HashMap;
import java.util.Map;
class GoodTriples1876Test {
    @org.junit.jupiter.api.Test
    void independentOracleCases() {
        GoodTriples1876 solver = new GoodTriples1876();
        int cases = 0;
        for (int n = 1, count = 3; n <= 10; n++, count *= 3) {
            for (int mask = 0; mask < count; mask++) {
                StringBuilder b = new StringBuilder(); int x = mask;
                for (int i = 0; i < n; i++) { b.append((char)('a' + x % 3)); x /= 3; }
                String s = b.toString(); int expected = 0;
                for (int start = 0; start + 3 <= n; start++) {
                    Map<Character, Integer> frequency = new HashMap<>();
                    for (int j = start; j < start + 3; j++) frequency.merge(s.charAt(j), 1, Integer::sum);
                    if (frequency.size() == 3) expected++;
                }
                if (solver.countGoodSubstrings(s) != expected) throw new AssertionError(s);
                cases++;
            }
        }
        if (solver.countGoodSubstrings("xyzzaz") != 1 || solver.countGoodSubstrings("aababcabc") != 4) throw new AssertionError("official");
        System.out.println("PASS1876 exhaustive lowercase ternary length1..10=" + cases + ";official2");
    }
}
