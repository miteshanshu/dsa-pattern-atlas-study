# Pre-Order and Post-Order Execution

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Decide, for each piece of work in a recursive method, whether it runs before the recursive call or after it returns. Work before the call is pre-order. It runs as each call starts, so it follows the order the calls begin. Work after the call is post-order. It runs as each call finishes, so it follows the order the calls end, which is the reverse of the order they began. A call also keeps its own parameters while it waits, so the post-order step can still use the value the call started with. The method is correct by induction: the call on the smaller input gives the right result, and the pre-order and post-order pieces put the current value on the right side of it.

## Recognition clues, uses and preconditions

Choose this when the order of the output is tied to the order of the walk, or its reverse. Printing the numbers `n` down to 1 is pre-order, and `1` up to `n` is post-order. Reading the digits of a number from the left, linking a node after the rest of a list is linked, and writing the leading part of an answer before its tail are other cases. The preconditions are a base case, a strictly smaller input in the call, and a depth that fits the stack. The work must depend only on the call's own values and on what the smaller call returned.

## Implementation contract

The template lists the numbers `n` down to 1 with a pre-order step and `1` up to `n` with a post-order step, records both kinds of steps in one recursion, and reads the digits of a number in both orders, for `n` from 0 to 5000. It rejects inputs outside that range with an `IllegalArgumentException`. Each method has the same shape: reject a bad input, return at the base case, run the pre-order step, make the call, then run the post-order step.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: pre-order work happens before the recursive call and post-order work happens after it, so the same recursion prints in opposite orders. */
public final class PrintOrderTemplate {
    /** The largest n accepted, so the call chain stays shallow. */
    public static final int MAX_N = 5000;

    private PrintOrderTemplate() { }

    /** The numbers n down to 1: each call prints its number first (pre-order) and then calls on n - 1. */
    public static List<Integer> countDown(int n) {
        check(n);
        List<Integer> out = new ArrayList<>();
        down(n, out);
        return out;
    }

    private static void down(int n, List<Integer> out) {
        if (n == 0) return;
        out.add(n);
        down(n - 1, out);
    }

    /** The numbers 1 up to n: each call calls on n - 1 first and prints its number after it returns (post-order). */
    public static List<Integer> countUp(int n) {
        check(n);
        List<Integer> out = new ArrayList<>();
        up(n, out);
        return out;
    }

    private static void up(int n, List<Integer> out) {
        if (n == 0) return;
        up(n - 1, out);
        out.add(n);
    }

    /** Both prints in one recursion: "pre k" before the call on k - 1 and "post k" after it. */
    public static List<String> bothOrders(int n) {
        check(n);
        List<String> events = new ArrayList<>();
        both(n, events);
        return events;
    }

    private static void both(int k, List<String> events) {
        if (k == 0) return;
        events.add("pre " + k);
        both(k - 1, events);
        events.add("post " + k);
    }

    /** The digits of n from left to right: the call on n / 10 runs first, then the last digit is printed (post-order). */
    public static List<Integer> digitsLeftToRight(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        List<Integer> out = new ArrayList<>();
        leftToRight(n, out);
        return out;
    }

    private static void leftToRight(int n, List<Integer> out) {
        if (n >= 10) leftToRight(n / 10, out);
        out.add(n % 10);
    }

    /** The digits of n from right to left: the last digit is printed first, then the call on n / 10 (pre-order). */
    public static List<Integer> digitsRightToLeft(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        List<Integer> out = new ArrayList<>();
        rightToLeft(n, out);
        return out;
    }

    private static void rightToLeft(int n, List<Integer> out) {
        out.add(n % 10);
        if (n >= 10) rightToLeft(n / 10, out);
    }

    /** The most calls waiting at once in a both-orders trace: a pre event adds one waiting call and a post event removes one. */
    public static int maxWaiting(List<String> events) {
        int open = 0, best = 0;
        for (String event : events) {
            if (event.startsWith("pre ")) {
                open++;
                best = Math.max(best, open);
            } else {
                open--;
            }
        }
        return best;
    }

    private static void check(int n) {
        if (n < 0 || n > MAX_N) throw new IllegalArgumentException("n must be from 0 to " + MAX_N);
    }
}
```

## Cost and limits

A chain of `n + 1` calls costs O(n) time, one step each. The stack holds all the waiting calls, so it is `n + 1` deep at its deepest, and Java does not remove tail calls. A post-order step cannot start until every call below it finishes, so a very deep chain overflows the stack before any post-order work runs. For a large input use a loop with an explicit stack.

![Diagram: the pattern](../12-recursion/diagrams/print-order-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Base case: nothing left to do"] --> B
 B["Pre-order work, before the call"] --> C
 C["Call on the smaller input"] --> D
 D["Post-order work, after the call"] --> E
 E["Return to the caller"]
```

</details>

## Where it is used

The lesson [Print Numbers Recursively](../12-recursion/notes/04-print-numbers-recursively.md) walks the proof that the two orders are mirror images, the contract and the mistakes, and practices the template on problems 168, 24 and 273. The [Linear Recursion](linear-recursion.md) guide is the single chain this guide orders, and the [Multiple Recursion](multiple-recursion.md) guide holds the case with several calls. The [chapter README](../12-recursion/README.md) lists the order of the lessons in the chapter.
