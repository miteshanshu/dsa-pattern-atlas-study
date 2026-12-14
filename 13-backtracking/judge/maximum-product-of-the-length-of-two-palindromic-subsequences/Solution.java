class Solution {
    public int maxProduct(String s) {
        return step(s, 0, new StringBuilder(), new StringBuilder());
    }

    private int step(String s, int index, StringBuilder first, StringBuilder second) {
        if (index == s.length()) {
            if (!reads(first) || !reads(second)) {
                return 0;
            }
            return first.length() * second.length();
        }
        char letter = s.charAt(index);
        int best = step(s, index + 1, first, second);
        first.append(letter);
        best = Math.max(best, step(s, index + 1, first, second));
        first.setLength(first.length() - 1);
        second.append(letter);
        best = Math.max(best, step(s, index + 1, first, second));
        second.setLength(second.length() - 1);
        return best;
    }

    private boolean reads(CharSequence text) {
        for (int i = 0; i < text.length() / 2; i++) {
            if (text.charAt(i) != text.charAt(text.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}
