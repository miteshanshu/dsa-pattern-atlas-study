class Solution {
    private String text;
    private int position;

    public boolean parseBoolExpr(String expression) {
        text = expression;
        position = 0;
        return read();
    }

    private boolean read() {
        char letter = text.charAt(position++);
        if (letter == 't') {
            return true;
        }
        if (letter == 'f') {
            return false;
        }
        if (letter == '!') {
            position++;
            boolean inner = read();
            position++;
            return !inner;
        }
        position++;
        boolean answer = letter == '&';
        while (true) {
            boolean inner = read();
            if (letter == '&') {
                answer = answer && inner;
            } else {
                answer = answer || inner;
            }
            char next = text.charAt(position++);
            if (next == ')') {
                return answer;
            }
        }
    }
}
