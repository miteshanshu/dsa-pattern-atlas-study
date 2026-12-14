# Ledger: one memoized Fibonacci and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand, and the demo prints the same lines next to the oracles. The demo needs no seed, because it uses fixed inputs.

## The calls of fib(4) with a table

| Step | Event | Waiting calls |
|------|-------|---------------|
| 1 | call fib(4) | 1 |
| 2 | call fib(3) | 2 |
| 3 | call fib(2) | 3 |
| 4 | call fib(1) | 4 |
| 5 | base fib(1) = 1 | 3 |
| 6 | call fib(0) | 4 |
| 7 | base fib(0) = 0 | 3 |
| 8 | store fib(2) = 1 | 2 |
| 9 | call fib(1) | 3 |
| 10 | base fib(1) = 1 | 2 |
| 11 | store fib(3) = 2 | 1 |
| 12 | call fib(2) | 2 |
| 13 | hit fib(2) = 1 | 1 |
| 14 | store fib(4) = 3 | 0 |

There are `14` events and `7` calls, which is `2 * 4 - 1`. The most calls waiting at once is `4`. Step 12 is the reuse: `fib(2)` was stored at step 8, so the second call to it returns at once. Without the table that call would have made two more calls.

## The plain tree

For `n = 4` the plain version makes `2 * fib(5) - 1 = 2 * 5 - 1 = 9` calls, which is the 7 above plus the two calls under the second `fib(2)`. For `n = 10` it makes `177`, and the table makes `19`. For `n = 30` the counts are `2692537` and `59`.

## The modulus

`fib(10) = 55`, and `55 mod 7 = 6`, since `7 * 7 = 49`. The modular version reduces after every sum, so no value passes `m`. The demo prints `memoFibonacciMod(1000, 1000000007) = 517691607` next to the same value taken from an exact big integer.

## The game of problem 1025

Work the table from the smallest `n`. At `n = 1` no divisor `x` has `0 < x < 1`, so the player cannot move and loses. At `n = 2` the move `x = 1` leaves `1`, where the next player loses, so `2` wins. At `n = 3` the only move is `x = 1`, which leaves `2`, a win for the next player, so `3` loses. That matches official examples 1 and 2. At `n = 4` the move `x = 1` leaves `3`, a loss for the next player, so `4` wins. The table so far is lose, win, lose, win, and the tests check that `n` is a win exactly when it is even, up to 1000.

## The dice of problem 1155

Official example 1 is `n = 1, k = 6, target = 3`. One die must show `3`, so the answer is `1`. Example 2 is `n = 2, k = 6, target = 7`. The first die shows a face `f` from 1 to 6, and the second die needs `7 - f`, which is from 6 down to 1. Each of those is one face, so the answer is `6`. Example 3, `n = 30, k = 30, target = 500`, gives `222616187` modulo `10^9 + 7`, and the table holds each state once.

## The playlists of problem 920

Let `f(length, songs)` be the playlists of that length that use exactly that many different songs. The recurrence is `f(length, songs) = f(length - 1, songs - 1) * (n - (songs - 1)) + f(length - 1, songs) * max(songs - k, 0)`, with `f(0, 0) = 1`. Official example 1 is `n = 3, goal = 3, k = 1`. Then `f(1, 1) = 1 * 3 = 3`, `f(2, 2) = 3 * 2 = 6`, and `f(3, 3) = 6 * 1 = 6`, which is the answer. Example 2 is `n = 2, goal = 3, k = 0`. Then `f(1, 1) = 2`, `f(2, 1) = 2 * 1 = 2`, `f(2, 2) = 2 * 1 = 2`, and `f(3, 2) = 2 * 1 + 2 * 2 = 6`. Example 3 changes `k` to `1`, so `f(2, 1) = 0` and `f(3, 2) = 0 * 1 + 2 * 1 = 2`.

![Diagram: the ledger](../diagrams/fibonacci-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["fib(4): four calls go down"] --> B
 B["Base cases return 1 and 0"] --> C
 C["Store fib(2) = 1 and fib(3) = 2"] --> D
 D["Second fib(2) is a hit"] --> E
 E["fib(4) = 3 in 7 calls"]
```

</details>

## The same steps in the code

`Memoization.memoTrace` records exactly these events, and the tests compare the trace of `fib(4)` with the list above, event by event. The demo prints the trace, the depth, the large value for `n = 90`, the modular value, and the answers of the official examples of 1025, 1155 and 920.
