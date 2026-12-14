package atlas.atstack2;

import java.util.ArrayList;
import java.util.List;

/** A reference that rewrites the token list: find a value value operator triple and replace it. */
public final class EvalOracle {
    private EvalOracle() {
    }

    public static int evaluate(String postfix) {
        List<String> tokens = new ArrayList<>();
        for (int i = 0; i < postfix.length(); i++) {
            tokens.add(String.valueOf(postfix.charAt(i)));
        }
        while (tokens.size() > 1) {
            int at = -1;
            for (int i = 2; i < tokens.size(); i++) {
                if (number(tokens.get(i - 2)) && number(tokens.get(i - 1)) && isOp(tokens.get(i).charAt(0))) {
                    at = i;
                    break;
                }
            }
            if (at < 0) {
                throw new IllegalStateException("not postfix");
            }
            int left = Integer.parseInt(tokens.get(at - 2));
            int right = Integer.parseInt(tokens.get(at - 1));
            int value = apply(tokens.get(at).charAt(0), left, right);
            tokens.set(at - 2, String.valueOf(value));
            tokens.remove(at);
            tokens.remove(at - 1);
        }
        return Integer.parseInt(tokens.get(0));
    }

    private static boolean number(String s) {
        if (s.isEmpty()) {
            return false;
        }
        char c = s.charAt(0);
        return Character.isDigit(c) || (c == '-' && s.length() > 1);
    }

    private static boolean isOp(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private static int apply(char op, int left, int right) {
        if (op == '+') {
            return left + right;
        }
        if (op == '-') {
            return left - right;
        }
        if (op == '*') {
            return left * right;
        }
        return left / right;
    }
}
