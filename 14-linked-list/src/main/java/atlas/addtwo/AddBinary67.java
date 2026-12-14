package atlas.addtwo;

/** LeetCode 67. Add Binary: the same carry, read from the right ends of two strings. */
public final class AddBinary67 {
    public String addBinary(String a, String b) {
        StringBuilder out = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry != 0) {
            int sum = carry;
            if (i >= 0) {
                sum += a.charAt(i--) - '0';
            }
            if (j >= 0) {
                sum += b.charAt(j--) - '0';
            }
            out.append((char) ('0' + sum % 2));
            carry = sum / 2;
        }
        return out.reverse().toString();
    }
}
