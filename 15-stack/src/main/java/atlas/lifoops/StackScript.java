package atlas.lifoops;

/**
 * Replays a script of push, pop and peek calls against any stack.
 * A pop or a peek on an empty stack has no value, so it records NO_VALUE and changes nothing,
 * which is the guarded form of the call rather than the throwing one.
 */
public final class StackScript {
    public static final int NO_VALUE = Integer.MIN_VALUE;

    private StackScript() {
    }

    /** The answers to every pop and every peek in the script, in order. */
    public static int[] answers(String script, LifoOps stack) {
        String[] tokens = script.trim().split("\\s+");
        int[] answers = new int[tokens.length];
        int count = 0;
        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];
            if (token.equals("push")) {
                stack.push(Integer.parseInt(tokens[++i]));
            } else if (token.equals("pop")) {
                answers[count++] = stack.size() == 0 ? NO_VALUE : stack.pop();
            } else if (token.equals("peek")) {
                answers[count++] = stack.size() == 0 ? NO_VALUE : stack.peek();
            } else {
                throw new IllegalArgumentException("unknown operation " + token);
            }
        }
        int[] trimmed = new int[count];
        System.arraycopy(answers, 0, trimmed, 0, count);
        return trimmed;
    }

    /** The final contents from the bottom to the top after replaying the script. */
    public static String contents(String script, LifoOps stack) {
        answers(script, stack);
        return stack.contents();
    }

    /** The answers written with none in place of NO_VALUE, for printing. */
    public static String printable(int[] answers) {
        StringBuilder out = new StringBuilder();
        for (int value : answers) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(value == NO_VALUE ? "none" : Integer.toString(value));
        }
        return out.toString();
    }
}
