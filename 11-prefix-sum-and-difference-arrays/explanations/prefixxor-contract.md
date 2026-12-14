# Contract: Prefix XOR

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

This page fixes the input rules the [lesson](../notes/10-prefix-xor.md) and the code rely on.

## The row itself

- The prefix array of an `int` array: `pre[0] = 0`, `pre[i + 1] = pre[i] ^ arr[i]`.
- A range XOR over `arr[l..r]` is `pre[r + 1] ^ pre[l]`, with `0 <= l <= r < arr.length`.
- `null` arrays or queries: rejected with `NullPointerException`.
- Empty array: allowed; the prefix array is `{0}` and a range query is not valid on it.
- XOR is bitwise: values stay inside the `int` range, no `long` is needed, and there is no notion of sign or overflow.

## Problem 1486, XOR Operation in an Array

- `1 <= n <= 1000`, `0 <= start <= 1000` per the saved official statement.
- The array is generated as `nums[i] = start + 2 * i` and never stored; one running value answers it.
- `n < 1`: rejected with `IllegalArgumentException` in the class; the standalone solution assumes the official constraints.

## Problem 1310, XOR Queries of a Subarray

- `1 <= arr.length, queries.length <= 3 * 10^4`, `1 <= arr[i] <= 10^9`, `0 <= left <= right < arr.length` per the saved official statement.
- The array is read-only across the queries, which is exactly when a stored prefix pays.
- Values reach 10^9 but XOR never carries, so the `int` prefix array is enough.

## Problem 1442, Count Triplets That Can Form Two Arrays of Equal XOR

- `1 <= arr.length <= 300`, `1 <= arr[i] <= 10^8` per the saved official statement.
- A triplet is `i < j <= k` with the XOR of `arr[i..j-1]` equal to the XOR of `arr[j..k]`.
- The count stays in `int` for these constraints; the code accumulates in `long` and casts once.

## Errors the code raises

The class [PrefixXor](../src/main/java/atlas/prefixxor/PrefixXor.java) rejects `null` arrays and query arrays on every method, and a size below 1 in `xorOfArray`. The standalone solutions assume the official constraints above and do not re-check them.

![Diagram: the contract](../diagrams/prefixxor-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Empty array allowed, null rejected"] --> B
 B["pre[0] = 0 is the seed"] --> C
 C["Range l..r uses boundaries l and r+1"] --> D
 D["XOR stays in int, no carry"] --> E
 E["Triplet count accumulated in long"]
```

</details>

[Editable diagram](../diagrams/prefixxor-contract.mmd).
