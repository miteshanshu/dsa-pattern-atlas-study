# Multiple Recursion

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Write the answer for an input from the answers for two or more smaller inputs, so each call makes several calls and the calls form a tree. Each branch ends at a base case, and on the way back up a call combines the returned values, for example by adding them. The method is correct by induction: the base cases are right, and if every smaller call is right the combining step makes the current answer right. The calls stop because every call has a strictly smaller input.

## Recognition clues, uses and preconditions

Choose this when the answer depends on more than one smaller version of the same problem. The words "the sum of the two before it", "the ways to reach it from either side" and "try every choice and combine the results" point here. The preconditions are base cases for every input that has no smaller input, strictly smaller inputs in every call, and a tree small enough to run. The tree can grow as fast as the answer, so the plain version suits only small inputs, or inputs whose branches never reach the same state. When branches do reach the same state, the [Memoization](memoization.md) guide shows how to store each answer.

## Implementation contract

The template returns the n-th Fibonacci number by two calls per step for `n` from 0 to 30, and counts the calls it makes. It rejects inputs outside that range with an `IllegalArgumentException`. Each method has the same shape: reject a bad input, return the base answer below 2, otherwise make both calls and combine the two returned values.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
/** Template: multiple recursion makes two or more calls per step, so the calls form a tree whose size can grow as fast as the answer. */
public final class MultipleRecursionTemplate {
    /** The largest n the plain two-call version accepts, because its call count grows as fast as the answer. */
    public static final int MAX_NAIVE = 30;

    private MultipleRecursionTemplate() { }

    /** Fibonacci number n with two calls per step and no stored answers. */
    public static long fibonacci(int n) {
        if (n < 0 || n > MAX_NAIVE) throw new IllegalArgumentException("n must be from 0 to " + MAX_NAIVE);
        return plain(n);
    }

    private static long plain(int n) {
        if (n < 2) return n;
        return plain(n - 1) + plain(n - 2);
    }

    /** The number of calls the plain version makes for n, counted by the same recursion shape. */
    public static long callCount(int n) {
        if (n < 0 || n > MAX_NAIVE) throw new IllegalArgumentException("n must be from 0 to " + MAX_NAIVE);
        return countCalls(n);
    }

    private static long countCalls(int n) {
        if (n < 2) return 1;
        return 1 + countCalls(n - 1) + countCalls(n - 2);
    }
}
```

## Cost and limits

A tree of `c` calls costs O(c) time. For Fibonacci `c` is `2 * fib(n + 1) - 1`, which grows by about `1.6` times for each step of `n`. The stack holds the calls of one path from the root, so it is at most `n` calls deep. Java does not remove tail calls, so a very deep path overflows the stack. A step that repeats the same input in different branches wastes work, and that case is for the memoization guide.

![Diagram: the pattern](../12-recursion/diagrams/fibonacci-multiple-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Base cases for the smallest inputs"] --> B
 B["Call on the first smaller input"] --> C
 C["Call on the second smaller input"] --> D
 D["Combine the two returned values"] --> E
 E["Return to the caller"]
```

</details>

## Where it is used

The lesson [Fibonacci](../12-recursion/notes/03-fibonacci.md) walks the proof of the call count, the contract and the mistakes, and practices the template on problems 1025, 1155 and 920. The previous lesson, [Factorial](../12-recursion/notes/02-factorial.md), covers the single chain that this guide branches. The [Linear Recursion](linear-recursion.md) guide is the one-call case. The [chapter README](../12-recursion/README.md) lists the order of the lessons in the chapter.
