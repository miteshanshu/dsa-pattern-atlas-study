package atlas.window;

/** Standalone solution: count substrings with all five vowels and exactly k consonants as atLeast(k) minus atLeast(k + 1). */
public final class VowelConsonantWindow {
    private static int slot(char c) {
        switch (c) {
            case 'a': return 0;
            case 'e': return 1;
            case 'i': return 2;
            case 'o': return 3;
            case 'u': return 4;
            default: return -1;
        }
    }

    /** Substrings with every vowel and at least m consonants: each right end adds the number of valid starts. */
    private long atLeast(String word, int m) {
        int[] vowels = new int[5];
        int have = 0, consonants = 0, left = 0;
        long total = 0;
        for (int right = 0; right < word.length(); right++) {
            int s = slot(word.charAt(right));
            if (s < 0) consonants++; else if (vowels[s]++ == 0) have++;
            while (have == 5 && consonants >= m) {
                int t = slot(word.charAt(left++));
                if (t < 0) consonants--; else if (--vowels[t] == 0) have--;
            }
            total += left;
        }
        return total;
    }

    public long countOfSubstrings(String word, int k) {
        return atLeast(word, k) - atLeast(word, k + 1);
    }
}
