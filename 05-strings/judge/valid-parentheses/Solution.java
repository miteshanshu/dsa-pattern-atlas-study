import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public boolean isValid(String s) {
        Deque<Character> expected=new ArrayDeque<>();
        for(int i=0;i<s.length();i++) {
            char c=s.charAt(i);
            if(c=='(')expected.push(')');
            else if(c=='[')expected.push(']');
            else if(c=='{')expected.push('}');
            else if(expected.isEmpty()||expected.pop()!=c)return false;
        }
        return expected.isEmpty();
    }
}
