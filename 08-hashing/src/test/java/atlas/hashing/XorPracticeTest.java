package atlas.hashing;

import atlas.hashing.nativeadapters.XorDecode1720;
import atlas.hashing.nativeadapters.XorBeautiful2588;
import atlas.hashing.nativeadapters.EarliestAwesome1542;
import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class XorPracticeTest {
    @Test void decodingRestoresEveryAdjacentEquationWithoutChangingInput() {
        XorDecode1720 s=new XorDecode1720();
        assertArrayEquals(new int[]{1,0,2,1},s.decode(new int[]{1,2,3},1));
        assertArrayEquals(new int[]{4,2,0,7,4},s.decode(new int[]{6,2,7,3},4));
        Random r=new Random(1720809);
        for(int t=0;t<5000;t++){
            int[] encoded=new int[r.nextInt(15)];for(int i=0;i<encoded.length;i++)encoded[i]=r.nextInt(100001);
            int first=r.nextInt(100001);int[] before=encoded.clone(),got=s.decode(encoded,first);
            assertEquals(first,got[0]);assertEquals(encoded.length+1,got.length);
            for(int i=0;i<encoded.length;i++)assertEquals(encoded[i],got[i]^got[i+1]);
            assertArrayEquals(before,encoded);
        }
        assertThrows(NullPointerException.class,()->s.decode(null,0));
        assertThrows(IllegalArgumentException.class,()->s.decode(new int[]{-1},0));
        assertThrows(IllegalArgumentException.class,()->s.decode(new int[0],-1));
    }
    @Test void beautifulUsesEvenColumnCountsNotNumericSum() {
        XorBeautiful2588 s=new XorBeautiful2588();
        assertEquals(2,s.beautifulSubarrays(new int[]{4,3,1,2,4}));
        assertEquals(0,s.beautifulSubarrays(new int[]{1,10,4}));
        assertEquals(5_000_050_000L,s.beautifulSubarrays(new int[100000]));
        Random r=new Random(2588809);
        for(int t=0;t<4000;t++){
            int[] a=new int[r.nextInt(10)];for(int i=0;i<a.length;i++)a[i]=r.nextInt(32);
            long want=0;for(int l=0;l<a.length;l++)for(int end=l;end<a.length;end++){
                boolean even=true;for(int divisor=1;divisor<=32;divisor*=2){int ones=0;for(int i=l;i<=end;i++)ones+=(a[i]/divisor)%2;if(ones%2!=0){even=false;break;}}
                if(even)want++;
            }
            int[] before=a.clone();assertEquals(want,s.beautifulSubarrays(a));assertArrayEquals(before,a);
        }
        assertEquals(0,s.beautifulSubarrays(new int[0]));
        assertThrows(NullPointerException.class,()->s.beautifulSubarrays(null));
        assertThrows(IllegalArgumentException.class,()->s.beautifulSubarrays(new int[]{-1}));
    }
    @Test void reusedAwesomeMatchesExplicitDigitFrequencies() {
        EarliestAwesome1542 s=new EarliestAwesome1542();
        assertEquals(5,s.longestAwesome("3242415"));assertEquals(1,s.longestAwesome("12345678"));assertEquals(6,s.longestAwesome("213123"));
        Random random=new Random(1542809);
        for(int t=0;t<5000;t++){
            StringBuilder b=new StringBuilder();for(int i=random.nextInt(15);i>0;i--)b.append(random.nextInt(10));String text=b.toString();int want=0;
            for(int l=0;l<text.length();l++)for(int end=l;end<text.length();end++){int[] counts=new int[10];for(int i=l;i<=end;i++)counts[text.charAt(i)-'0']++;int odd=0;for(int c:counts)odd+=c%2;if(odd<=1)want=Math.max(want,end-l+1);}
            assertEquals(want,s.longestAwesome(text));
        }
        assertEquals(0,s.longestAwesome(""));assertThrows(NullPointerException.class,()->s.longestAwesome(null));assertThrows(IllegalArgumentException.class,()->s.longestAwesome("a"));
    }
}
