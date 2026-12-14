# Base Case + Recursive Call

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Answer a problem by writing two things: the answer for the smallest input, called the base case, and a rule that turns the answer for a smaller input into the answer for the current one, called the recursive case. The method calls itself with the smaller input and uses the returned value in the rule. It is correct by induction: the base case is right, and if the smaller call is right then the rule makes the current call right. It stops because every call makes a strictly smaller input, and a size that is a non-negative integer cannot shrink forever.

## Recognition clues, uses and preconditions

Choose this when the answer to a problem is built from the answer to a smaller copy of itself: a sum or a count over a number or a sequence, a definition written from the previous step, or a structure that holds smaller copies of itself. The words "the previous row", "the rest of", "n minus one" and "peel off" point here. The preconditions are a base case that covers the smallest size, a call whose input is strictly smaller, and a depth small enough for the Java stack. If the depth can reach tens of thousands, use a loop instead.

## Implementation contract

The template returns a `long` sum, a digit sum and a trace of events, and rejects negative inputs and inputs above its depth limit with an `IllegalArgumentException`. Each method has the same shape: reject a bad input, return the base answer at the smallest input, otherwise call itself with a smaller input and combine. The template below is the minimal shape to adapt.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: a base case that stops the calls, and a recursive call on a smaller input whose answer is combined with one step of work. */
public final class BaseCaseRecursionTemplate {
    /** The deepest call chain these methods accept, so an input cannot overflow the call stack. */
    public static final int MAX_DEPTH = 5000;

    private BaseCaseRecursionTemplate() { }

    /** The sum 1 + 2 + ... + n, with 0 for n = 0. */
    public static long sumTo(int n) {
        if (n < 0 || n > MAX_DEPTH) throw new IllegalArgumentException("n must be from 0 to " + MAX_DEPTH);
        if (n == 0) return 0;
        return n + sumTo(n - 1);
    }

    /** The sum of the decimal digits of n, with 0 for n = 0. */
    public static int digitSum(long n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        if (n == 0) return 0;
        return (int) (n % 10) + digitSum(n / 10);
    }

    /** The calls, base case and returns of sumTo(n), in the order they happen. */
    public static List<String> sumToTrace(int n) {
        if (n < 0 || n > MAX_DEPTH) throw new IllegalArgumentException("n must be from 0 to " + MAX_DEPTH);
        List<String> events = new ArrayList<>();
        trace(n, events);
        return events;
    }

    private static long trace(int n, List<String> events) {
        events.add("call sumTo(" + n + ")");
        if (n == 0) {
            events.add("base sumTo(0) = 0");
            return 0;
        }
        long inner = trace(n - 1, events);
        long answer = n + inner;
        events.add("return sumTo(" + n + ") = " + answer);
        return answer;
    }

    /** The most calls waiting at once in a trace: a call adds one, a base case or a return removes one. */
    public static int maxStackDepth(List<String> trace) {
        int depth = 0, best = 0;
        for (String event : trace) {
            if (event.startsWith("call ")) {
                depth++;
                best = Math.max(best, depth);
            } else {
                depth--;
            }
        }
        return best;
    }
}
```

## Cost and limits

One call per step costs O(depth) time and O(depth) stack. Java does not remove tail calls, so a deep recursion always uses stack. Several smaller calls per step, shared subproblems, and exploration of choices need their own techniques, which later rows of the chapter cover. This guide covers one smaller call per step.

![Diagram: the pattern](../12-recursion/diagrams/basic-recursion-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Name the smallest input"] --> B
 B["Answer it directly"] --> C
 C["Call with a smaller input"] --> D
 D["Combine with one step of work"] --> E
 E["Return to the caller"]
```

</details>


## Where it is used

The lesson [Basic Recursion](../12-recursion/notes/01-basic-recursion.md) walks the proof, the contract and the mistakes, and practices the template on problems 1837, 38 and 1545. The [chapter README](../12-recursion/README.md) lists the order of the lessons in the Recursion chapter.
