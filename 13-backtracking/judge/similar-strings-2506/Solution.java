import java.util.Arrays;

/** Exact judge adapter: sort the letters of every word, drop the repeats to make a key, and count the pairs of equal keys. */
class Solution {
    public int countPairs(String[] words) {
        String[] keys = new String[words.length];
        for (int i = 0; i < words.length; i++) keys[i] = key(words[i]);
        int total = 0;
        for (int i = 0; i < keys.length; i++) {
            for (int j = i + 1; j < keys.length; j++) if (keys[i].equals(keys[j])) total++;
        }
        return total;
    }

    private String key(String word) {
        char[] letters = word.toCharArray();
        Arrays.sort(letters);
        StringBuilder key = new StringBuilder();
        for (int i = 0; i < letters.length; i++) if (i == 0 || letters[i] != letters[i - 1]) key.append(letters[i]);
        return key.toString();
    }
}
