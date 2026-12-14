package atlas.dandc;

import java.util.ArrayList;
import java.util.List;

/** Standalone solution: a call is given an expression. A number is answered directly. Otherwise the call splits at every operator in turn, solves the left part and the right part by the same method, and combines every answer of the left with every answer of the right by that operator. */
public final class DifferentWays {
    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> results = new ArrayList<>();
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (c == '+' || c == '-' || c == '*') {
                List<Integer> left = diffWaysToCompute(expression.substring(0, i));
                List<Integer> right = diffWaysToCompute(expression.substring(i + 1));
                for (int a : left) {
                    for (int b : right) results.add(c == '+' ? a + b : c == '-' ? a - b : a * b);
                }
            }
        }
        if (results.isEmpty()) results.add(Integer.parseInt(expression));
        return results;
    }
}
