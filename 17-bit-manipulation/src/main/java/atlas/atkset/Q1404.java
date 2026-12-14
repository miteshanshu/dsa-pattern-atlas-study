package atlas.atkset;

/** 1404. Number of Steps to Reduce a Number in Binary Representation to One. */
public final class Q1404 {

    private Q1404() {
    }

    /** The steps that halve a binary number, adding one whenever the number is odd. */
    public static int numSteps(String s) {
        if (s == null || s.isEmpty()) {
            throw new IllegalArgumentException("a binary string is required");
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c != '0' && c != '1') {
                throw new IllegalArgumentException("the string is made of zeros and ones");
            }
        }
        int steps = 0;
        int carry = 0;
        int position = s.length() - 1;
        while (position > 0) {
            int bit = (s.charAt(position) - '0') + carry;
            if (bit == 1) {
                steps += 2;
                carry = 1;
            } else {
                steps += 1;
                carry = bit == 2 ? 1 : 0;
            }
            position--;
        }
        return steps + carry;
    }
}
