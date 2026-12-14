package atlas.hashing;

import atlas.hashing.nativeadapters.EarliestPivot724;
import atlas.hashing.nativeadapters.EarliestBalance525;
import atlas.hashing.nativeadapters.EarliestAwesome1542;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EarliestStatePracticeTest {
    private static int pivot(int[] a) {
        for (int i = 0; i < a.length; i++) {
            BigInteger left = BigInteger.ZERO, right = BigInteger.ZERO;
            for (int j = 0; j < i; j++) left = left.add(BigInteger.valueOf(a[j]));
            for (int j = i + 1; j < a.length; j++) right = right.add(BigInteger.valueOf(a[j]));
            if (left.equals(right)) return i;
        }
        return -1;
    }
    private static int balanced(int[] a) {
        int best = 0;
        for (int left = 0; left < a.length; left++) {
            int zero = 0, one = 0;
            for (int right = left; right < a.length; right++) {
                if (a[right] == 0) zero++; else one++;
                if (zero == one) best = Math.max(best, right - left + 1);
            }
        }
        return best;
    }
    private static int awesome(String s) {
        int best = 0;
        for (int left = 0; left < s.length(); left++) {
            int[] count = new int[10];
            for (int right = left; right < s.length(); right++) {
                count[s.charAt(right) - '0']++;
                int odd = 0;
                for (int frequency : count) if (frequency % 2 != 0) odd++;
                if (odd <= 1) best = Math.max(best, right - left + 1);
            }
        }
        return best;
    }
    @Test void officialExamplesAndDomainChecks() {
        var p = new EarliestPivot724();var b = new EarliestBalance525();var a = new EarliestAwesome1542();
        assertEquals(3,p.pivotIndex(new int[]{1,7,3,6,5,6}));
        assertEquals(-1,p.pivotIndex(new int[]{1,2,3}));
        assertEquals(0,p.pivotIndex(new int[]{2,1,-1}));
        assertEquals(2,b.findMaxLength(new int[]{0,1}));
        assertEquals(2,b.findMaxLength(new int[]{0,1,0}));
        assertEquals(6,b.findMaxLength(new int[]{0,1,1,1,1,1,0,0,0}));
        assertEquals(5,a.longestAwesome("3242415"));assertEquals(1,a.longestAwesome("12345678"));
        assertEquals(6,a.longestAwesome("213123"));
        assertEquals(-1,p.pivotIndex(new int[0]));assertEquals(0,b.findMaxLength(new int[0]));assertEquals(0,a.longestAwesome(""));
        assertThrows(NullPointerException.class,()->p.pivotIndex(null));
        assertThrows(NullPointerException.class,()->b.findMaxLength(null));
        assertThrows(NullPointerException.class,()->a.longestAwesome(null));
        assertThrows(IllegalArgumentException.class,()->b.findMaxLength(new int[]{0,1,2}));
        assertThrows(IllegalArgumentException.class,()->a.longestAwesome("00x"));
        assertThrows(IllegalArgumentException.class,()->a.longestAwesome("١"));
    }
    @Test void fullIntPivotsAndInputPreservation() {
        var solver = new EarliestPivot724();var random = new Random(808724);
        for (int trial=0;trial<2000;trial++) {
            int[] a=random.ints(random.nextInt(15)).toArray(),before=a.clone();
            assertEquals(pivot(a),solver.pivotIndex(a));assertArrayEquals(before,a);
        }
        assertEquals(0,solver.pivotIndex(new int[]{Integer.MAX_VALUE,Integer.MIN_VALUE,1,Integer.MAX_VALUE}));
        assertEquals(0,solver.pivotIndex(new int[10000]));
    }
    @Test void exhaustiveBinaryBalances() {
        var solver = new EarliestBalance525();
        for(int n=0;n<=10;n++) for(int mask=0;mask<(1<<n);mask++) {
            int[] a=new int[n];for(int i=0;i<n;i++)a[i]=(mask>>>i)&1;
            int[] before=a.clone();assertEquals(balanced(a),solver.findMaxLength(a));assertArrayEquals(before,a);
        }
        int[] a=new int[100000];Arrays.fill(a,50000,100000,1);assertEquals(100000,solver.findMaxLength(a));
        assertEquals(0,solver.findMaxLength(new int[100000]));
    }
    @Test void exhaustiveTernaryDigitStringsAndWideAlphabet() {
        var solver = new EarliestAwesome1542();
        for(int n=0;n<=8;n++) {
            int limit=1;for(int i=0;i<n;i++)limit*=3;
            for(int mask=0;mask<limit;mask++) {
                char[] a=new char[n];int state=mask;
                for(int i=0;i<n;i++){a[i]=(char)('0'+state%3);state/=3;}
                String s=new String(a);assertEquals(awesome(s),solver.longestAwesome(s));
            }
        }
        Random random=new Random(8081542);
        for(int trial=0;trial<2000;trial++) {
            StringBuilder s=new StringBuilder();int n=random.nextInt(25);
            for(int i=0;i<n;i++)s.append((char)('0'+random.nextInt(10)));
            assertEquals(awesome(s.toString()),solver.longestAwesome(s.toString()));
        }
        assertEquals(100000,solver.longestAwesome("9".repeat(100000)));
        assertEquals(100000,solver.longestAwesome("0123456789".repeat(10000)));
    }
}
