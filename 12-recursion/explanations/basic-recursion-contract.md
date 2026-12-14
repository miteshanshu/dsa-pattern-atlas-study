# The contract of the BasicRecursion class

[Recursion](../README.md) | [Repository root](../../README.md)

## What the class promises

- `sumTo(n)` returns the sum `1 + 2 + ... + n` as a `long`, and 0 for `n = 0`. It rejects a negative `n` and any `n` above `MAX_DEPTH`, which is 5000, with an `IllegalArgumentException`.
- `digitSum(n)` returns the sum of the decimal digits of a non-negative `long`, and 0 for `n = 0`. It rejects a negative `n`. The depth is at most 20 calls, counting the base case, since the largest `long` has 19 digits.
- `sumToTrace(n)` returns the events of `sumTo(n)` in the order they happen: one `call sumTo(i)` for each `i` from `n` down to 0, then `base sumTo(0) = 0`, then one `return sumTo(i) = value` for each `i` from 1 up to `n`. It has `2n + 2` events. It rejects the same inputs as `sumTo`.
- `maxStackDepth(trace)` returns the most calls waiting at once in a trace. A `call` event adds one, and a `base` or `return` event removes one. For `sumToTrace(n)` it returns `n + 1`.
- `BasicRecursionOracle` has no recursion. `sumToLoop` adds in a loop, `sumToFormula` computes `n * (n + 1) / 2`, `digitSumLoop` peels digits in a loop, and `sumToTraceLoop` writes the trace with two loops.

## What the problem classes promise

- `SumDigitsBaseK.sumBase(n, k)` answers problem 1837 for `1 <= n <= 100` and `2 <= k <= 10`.
- `CountAndSay.countAndSay(n)` answers problem 38 for `1 <= n <= 30`.
- `KthBit.findKthBit(n, k)` answers problem 1545 for `1 <= n <= 20` and `1 <= k <= 2^n - 1`.

The problem classes do not validate their input, because the official statement guarantees the limits. They are standalone and do not call the module class.

![Diagram: the contract](../diagrams/basic-recursion-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject a negative input"] --> B
 B["Reject an input above the depth limit"] --> C
 C["Base case returns directly"] --> D
 D["Recursive case calls a smaller input"] --> E
 E["Trace has two n plus two events"]
```

</details>


## What the class does not promise

No tail-call removal. Java does not remove tail calls, so a deep recursion always uses stack. No speed claim: the tests check answers against loops and formulas, not time. No online verdict: the saved official records carry no Java method templates, so the method names are our own.
