package atlas.hashing;

/** LeetCode1876 lowercase English input; count positions, not distinct strings. */
public final class GoodTriples1876 {
    public int countGoodSubstrings(String s) {
        int answer = 0;
        for (int end = 2; end < s.length(); end++) {
            char a = s.charAt(end - 2), b = s.charAt(end - 1), c = s.charAt(end);
            if (a != b && b != c && a != c) answer++;
        }
        return answer;
    }
}
