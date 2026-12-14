package atlas.hashing;
import atlas.hashing.PolynomialHash;
import java.util.*;
import java.math.BigInteger;

public final class RollingHashCoreChecks {
    static long checks;
    public static void run() {
        Random r = new Random(817);
        char[] alphabet = {0, 'a', 'b', '\uD83D', '\uDE00', '\uFFFF'};
        for (int round = 0; round < 7000; round++) {
            StringBuilder b = new StringBuilder();
            int n = r.nextInt(31);
            for (int i=0;i<n;i++) b.append(alphabet[r.nextInt(alphabet.length)]);
            String s=b.toString();
            for (long[] setting : new long[][]{{1,2},{2,3},{3,7},{65537,1000000007},{1000000008,1000000009}}) {
                long base=setting[0],mod=setting[1];
                PolynomialHash.Prefix p=new PolynomialHash.Prefix(s,base,mod);
                for(int width=0;width<=n;width++) {
                    long[] windows=PolynomialHash.windows(s,width,base,mod);
                    for(int start=0;start+width<=n;start++) {
                        BigInteger expected=BigInteger.ZERO,M=BigInteger.valueOf(mod),B=BigInteger.valueOf(base);
                        for(int k=start;k<start+width;k++) expected=expected.multiply(B).add(BigInteger.valueOf(s.charAt(k)+1L)).mod(M);
                        long x=expected.longValueExact();
                        if(p.hash(start,start+width)!=x||windows[start]!=x||PolynomialHash.direct(s,start,start+width,base,mod)!=x)throw new AssertionError("hash");
                        checks++;
                    }
                }
                for(int j=0;j<15;j++) {
                    int a=r.nextInt(n+1),len=r.nextInt(n-a+1),c=r.nextInt(n-len+1);
                    if(p.equalRanges(a,c,len)!=s.regionMatches(a,s,c,len))throw new AssertionError("equal");
                    String pattern=j%2==0?s.substring(a,a+len):"abc";
                    if(PolynomialHash.firstIndex(s,pattern,base,mod)!=s.indexOf(pattern))throw new AssertionError("search");
                    checks+=2;
                }
            }
        }
        if(PolynomialHash.firstIndex("aacc","cc",1,2)!=2||PolynomialHash.firstIndex("aa","cc",1,2)!=-1)throw new AssertionError("collision");
        PolynomialHash.Prefix p=new PolynomialHash.Prefix("abc");
        rejects(()->p.hash(-1,2));rejects(()->p.hash(2,1));rejects(()->p.hash(0,4));
        rejects(()->p.equalRanges(Integer.MAX_VALUE,0,2));rejects(()->p.equalRanges(0,0,-1));
        rejects(()->new PolynomialHash.Prefix("a",0,7));rejects(()->new PolynomialHash.Prefix("a",7,7));
        rejects(()->PolynomialHash.windows("a",-1,1,2));rejects(()->PolynomialHash.windows("a",2,1,2));
        rejects(()->PolynomialHash.firstIndex(null,""));rejects(()->PolynomialHash.firstIndex("",null));
        System.out.println("independent BigInteger/range/window/exact checks="+checks);
    }
    static void rejects(Runnable f){try{f.run();throw new AssertionError("accepted invalid");}catch(IllegalArgumentException|IndexOutOfBoundsException|NullPointerException expected){checks++;}}
}
