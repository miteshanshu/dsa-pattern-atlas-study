import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> out = new ArrayList<>();
        collect(s, 0, new ArrayList<>(), out);
        return out;
    }

    private void collect(String s, int start, List<String> sofar, List<List<String>> out) {
        if (start == s.length()) {
            out.add(new ArrayList<>(sofar));
            return;
        }
        for (int end = start + 1; end <= s.length(); end++) {
            if (isPalindrome(s, start, end - 1)) {
                sofar.add(s.substring(start, end));
                collect(s, end, sofar, out);
                sofar.remove(sofar.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
