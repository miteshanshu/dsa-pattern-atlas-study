import java.util.Arrays;
import java.util.Objects;

class Solution {
    static void lowercase(String value) {
        Objects.requireNonNull(value, "value");
        for (int i = 0; i < value.length(); i++) {
            if (value.charAt(i) < 'a' || value.charAt(i) > 'z')
                throw new IllegalArgumentException("expected lowercase English letters");
        }
    }
    public boolean isAlienSorted(String[] words, String order) {
        Objects.requireNonNull(words, "words");
        lowercase(order);
        if (order.length() != 26) throw new IllegalArgumentException("alphabet must have 26 letters");
        int[] rank = new int[26];
        Arrays.fill(rank, -1);
        for (int i = 0; i < order.length(); i++) {
            int c = order.charAt(i) - 'a';
            if (rank[c] != -1) throw new IllegalArgumentException("duplicate alphabet letter");
            rank[c] = i;
        }
        for (String word : words) lowercase(word);
        for (int i = 1; i < words.length; i++) {
            String left = words[i - 1], right = words[i];
            int j = 0, common = Math.min(left.length(), right.length());
            while (j < common && left.charAt(j) == right.charAt(j)) j++;
            if (j == common) {
                if (left.length() > right.length()) return false;
            } else if (rank[left.charAt(j) - 'a'] > rank[right.charAt(j) - 'a']) return false;
        }
        return true;
    }
}
