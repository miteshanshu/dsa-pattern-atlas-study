package atlas.intersect;

/**
 * Problem 415. The two numbers are read from their last digit, one pointer per string, so the
 * pointers start at different positions and each runs out when its own string does.
 */
public final class AddStrings415 {
    private int steps;

    public int steps() {
        return steps;
    }

    public String addStrings(String num1, String num2) {
        steps = 0;
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int carry = 0;
        StringBuilder out = new StringBuilder();
        while (i >= 0 || j >= 0 || carry > 0) {
            int left = i >= 0 ? num1.charAt(i) - '0' : 0;
            int right = j >= 0 ? num2.charAt(j) - '0' : 0;
            int sum = left + right + carry;
            out.append((char) ('0' + sum % 10));
            carry = sum / 10;
            i--;
            j--;
            steps++;
        }
        return out.reverse().toString();
    }
}
