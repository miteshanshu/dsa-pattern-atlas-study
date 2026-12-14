package atlas.twopointers;
import static org.junit.jupiter.api.Assertions.*;
import atlas.twopointers.adapters.reversal.Reversal541;
import atlas.twopointers.adapters.reversal.Words151;
import java.util.*;
import org.junit.jupiter.api.Test;
class ReversalPracticeTest {
    @Test void officialExamplesHaveExactReturnContracts() {
        Reversal541 block=new Reversal541(); Words151 words=new Words151();
        assertEquals("bacdfeg",block.reverseStr("abcdefg",2));
        assertEquals("bacd",block.reverseStr("abcd",2));
        assertEquals("blue is sky the",words.reverseWords("the sky is blue"));
        assertEquals("world hello",words.reverseWords("  hello world  "));
        assertEquals("example good a",words.reverseWords("a good   example"));
    }
    @Test void packagedNativeBodiesMatchIndependentOracles() {
        Reversal541 block=new Reversal541(); Words151 words=new Words151(); Random r=new Random(908);
        for(int z=0;z<3000;z++){
            int n=1+r.nextInt(200),k=1+r.nextInt(10000);char[] a=new char[n];
            for(int i=0;i<n;i++)a[i]=(char)('a'+r.nextInt(26));
            String s=new String(a),actual=block.reverseStr(s,k);char[] expected=new char[n];
            for(int i=0;i<n;i++){long base=i/(2L*k)*(2L*k),offset=i-base;int source=offset<k?(int)(base+Math.min((long)k,n-base)-1-offset):i;expected[i]=a[source];}
            assertEquals(new String(expected),actual);
            for(int i=0;i<n;i++)if(r.nextInt(3)==0)a[i]=' ';
            a[r.nextInt(n)]='a';s=new String(a);
            List<String> parts=new ArrayList<>();for(String p:s.split(" ",-1))if(!p.isEmpty())parts.add(p);Collections.reverse(parts);
            assertEquals(String.join(" ",parts),words.reverseWords(s));
        }
    }
    @Test void unitPoliciesAndGeneralizedBoundariesStayExplicit() {
        assertEquals("dcba",new Reversal541().reverseStr("abcd",Integer.MAX_VALUE));
        assertEquals("",new Words151().reverseWords("  "));
        assertEquals("x Ab",new Words151().reverseWords("Ab x"));
    }
}
