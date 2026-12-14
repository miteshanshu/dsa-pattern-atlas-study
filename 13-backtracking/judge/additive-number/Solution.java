import java.math.BigInteger;

class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();
        for (int first = 1; first <= n - 2; first++) {
            if (first > 1 && num.charAt(0) == '0') {
                break;
            }
            for (int second = first + 1; second <= n - 1; second++) {
                if (second - first > 1 && num.charAt(first) == '0') {
                    break;
                }
                BigInteger a = new BigInteger(num.substring(0, first));
                BigInteger b = new BigInteger(num.substring(first, second));
                if (matches(num, second, a, b)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean matches(String num, int start, BigInteger a, BigInteger b) {
        if (start == num.length()) {
            return true;
        }
        String spelled = a.add(b).toString();
        if (!num.startsWith(spelled, start)) {
            return false;
        }
        return matches(num, start + spelled.length(), b, a.add(b));
    }
}
