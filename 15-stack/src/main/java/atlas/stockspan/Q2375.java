package atlas.stockspan;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 2375. Construct Smallest Number From DI String.
 *
 * <p>Digits are pushed in increasing order and a run of 'D' keeps them waiting; the run is poured out only when an
 * 'I' arrives or the pattern ends, so the longest falling run gets the smallest digits in reverse. The stack is the
 * same waiting list as the span: what is held back comes out in the order the pattern demands.
 */
public final class Q2375 {
    private Q2375() {
    }

    public static String smallestNumber(String pattern) {
        StringBuilder answer = new StringBuilder();
        Deque<Integer> waiting = new ArrayDeque<>();
        int n = pattern.length();
        for (int i = 0; i <= n; i++) {
            waiting.push(i + 1);
            if (i == n || pattern.charAt(i) == 'I') {
                while (!waiting.isEmpty()) {
                    answer.append(waiting.pop());
                }
            }
        }
        return answer.toString();
    }
}
