package atlas.twopointers.adapters.convergence;

public final class Reverse344 {
    public void reverseString(char[] s) {
        java.util.Objects.requireNonNull(s, "s");
        for (int left = 0, right = s.length - 1; left < right; left++, right--) {
            char old = s[left]; s[left] = s[right]; s[right] = old;
        }
    }
}
