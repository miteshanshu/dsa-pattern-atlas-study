# Memoization

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Keep a table of answers, keyed by the state of the call. Before computing a state, look it up. If the answer is there, return it. If not, compute it from the smaller states, store it, and return it. The answer for a state depends only on that state, so a stored answer is always the right answer for a later call with the same state. Each state is now computed once, and every later call for it returns at once.

## Recognition clues, uses and preconditions

Choose this when drawing the call tree by hand shows the same state in two places. Counts of ways, game positions that different moves can reach, and values defined from two or more earlier values point here. The preconditions are a state that names everything the answer depends on, a table with room for every state, and an empty mark that cannot be a real answer. Use `-1` when answers are not negative, or a `Boolean` or other object that can be `null` when they are not.

## Implementation contract

The template returns the n-th Fibonacci number with a table for `n` from 0 to 90, the same number modulo `m` for `n` up to 5000, a trace of the calls, base cases, stored answers and reuses, the number of calls, and the deepest stack. It rejects inputs outside those ranges with an `IllegalArgumentException`. Each method has the same shape: reject a bad input, return the base answer, check the table, compute from the smaller states, store, and return.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Template: memoization stores each answer the first time it is computed, so every state is solved once and a repeat call returns the stored value. */
public final class MemoizationTemplate {
    /** The largest n this class accepts. Fibonacci 92 is the last that fits in a long, and 90 stops short of it. */
    public static final int MAX_MEMO = 90;
    /** The deepest call chain the modular method accepts, so an input cannot overflow the call stack. */
    public static final int MAX_DEPTH = 5000;

    private MemoizationTemplate() { }

    /** Fibonacci number n with a table of stored answers. */
    public static long memoFibonacci(int n) {
        if (n < 0 || n > MAX_MEMO) throw new IllegalArgumentException("n must be from 0 to " + MAX_MEMO);
        long[] cache = new long[n + 1];
        Arrays.fill(cache, -1);
        return memo(n, cache);
    }

    private static long memo(int n, long[] cache) {
        if (n < 2) return n;
        if (cache[n] >= 0) return cache[n];
        cache[n] = memo(n - 1, cache) + memo(n - 2, cache);
        return cache[n];
    }

    /** Fibonacci number n modulo m with a table, reducing after every sum. */
    public static int memoFibonacciMod(int n, int m) {
        if (n < 0 || n > MAX_DEPTH) throw new IllegalArgumentException("n must be from 0 to " + MAX_DEPTH);
        if (m < 1) throw new IllegalArgumentException("m must be at least 1");
        int[] cache = new int[n + 1];
        Arrays.fill(cache, -1);
        return memoMod(n, m, cache);
    }

    private static int memoMod(int n, int m, int[] cache) {
        if (n < 2) return n % m;
        if (cache[n] >= 0) return cache[n];
        cache[n] = (int) (((long) memoMod(n - 1, m, cache) + memoMod(n - 2, m, cache)) % m);
        return cache[n];
    }

    /** The calls the memoized version makes for n, counting a call that finds a stored answer. */
    public static int memoCallCount(int n) {
        return (int) memoTrace(n).stream().filter(event -> event.startsWith("call ")).count();
    }

    /** The calls, base cases, stored answers and reuses of the memoized version, in the order they happen. */
    public static List<String> memoTrace(int n) {
        if (n < 0 || n > MAX_MEMO) throw new IllegalArgumentException("n must be from 0 to " + MAX_MEMO);
        long[] cache = new long[n + 1];
        Arrays.fill(cache, -1);
        List<String> events = new ArrayList<>();
        trace(n, cache, events);
        return events;
    }

    private static long trace(int n, long[] cache, List<String> events) {
        events.add("call fib(" + n + ")");
        if (n < 2) {
            events.add("base fib(" + n + ") = " + n);
            return n;
        }
        if (cache[n] >= 0) {
            events.add("hit fib(" + n + ") = " + cache[n]);
            return cache[n];
        }
        long value = trace(n - 1, cache, events) + trace(n - 2, cache, events);
        cache[n] = value;
        events.add("store fib(" + n + ") = " + value);
        return value;
    }

    /** The most calls waiting at once in a trace: a call adds one, and a base case, a reuse or a store removes one. */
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

With a table, time is the number of states times the work in one state, and memory is the number of states. For Fibonacci that is `n + 1` states and `2n - 1` calls. The stack is as deep as the longest chain of smaller states, so a table does not save stack, and Java does not remove tail calls. A table adds memory and no speed when every call has a different state.

![Diagram: the pattern](../12-recursion/diagrams/fibonacci-memo-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Name the state of a call"] --> B
 B["Look the state up in the table"] --> C
 C["Found: return the stored answer"] --> D
 D["Not found: compute from smaller states"] --> E
 E["Store the answer, then return it"]
```

</details>

## Where it is used

The lesson [Fibonacci](../12-recursion/notes/03-fibonacci.md) walks the proof that a table makes `2n - 1` calls, the contract and the mistakes, and practices the template on problems 1025, 1155 and 920, whose tables are over `n`, over the dice and sum, and over the length and different songs. The [Multiple Recursion](multiple-recursion.md) guide holds the tree that a table prunes. The [chapter README](../12-recursion/README.md) lists the order of the lessons in the chapter.
