package atlas.atmask;

/** 318. Maximum Product of Word Lengths. */
public final class Q318 {

    private Q318() {
    }

    public static int maxProduct(String[] words) {
        if (words == null) {
            throw new IllegalArgumentException("missing words");
        }
        if (words.length == 0) {
            throw new IllegalArgumentException("empty words");
        }
        int[] masks = new int[words.length];
        for (int i = 0; i < words.length; i++) {
            if (words[i] == null || words[i].isEmpty()) {
                throw new IllegalArgumentException("empty word at " + i);
            }
            int mask = 0;
            for (int j = 0; j < words[i].length(); j++) {
                char c = words[i].charAt(j);
                if (c < 'a' || c > 'z') {
                    throw new IllegalArgumentException("not a lower-case letter: " + c);
                }
                mask |= 1 << (c - 'a');
            }
            masks[i] = mask;
        }
        int best = 0;
        for (int i = 0; i < words.length; i++) {
            for (int j = i + 1; j < words.length; j++) {
                if ((masks[i] & masks[j]) == 0) {
                    best = Math.max(best, words[i].length() * words[j].length());
                }
            }
        }
        return best;
    }
}
