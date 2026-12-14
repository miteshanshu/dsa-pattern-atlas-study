package atlas.hashing;
import java.util.*;
import atlas.hashing.adapters.equalprefix.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class EqualPrefixPracticeTest {
    @Test void balancedCutsAgainstPartitionOracle() {
        Balanced1221 solver=new Balanced1221();
        assertEquals(4,solver.balancedStringSplit("RLRRLLRLRL"));
        assertEquals(2,solver.balancedStringSplit("RLRRRLLRLL"));
        assertEquals(1,solver.balancedStringSplit("LLLLRRRR"));
        for(int n=0;n<=12;n+=2)for(int bits=0;bits<(1<<n);bits++)if(Integer.bitCount(bits)==n/2){
            StringBuilder b=new StringBuilder();for(int i=0;i<n;i++)b.append((bits&(1<<i))==0?'L':'R');
            String s=b.toString();assertEquals(splitOracle(s,0),solver.balancedStringSplit(s));
        }
        assertThrows(IllegalArgumentException.class,()->solver.balancedStringSplit("LRR"));
        assertThrows(IllegalArgumentException.class,()->solver.balancedStringSplit("LQ"));
        assertThrows(NullPointerException.class,()->solver.balancedStringSplit(null));
    }
    private int splitOracle(String s,int start) {
        if(start==s.length())return 0;
        int best=-1000;
        for(int end=start+1;end<=s.length();end++){
            int left=0,right=0;for(int i=start;i<end;i++)if(s.charAt(i)=='L')left++;else right++;
            if(left==right)best=Math.max(best,1+splitOracle(s,end));
        }
        return best;
    }
    @Test void longestBalanceAgainstEnumeration() {
        Contiguous525 solver=new Contiguous525();Random random=new Random(525819);
        assertEquals(2,solver.findMaxLength(new int[]{0,1}));
        assertEquals(2,solver.findMaxLength(new int[]{0,1,0}));
        assertEquals(6,solver.findMaxLength(new int[]{0,1,1,1,1,1,0,0,0}));
        for(int trial=0;trial<30000;trial++){
            int[] a=new int[random.nextInt(28)];for(int i=0;i<a.length;i++)a[i]=random.nextInt(2);
            int best=0;for(int l=0;l<a.length;l++)for(int r=l;r<a.length;r++){
                int zero=0,one=0;for(int i=l;i<=r;i++)if(a[i]==0)zero++;else one++;
                if(zero==one)best=Math.max(best,r-l+1);
            }
            int[] copy=a.clone();assertEquals(best,solver.findMaxLength(a));assertArrayEquals(copy,a);
        }
        int[] alternating=new int[100000];for(int i=0;i<alternating.length;i++)alternating[i]=i%2;
        assertEquals(100000,solver.findMaxLength(alternating));
        assertThrows(IllegalArgumentException.class,()->solver.findMaxLength(new int[]{-1}));
        assertThrows(NullPointerException.class,()->solver.findMaxLength(null));
    }
    @Test void awesomeAgainstOddFrequencyEnumeration() {
        Awesome1542 solver=new Awesome1542();Random random=new Random(1542819);
        assertEquals(5,solver.longestAwesome("3242415"));
        assertEquals(1,solver.longestAwesome("12345678"));
        assertEquals(6,solver.longestAwesome("213123"));
        for(int trial=0;trial<30000;trial++){
            StringBuilder b=new StringBuilder();for(int i=random.nextInt(28);i>0;i--)b.append((char)('0'+random.nextInt(10)));
            String s=b.toString();int best=0;
            for(int l=0;l<s.length();l++){
                int[] frequency=new int[10];
                for(int r=l;r<s.length();r++){
                    frequency[s.charAt(r)-'0']++;int odd=0;for(int f:frequency)if(f%2!=0)odd++;
                    if(odd<=1)best=Math.max(best,r-l+1);
                }
            }
            assertEquals(best,solver.longestAwesome(s));
        }
        assertEquals(100000,solver.longestAwesome("7".repeat(100000)));
        assertThrows(IllegalArgumentException.class,()->solver.longestAwesome("a"));
        assertThrows(IllegalArgumentException.class,()->solver.longestAwesome("١"));
        assertThrows(NullPointerException.class,()->solver.longestAwesome(null));
    }
}
