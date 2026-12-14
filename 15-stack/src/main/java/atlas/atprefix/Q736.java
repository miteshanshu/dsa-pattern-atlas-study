package atlas.atprefix;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 736 Parse Lisp Expression: prefix expressions with let, add and mult over nested scopes. */
public final class Q736 {
    private Q736() {
    }

    public static int evaluate(String expression) {
        List<String> tokens = tokens(expression);
        return eval(tokens, 0, tokens.size(), new ArrayList<Map<String, Integer>>());
    }

    private static List<String> tokens(String s) {
        List<String> out = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == ')' || c == ' ') {
                if (cur.length() > 0) {
                    out.add(cur.toString());
                    cur.setLength(0);
                }
                if (c != ' ') {
                    out.add(String.valueOf(c));
                }
            } else {
                cur.append(c);
            }
        }
        if (cur.length() > 0) {
            out.add(cur.toString());
        }
        return out;
    }

    private static int eval(List<String> t, int from, int to, List<Map<String, Integer>> scope) {
        String head = t.get(from);
        if (!head.equals("(")) {
            if (Character.isDigit(head.charAt(0)) || head.charAt(0) == '-') {
                return Integer.parseInt(head);
            }
            for (int i = scope.size() - 1; i >= 0; i--) {
                Integer hit = scope.get(i).get(head);
                if (hit != null) {
                    return hit;
                }
            }
            throw new IllegalStateException("unbound variable " + head);
        }
        String op = t.get(from + 1);
        List<int[]> parts = split(t, from + 2, to - 1);
        if (op.equals("add") || op.equals("mult")) {
            int a = eval(t, parts.get(0)[0], parts.get(0)[1], scope);
            int b = eval(t, parts.get(1)[0], parts.get(1)[1], scope);
            return op.equals("add") ? a + b : a * b;
        }
        scope.add(new HashMap<String, Integer>());
        int n = parts.size();
        for (int i = 0; i < n - 1; i += 2) {
            String name = t.get(parts.get(i)[0]);
            int v = eval(t, parts.get(i + 1)[0], parts.get(i + 1)[1], scope);
            scope.get(scope.size() - 1).put(name, v);
        }
        int body = eval(t, parts.get(n - 1)[0], parts.get(n - 1)[1], scope);
        scope.remove(scope.size() - 1);
        return body;
    }

    private static List<int[]> split(List<String> t, int from, int to) {
        List<int[]> out = new ArrayList<>();
        int i = from;
        while (i < to) {
            if (t.get(i).equals("(")) {
                int depth = 0;
                int j = i;
                while (j < to) {
                    if (t.get(j).equals("(")) {
                        depth++;
                    } else if (t.get(j).equals(")")) {
                        depth--;
                        if (depth == 0) {
                            break;
                        }
                    }
                    j++;
                }
                out.add(new int[] {i, j + 1});
                i = j + 1;
            } else {
                out.add(new int[] {i, i + 1});
                i++;
            }
        }
        return out;
    }
}
