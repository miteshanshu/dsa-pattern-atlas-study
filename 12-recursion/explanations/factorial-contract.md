# The contract of the LinearRecursion class

[Recursion](../README.md) | [Repository root](../../README.md)

## What the class promises

- `factorial(n)` returns `n!` as a `long`, with 1 for `n = 0`. It rejects a negative `n` and any `n` above `MAX_FACTORIAL`, which is 20, with an `IllegalArgumentException`, because 21! does not fit in a `long`.
- `factorialMod(n, m)` returns `n!` modulo `m`, reducing after every product. It rejects a negative `n`, any `n` above `MAX_DEPTH`, which is 5000, and any `m` below 1.
- `factorialTrace(n)` returns the events of `factorial(n)` in the order they happen: one `call factorial(i)` for each `i` from `n` down to 0, then `base factorial(0) = 1`, then one `return factorial(i) = value` for each `i` from 1 up to `n`. It has `2n + 2` events and rejects the same inputs as `factorial`.
- `maxStackDepth(trace)` returns the most calls waiting at once in a trace. For `factorialTrace(n)` it returns `n + 1`.
- `trailingZeros(n)` returns the number of trailing zeros of `n!` by one call on `n / 5`. It rejects a negative `n`. Any `int` is accepted, and the chain is at most 14 calls long.
- `LinearRecursionOracle` has no recursion. `factorialBig` multiplies in a loop as an exact big integer, `factorialModBig` reduces that value, `trailingZerosByDigits` counts the zeros at the end of its decimal digits, and `factorialTraceLoop` writes the trace with loops.

## What the problem classes promise

- `trailingZeroes(n)` in `TrailingZeroes` answers problem 172 for `0 <= n <= 10^4`.
- `numPrimeArrangements(n)` in `PrimeArrangements` answers problem 1175 for `1 <= n <= 100`.
- `countOrders(n)` in `PickupDelivery` answers problem 1359 for `1 <= n <= 500`.

The problem classes do not validate their input, because the official statements guarantee the limits. They are standalone and do not call the module class.

![Diagram: the contract](../diagrams/factorial-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject a negative n"] --> B
 B["Reject n above the type limit"] --> C
 C["Base case returns 1"] --> D
 D["Recursive case multiplies, then returns"] --> E
 E["Trace has two n plus two events"]
```

</details>


## What the class does not promise

No exact value above 20!, which needs a big integer. No tail-call removal: Java keeps every frame of the chain. No speed claim: the tests check answers against exact big integers and searches, not time. No online verdict: the saved official records carry no Java method templates, so the method names are our own.
