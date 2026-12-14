# Why the tree has this size and why a table fixes it

[Recursion](../README.md) | [Repository root](../../README.md)

## Correctness by induction

The claim is that `fib(n)` returns the n-th Fibonacci number. The base cases `fib(0) = 0` and `fib(1) = 1` are right by definition. Take any `n` of 2 or more and assume both `fib(n - 1)` and `fib(n - 2)` are right. Their sum is the definition of the n-th number, so `fib(n)` is right. The inputs shrink by at least 1 on every call, so every chain ends at a base case, and the calls stop.

## The size of the plain tree

Let `c(n)` be the number of calls for `n`. For `n` of 0 or 1 it is `1`. For larger `n` it is the call itself plus the two subtrees, so `c(n) = 1 + c(n - 1) + c(n - 2)`. Test the guess `c(n) = 2 * fib(n + 1) - 1`. For `n = 0` it gives `2 * 1 - 1 = 1`, and for `n = 1` it gives `2 * 1 - 1 = 1`. If it holds for `n - 1` and `n - 2`, then `1 + (2 * fib(n) - 1) + (2 * fib(n - 1) - 1) = 2 * (fib(n) + fib(n - 1)) - 1 = 2 * fib(n + 1) - 1`. So it holds for all `n`.

That means the number of calls grows as fast as the Fibonacci numbers do, by about `1.618` times for each step. The tests check the formula for every `n` from 0 to 30 against the counted calls.

## Where the repeats come from

The call for `fib(k)` is made once for every path from `fib(n)` down to `fib(k)`. There are many such paths, and the number of paths is itself a Fibonacci number. That is why `fib(2)` is computed twice in the tree for `fib(4)` and five times in the tree for `fib(6)`. Only `n + 1` different inputs exist, namely `0` to `n`, yet the tree has far more calls than that.

## What a table changes

With a table, the first call for each `k` from 2 to `n` does the work and stores its answer. Every later call for the same `k` finds the answer and returns at once. Count the calls. A call that does the work, neither a base case nor a reuse, happens once for each `k` from 2 to `n`, which is `n - 1` calls, and each of them makes two calls. Add the first call for `fib(n)` and the total is `2 * (n - 1) + 1 = 2n - 1` calls for `n` of 1 or more. The tests check `2n - 1` for every `n` from 1 to 60.

## The stack does not shrink

The first call always walks down `fib(n - 1)`, `fib(n - 2)` and so on to the base case before anything returns. At that moment `n` calls are waiting. The table does not change this, so both versions need a stack of `n` calls at most, and the trace test checks a depth of `n`.

## Problem 1025, a game with divisors

A player wins at `n` if some divisor move leads to a number where the other player loses. That is a call for each divisor, so the calls form a tree, and different divisors lead to the same smaller numbers. A table of `n` answers makes each number solved once. There is also a short pattern, which the practice page explains. The answer is true exactly when `n` is even, which the tests check for every `n` from 1 to 1000.

## Problem 1155, dice and a sum

The number of ways to reach a sum with some dice is the total over the faces of the next die. That is `k` calls for each state, and the state is the dice left and the sum still needed. Different faces and different dice reach the same state, so a table of those states makes each one solved once.

## Problem 920, music playlists

A playlist of a given length with a given number of different songs ends in a song heard for the first time or in a repeat. Those are two calls on a shorter playlist, and the state is the length and the number of different songs. The table has at most `101 * 101` entries.

![Diagram: the invariant](../diagrams/fibonacci-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Base cases are right by definition"] --> B
 B["Assume fib(n-1) and fib(n-2) are right"] --> C
 C["Their sum is the definition of fib(n)"] --> D
 D["So fib(n) is right for every n"] --> E
 E["Calls stop: n shrinks each time"]
```

</details>

