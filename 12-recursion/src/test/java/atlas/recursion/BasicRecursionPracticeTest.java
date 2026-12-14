package atlas.recursion;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class BasicRecursionPracticeTest {
    private static int baseSum(int n, int k) {
        int total = 0;
        for (int rest = n; rest > 0; rest /= k) total += rest % k;
        return total;
    }

    private static String say(int n) {
        String s = "1";
        for (int i = 2; i <= n; i++) {
            StringBuilder b = new StringBuilder();
            for (int j = 0; j < s.length(); ) {
                int e = j;
                while (e < s.length() && s.charAt(e) == s.charAt(j)) e++;
                b.append(e - j).append(s.charAt(j));
                j = e;
            }
            s = b.toString();
        }
        return s;
    }

    private static String bits(int n) {
        String s = "0";
        for (int i = 2; i <= n; i++) {
            StringBuilder flipped = new StringBuilder();
            for (int j = s.length() - 1; j >= 0; j--) flipped.append(s.charAt(j) == '0' ? '1' : '0');
            s = s + "1" + flipped;
        }
        return s;
    }

    @Test
    void officialExamples() {
        assertEquals(9, new SumDigitsBaseK().sumBase(34, 6));
        assertEquals(1, new SumDigitsBaseK().sumBase(10, 10));
        assertEquals("1211", new CountAndSay().countAndSay(4));
        assertEquals("1", new CountAndSay().countAndSay(1));
        assertEquals('0', new KthBit().findKthBit(3, 1));
        assertEquals('1', new KthBit().findKthBit(4, 11));
        assertEquals("0111001", bits(3));
        assertEquals("011100110110001", bits(4));
    }

    @Test
    void sumBaseMatchesTheLoopOverTheWholeRange() {
        for (int n = 1; n <= 100; n++) {
            for (int k = 2; k <= 10; k++) {
                assertEquals(baseSum(n, k), new SumDigitsBaseK().sumBase(n, k));
            }
        }
    }

    @Test
    void countAndSayMatchesTheLoopForEveryN() {
        for (int n = 1; n <= 30; n++) assertEquals(say(n), new CountAndSay().countAndSay(n));
        assertEquals(4462, new CountAndSay().countAndSay(30).length());
    }

    @Test
    void kthBitMatchesTheBuiltStringForEveryNAndK() {
        for (int n = 1; n <= 12; n++) {
            String s = bits(n);
            assertEquals((1 << n) - 1, s.length());
            for (int k = 1; k <= s.length(); k++) assertEquals(s.charAt(k - 1), new KthBit().findKthBit(n, k));
        }
        assertEquals('1', new KthBit().findKthBit(20, (1 << 19)));
    }
}
