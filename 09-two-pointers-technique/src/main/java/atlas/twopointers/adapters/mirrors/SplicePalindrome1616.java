package atlas.twopointers.adapters.mirrors;

public final class SplicePalindrome1616 {
    public boolean checkPalindromeFormation(String a, String b) {
        return canJoin(a, b) || canJoin(b, a);
    }

    private boolean canJoin(String prefix, String suffix) {
        int left = 0;
        int right = prefix.length() - 1;
        while (left < right && prefix.charAt(left) == suffix.charAt(right)) {
            left++;
            right--;
        }
        return middleMatches(prefix, left, right) || middleMatches(suffix, left, right);
    }

    private boolean middleMatches(String text, int left, int right) {
        while (left < right) {
            if (text.charAt(left++) != text.charAt(right--)) return false;
        }
        return true;
    }
}
