# The contract of the MultipleRecursion and Memoization classes

[Recursion](../README.md) | [Repository root](../../README.md)

## What the classes promise

`MultipleRecursion.fibonacci(n)` returns the n-th Fibonacci number by the plain two-call recursion, for `n` from 0 to `30`. It throws an `IllegalArgumentException` for anything else, because the call count `2 * fib(n + 1) - 1` is `2692537` at `30` and grows by 1.6 times for each step after that. `MultipleRecursion.callCount(n)` counts the calls of that version by the same recursion shape, for the same range.

`Memoization.memoFibonacci(n)` returns the same number with a table, for `n` from 0 to `90`. The limit leaves room under `92`, the last `n` whose value fits in a `long`. `Memoization.memoFibonacciMod(n, m)` returns it modulo `m` for `n` from 0 to `5000` and `m` of at least 1, reducing after every sum, so it never passes `m`. `Memoization.memoTrace(n)` records the events of the memoized version, and `memoCallCount(n)` counts the lines that start with `call`. `maxStackDepth(trace)` finds the most calls waiting at once.

The events are `call fib(k)` for every call, `base fib(k) = k` for a call with `k` below 2, `hit fib(k) = v` for a call that finds a stored answer, and `store fib(k) = v` when an answer is written. A call adds one to the waiting calls, and each of the other three events removes one.

## What the problem classes promise

- `DivisorGame.divisorGame(n)` returns whether the first player wins, for `n` from 1 to 1000, with a table of answers.
- `DiceRolls.numRollsToTarget(n, k, target)` returns the ways to reach `target` with `n` dice of `k` faces, modulo `10^9 + 7`, for the official limits `1 <= n, k <= 30` and `1 <= target <= 1000`.
- `MusicPlaylists.numMusicPlaylists(n, goal, k)` returns the playlists, modulo `10^9 + 7`, for `0 <= k < n <= goal <= 100`.

The three standalone classes do not call the module classes. Each carries its own table, so each can be pasted into a judge on its own.

![Diagram: the contract](../diagrams/fibonacci-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject n below 0 or above the limit"] --> B
 B["Base cases for n below 2"] --> C
 C["Check the table before the calls"] --> D
 D["Two calls on smaller inputs"] --> E
 E["Store the sum, then return it"]
```

</details>

## What the classes do not promise

- They do not make the plain version fast. It is kept to show the tree, and it stops at `30`.
- They do not stop a very deep chain by themselves beyond the stated limits. A chain of tens of thousands of calls would overflow the stack, and so the modular method stops at `5000`.
- They do not choose the table for you. The problem classes each pick one that fits their own state.
- The trace is a list of strings for teaching. It is not a fast way to count calls.
