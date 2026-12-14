package atlas.window;

/** Standalone solution under the official nonempty English-letter contract. */
public final class UniformReplacements {
    public int characterReplacement(String s, int k) {
        int[] counts = new int[26];
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            counts[s.charAt(right) - 'A']++;
            int maximum = maximum(counts);
            while (right + 1 - left - maximum > k) {
                counts[s.charAt(left++) - 'A']--;
                maximum = maximum(counts);
            }
            int length = right + 1 - left;
            if (length > best) best = length;
        }
        return best;
    }

    private static int maximum(int[] counts) {
        int result = 0;
        for (int count : counts) if (count > result) result = count;
        return result;
    }
}
