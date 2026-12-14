class Solution {
    private enum State { LEADING, NUMBER }

    /** State-machine parser using only int arithmetic and negative accumulation. */
    public int myAtoi(String text) {
        State state = State.LEADING;
        boolean negative = false;
        int result = 0;
        int limit = -Integer.MAX_VALUE;
        for (int index = 0; index < text.length(); index++) {
            char current = text.charAt(index);
            if (state == State.LEADING) {
                if (current == ' ') continue;
                state = State.NUMBER;
                if (current == '+' || current == '-') {
                    negative = current == '-';
                    limit = negative ? Integer.MIN_VALUE : -Integer.MAX_VALUE;
                    continue;
                }
            }
            if (current < '0' || current > '9') break;
            int digit = current - '0';
            if (result < limit / 10) {
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            result *= 10;
            if (result < limit + digit) {
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            result -= digit;
        }
        return negative ? result : -result;
    }


}
