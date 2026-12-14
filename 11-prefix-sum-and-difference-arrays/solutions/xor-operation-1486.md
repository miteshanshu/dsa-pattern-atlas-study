# Solution: XOR Operation in an Array (1486)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution: XOR Operation in an Array (1486)](../diagrams/prefixxor-solution-1486.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["xor starts at 0"] --> B
 B["value i is start + 2*i"] --> C
 C["Fold each value in"] --> D
 D["One pass, no stored array"]
```

</details>

[Editable diagram](../diagrams/prefixxor-solution-1486.mmd).

## Problem and contract

[Problem 1486](https://leetcode.com/problems/xor-operation-in-an-array/): given integers `n` and `start`, with `nums[i] = start + 2 * i`, return the bitwise XOR of all elements of `nums`. Constraints from the saved official statement: `1 <= n <= 1000`, `0 <= start <= 1000`. Official examples: `n = 5, start = 0` gives 8, and `n = 4, start = 3` gives 8.

## Approach

The array is generated, not given, so nothing is stored. One running value folds in `start + 2 * i` for each `i`. This is the accumulation half of the prefix idea: the same fold the prefix array records, kept in a single variable because no question ever looks back.

## Native code

```java
import java.util.Objects;

/** Standalone solution: the XOR of the n values start, start + 2, start + 4, and so on, accumulated in one walk. */
public final class XorOperation {
    public int xorOperation(int n, int start) {
        int xor = 0;
        for (int i = 0; i < n; i++) xor ^= start + 2 * i;
        return xor;
    }
}
```

## Complexity

O(n) time, O(1) space.

## What was tested

The official examples above. Against the built-array oracle on 2000 random `n` and `start`, against the main class of the row on the same inputs, and on 30,000 independently checked cases from a separate harness. The largest official input `n = 1000, start = 1000` runs against the main class.

## Mistakes to avoid

- Building the array first: the statement generates it, and a running value is enough.
- Starting the accumulator anywhere but 0, the XOR identity.

## A dry run on n = 5, start = 0

The generated values are `0 2 4 6 8`. The running XOR walks `0, 0, 2, 6, 0, 8` and returns 8, matching the official explanation.

## Why one value is enough

XOR is associative and commutative, so the total is the same in any grouping, and folding left to right visits each value once. No question about this problem references a range, so no boundary needs to be stored.
