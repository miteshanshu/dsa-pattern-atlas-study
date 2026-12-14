# Ledger: one factorial and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand from the sample of this row, and the demo prints the same lines next to the oracles. The demo needs no seed, because it uses fixed inputs.

## The calls of factorial(3)

| Step | Event | Waiting calls |
|------|-------|---------------|
| 1 | call factorial(3) | 1 |
| 2 | call factorial(2) | 2 |
| 3 | call factorial(1) | 3 |
| 4 | call factorial(0) | 4 |
| 5 | base factorial(0) = 1 | 3 |
| 6 | return factorial(1) = 1 | 2 |
| 7 | return factorial(2) = 2 | 1 |
| 8 | return factorial(3) = 6 | 0 |

There are `2 * 3 + 2 = 8` events and the most calls waiting at once is `4`. The lesson sample is `factorial(5)`. Its answers on the way up are `1, 1, 2, 6, 24, 120`, so it returns `120`, with `12` events and a depth of `6`.

## The modulus

`factorialMod(5, 7)` reduces after every product: `1`, then `1 * 1 = 1`, then `2 * 1 = 2`, then `3 * 2 = 6`, then `4 * 6 = 24` and `24 mod 7 = 3`, then `5 * 3 = 15` and `15 mod 7 = 1`. The exact value `120` also leaves `120 mod 7 = 1`, since `7 * 17 = 119`. The demo prints `factorialMod(20, 1000000007) = 146326063`, which agrees with the exact big integer.

## The zeros of problem 172

Official example 2 is `n = 5`: `5 / 5 = 1` and the call on `1` is below 5, so the answer is `1 + 0 = 1`, and `5! = 120` has one trailing zero. Example 1 is `n = 3`, which is below 5, so the answer is `0`. Example 3 is `n = 0`, which is also `0`. For `n = 25` the call gives `25 / 5 = 5`, then the call on `5` gives `1`, then the call on `1` gives `0`, so the answer is `5 + 1 + 0 = 6`. For `n = 10000` the calls are on `10000, 2000, 400, 80, 16, 3`, so the answer is `2000 + 400 + 80 + 16 + 3 = 2499`, in six calls.

## The arrangements of problem 1175

Official example 1 is `n = 5`. The primes up to 5 are `2, 3, 5`, so `p = 3`, and the other two numbers are `1` and `4`. The answer is `3! * 2! = 6 * 2 = 12`. For `n = 100` there are `25` primes and `75` other numbers, so the answer is `25! * 75!` modulo `10^9 + 7`, which is `682289015`, as the official example states.

## The sequences of problem 1359

`f(1) = 1`. For `n = 2` the factor is `2 * 3 = 6`, so `f(2) = 6 * 1 = 6`. For `n = 3` the factor is `3 * 5 = 15`, so `f(3) = 15 * 6 = 90`. These are the three official answers. The next value is `f(4) = 4 * 7 * 90 = 2520`, and the tests check it against a search over every sequence of 8 events.

![Diagram: the ledger](../diagrams/factorial-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["factorial(3): four calls go down"] --> B
 B["Base case returns 1"] --> C
 C["Returns 1, 2, 6 come up"] --> D
 D["factorial(5) = 120"] --> E
 E["Exact big integer agrees"]
```

</details>


## The same steps in the code

`LinearRecursion.factorialTrace` records exactly these events, `LinearRecursionOracle.factorialTraceLoop` writes them with loops, and the tests require the two to be equal for every `n` from 0 to 20. The demo prints the trace of `factorial(3)`, the depth, the modular value, the zeros of `25!` and the official examples of the three problems.
