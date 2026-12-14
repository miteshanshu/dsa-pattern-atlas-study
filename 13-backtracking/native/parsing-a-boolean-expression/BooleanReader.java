/**
 * Parsing A Boolean Expression (LeetCode 1106), standalone: read one value, then let each operator decide
 * from the values its own brackets hold. A short circuit stops reading an and that has already seen false
 * and an or that has already seen true, which is why the reader tracks the position as a field.
 */
public final class BooleanReader {
    private final String text;
    private int position;

    private BooleanReader(String text) {
        this.text = text;
    }

    public static boolean parse(String expression) {
        return new BooleanReader(expression).read();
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

    public static void main(String[] args) {
        System.out.println(parse("&(|(f))"));
        System.out.println(parse("|(f,f,f,t)"));
        System.out.println(parse("!(&(f,t))"));
    }
}
