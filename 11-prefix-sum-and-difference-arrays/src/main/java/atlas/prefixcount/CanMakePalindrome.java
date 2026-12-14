package atlas.prefixcount;

import java.util.ArrayList;
import java.util.List;

/** Standalone solution: 26 prefix count rows, then odd letters in the range decide the replacements needed. */
public final class CanMakePalindrome {
    public List<Boolean> canMakePaliQueries(String s, int[][] queries) {
        int n = s.length();
        int[][] table = new int[26][n + 1];
        for (int i = 0; i < n; i++) {
            for (int c = 0; c < 26; c++) table[c][i + 1] = table[c][i];
            table[s.charAt(i) - 'a'][i + 1]++;
        }
        List<Boolean> answer = new ArrayList<>(queries.length);
        for (int[] q : queries) {
            int odd = 0;
            for (int c = 0; c < 26; c++) odd += (table[c][q[1] + 1] - table[c][q[0]]) & 1;
            answer.add(odd / 2 <= q[2]);
        }
        return answer;
    }
}
