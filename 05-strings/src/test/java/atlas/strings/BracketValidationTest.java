package atlas.strings;

import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BracketValidationTest {
    // Independent repeated string replacement, no stack or expected-closer helper.
    private static boolean oracle(String value) {
        String previous;
        do { previous = value; value = value.replace("()", "").replace("[]", "").replace("{}", ""); }
        while (!value.equals(previous));
        return value.isEmpty();
    }
    @Test void exhaustiveSixSymbolStringsThroughSeven() {
        char[] alphabet = {'(', ')', '[', ']', '{', '}'};
        for (int length=0;length<=7;length++) {
            int limit=(int)Math.pow(6,length);
            for(int code=0;code<limit;code++) {
                char[] a=new char[length];int n=code;
                for(int i=0;i<length;i++){a[i]=alphabet[n%6];n/=6;}
                String s=new String(a);boolean expected=oracle(s);
                assertEquals(expected,BracketValidation.byDeletion(s));
                assertEquals(expected,BracketValidation.byDeque(s));
                assertEquals(expected,BracketValidation.byArray(s));
            }
        }
    }
    @Test void randomLongerInputsAndTypedNesting() {
        Random random=new Random(517);char[] alphabet="()[]{}".toCharArray();
        for(int trial=0;trial<600;trial++) {
            StringBuilder s=new StringBuilder();
            for(int i=0,n=random.nextInt(200);i<n;i++)s.append(alphabet[random.nextInt(6)]);
            boolean expected=oracle(s.toString());
            assertEquals(expected,BracketValidation.byDeque(s.toString()));
            assertEquals(expected,BracketValidation.byArray(s.toString()));
            assertEquals(expected,BracketValidation.byDeletion(s.toString()));
        }
        assertTrue(BracketValidation.byDeque("{[()]}([]{})"));
        assertFalse(BracketValidation.byDeque("([)]"));
        assertFalse(BracketValidation.byDeque(")("));
        assertFalse(BracketValidation.byDeque("(("));
    }
    @Test void nonBracketCodeUnitsAreRejectedRatherThanSkipped() {
        for(String s:new String[]{"a","(a)"," ","\u0000","\ud83d\ude00","(\ud800)"}) {
            assertFalse(BracketValidation.byDeque(s));
            assertFalse(BracketValidation.byArray(s));
            assertFalse(BracketValidation.byDeletion(s));
        }
    }
    @Test void nullAndEmptyContracts() {
        assertTrue(BracketValidation.byDeque(""));assertTrue(BracketValidation.byArray(""));assertTrue(BracketValidation.byDeletion(""));
        assertEquals("",BracketValidation.removeOuter(""));
        assertThrows(NullPointerException.class,()->BracketValidation.byDeque(null));
        assertThrows(NullPointerException.class,()->BracketValidation.byArray(null));
        assertThrows(NullPointerException.class,()->BracketValidation.byDeletion(null));
        assertThrows(NullPointerException.class,()->BracketValidation.removeOuter(null));
    }
    @Test void official20Examples() {
        for(String s:new String[]{"()","()[]{}","([])"})assertTrue(BracketJudge.isValid(s));
        for(String s:new String[]{"(]","([)]"})assertFalse(BracketJudge.isValid(s));
    }
    @Test void official1021Examples() {
        assertEquals("()()()",BracketJudge.removeOuterParentheses("(()())(())"));
        assertEquals("()()()()(())",BracketJudge.removeOuterParentheses("(()())(())(()(()))"));
        assertEquals("",BracketJudge.removeOuterParentheses("()()"));
    }
    @Test void exhaustiveSingleTypeValidPrimitiveDecompositions() {
        for(int length=0;length<=14;length++)for(int code=0;code<(1<<length);code++) {
            StringBuilder s=new StringBuilder();for(int i=0;i<length;i++)s.append((code&(1<<i))==0?'(':')');
            String value=s.toString();if(!oracle(value))continue;
            StringBuilder expected=new StringBuilder();int balance=0,start=0;
            for(int i=0;i<length;i++) {
                balance+=value.charAt(i)=='('?1:-1;
                if(balance==0){expected.append(value,start+1,i);start=i+1;}
            }
            assertEquals(expected.toString(),BracketValidation.removeOuter(value));
        }
    }
    @Test void outerRejectsMalformedOrMixedAlphabet() {
        for(String s:new String[]{")(","(()","())","[]","(x)"})assertThrows(IllegalArgumentException.class,()->BracketValidation.removeOuter(s));
    }
    @Test void officialBoundsAndDeepNesting() {
        String deep="(".repeat(5000)+")".repeat(5000);
        assertTrue(BracketJudge.isValid(deep));assertTrue(BracketValidation.byArray(deep));
        assertFalse(BracketJudge.isValid("(".repeat(10000)));
        assertEquals("(".repeat(49999)+")".repeat(49999),BracketJudge.removeOuterParentheses("(".repeat(50000)+")".repeat(50000)));
        assertThrows(IllegalArgumentException.class,()->BracketJudge.isValid(""));
        assertThrows(IllegalArgumentException.class,()->BracketJudge.isValid("a"));
        assertThrows(IllegalArgumentException.class,()->BracketJudge.isValid("(".repeat(10001)));
        assertThrows(IllegalArgumentException.class,()->BracketJudge.removeOuterParentheses(""));
        assertThrows(IllegalArgumentException.class,()->BracketJudge.removeOuterParentheses("()".repeat(50001)));
    }
}
