# Linear Recursion

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Write the answer for an input from the answer for exactly one smaller input, so the calls form a single chain with no branches. The chain ends at a base case. On the way back up each call combines the returned value with one step of work, such as a product, a sum or a count. The method is correct by induction: the base case is right, and if the smaller call is right the combining step makes the current call right. The number of calls is the length of the chain, which is the number of steps from the input to the base case.

## Recognition clues, uses and preconditions

Choose this when an answer is a product, sum or count built one term at a time along a chain, or built from a quantity that is divided at each step. The words "n factorial", "the previous count", "each new item multiplies by" and "keep dividing" point here. The preconditions are a base case that covers the smallest size, a single call on a strictly smaller input, a type that does not overflow or a modulus applied after each step, and a chain short enough for the Java stack. If the chain can reach tens of thousands of calls, use a loop.

## Implementation contract

The template returns a factorial as a `long` for `n` from 0 to 20, a factorial modulo `m` for `n` up to 5000, a trace of events, and the trailing zeros of a factorial by one call on `n / 5`. It rejects inputs outside those ranges with an `IllegalArgumentException`. Each method has the same shape: reject a bad input, return the base answer at the smallest input, otherwise make one call on a smaller input and combine. The template below is the minimal shape to adapt.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: each call makes exactly one smaller call, so the calls form a single chain and the answer is built on the way back up. */
public final class LinearRecursionTemplate {
    /** The largest n whose factorial fits in a long. */
    public static final int MAX_FACTORIAL = 20;
    /** The deepest call chain these methods accept, so an input cannot overflow the call stack. */
    public static final int MAX_DEPTH = 5000;

    private LinearRecursionTemplate() { }

    /** n! as a long, with 1 for n = 0. */
    public static long factorial(int n) {
        if (n < 0 || n > MAX_FACTORIAL) throw new IllegalArgumentException("n must be from 0 to " + MAX_FACTORIAL);
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    /** n! modulo m, reducing after every product so no value passes m. */
    public static int factorialMod(int n, int m) {
        if (n < 0 || n > MAX_DEPTH) throw new IllegalArgumentException("n must be from 0 to " + MAX_DEPTH);
        if (m < 1) throw new IllegalArgumentException("m must be at least 1");
        if (n == 0) return 1 % m;
        return (int) ((long) n * factorialMod(n - 1, m) % m);
    }

    /** The calls, base case and returns of factorial(n), in the order they happen. */
    public static List<String> factorialTrace(int n) {
        if (n < 0 || n > MAX_FACTORIAL) throw new IllegalArgumentException("n must be from 0 to " + MAX_FACTORIAL);
        List<String> events = new ArrayList<>();
        trace(n, events);
        return events;
    }

    private static long trace(int n, List<String> events) {
        events.add("call factorial(" + n + ")");
        if (n == 0) {
            events.add("base factorial(0) = 1");
            return 1;
        }
        long inner = trace(n - 1, events);
        long answer = n * inner;
        events.add("return factorial(" + n + ") = " + answer);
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

    /** The number of trailing zeros of n!, by one call on n / 5. */
    public static int trailingZeros(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        if (n < 5) return 0;
        return n / 5 + trailingZeros(n / 5);
    }
}
```

## Cost and limits

A chain of `k` calls costs O(k) time and O(k) stack, where `k` is `n` when the input drops by one and about `log n` when it is divided. Java does not remove tail calls, so a long chain always uses stack. A step that makes two or more calls forms a tree and is outside this guide, as is a step that repeats the same input in different calls.

![Diagram: the pattern](../12-recursion/diagrams/factorial-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Base case returns the empty value"] --> B
 B["One call on a smaller input"] --> C
 C["Wait for the returned value"] --> D
 D["Combine with one step of work"] --> E
 E["Return to the caller"]
```

</details>


## Where it is used

The lesson [Factorial](../12-recursion/notes/02-factorial.md) walks the proof, the contract and the mistakes, and practices the template on problems 1175, 172 and 1359. The previous lesson, [Basic Recursion](../12-recursion/notes/01-basic-recursion.md), builds the base case and smaller call that this one chains. The [chapter README](../12-recursion/README.md) lists the order of the lessons in the Recursion chapter.
