# Solution: XOR Queries of a Subarray (1310)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution: XOR Queries of a Subarray (1310)](../diagrams/prefixxor-solution-1310.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["pre[0] = 0"] --> B
 B["pre[i+1] = pre[i] ^ arr[i]"] --> C
 C["Query l..r"] --> D
 D["pre[r+1] ^ pre[l]"]
```

</details>

[Editable diagram](../diagrams/prefixxor-solution-1310.mmd).

## Problem and contract

[Problem 1310](https://leetcode.com/problems/xor-queries-of-a-subarray/): given an array `arr` of positive integers and queries `[left, right]`, return the XOR of `arr[left..right]` for each query. Constraints from the saved official statement: `1 <= arr.length, queries.length <= 3 * 10^4`, `1 <= arr[i] <= 10^9`, `0 <= left <= right < arr.length`. Official examples: `arr = [1,3,4,8]` with queries `[[0,1],[1,2],[0,3],[3,3]]` gives `[2,7,14,8]`, and `arr = [4,8,2,10]` with `[[2,3],[1,3],[0,0],[0,3]]` gives `[8,0,4,4]`.

## Approach

The row's own walk. Build the prefix XORs once: `pre[0] = 0` and `pre[i + 1] = pre[i] ^ arr[i]`. Each query is `pre[right + 1] ^ pre[left]`, because the shared prefix appears in both boundaries and cancels. The values reach 10^9 but XOR never carries, so an `int` prefix array is enough.

## Native code

```java
import java.util.Objects;

/** Standalone solution: answer each range XOR query from the prefix XORs, since a shared prefix cancels. */
public final class XorQueries {
    public int[] xorQueries(int[] arr, int[][] queries) {
        Objects.requireNonNull(arr, "arr");
        Objects.requireNonNull(queries, "queries");
        int[] pre = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) pre[i + 1] = pre[i] ^ arr[i];
        int[] answer = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            answer[i] = pre[queries[i][1] + 1] ^ pre[queries[i][0]];
        }
        return answer;
    }
}
```

## Complexity

O(n + q) time, O(n) space.

## What was tested

The official examples above. Against a direct walk of every query on 2000 random batches, against the main class of the row on the same batches, and on 30,000 independently checked cases from a separate harness. A 30,000-value array with edge and full-range queries runs against the main class.

## Mistakes to avoid

- Answering `pre[right] ^ pre[left]`: the right boundary sits one past the run.
- Dropping the seed `pre[0] = 0`: a range starting at the first value cancels against it.
- Walking every query: 30,000 queries over 30,000 values is hundreds of millions of steps.

## A dry run on 1 3 4 8

The boundaries are `0 1 2 6 14`. Query `[1, 2]` is `pre[3] ^ pre[1] = 6 ^ 1 = 7`, and `[3, 3]` is `pre[4] ^ pre[3] = 14 ^ 6 = 8`. The full table is in the [ledger](../worked-examples/prefixxor-ledger.md).

## Why the cancellation is exact

`pre[r + 1]` and `pre[l]` share the XOR of the first `l` values, and `x ^ x = 0` removes it, leaving exactly `arr[l..r]`. The [proof page](../explanations/prefixxor-proof.md) carries the algebra.
