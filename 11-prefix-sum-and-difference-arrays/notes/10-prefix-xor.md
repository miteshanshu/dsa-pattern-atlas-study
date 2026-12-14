# Prefix XOR

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one array

Take the array `1 3 4 8`. Someone asks for the XOR of a range, then another range, then thirty thousand more. Walking every range value by value answers each in time proportional to its length. There is a faster shape: keep the running XOR from the start of the array to every boundary. The XOR of `1 3` is 2, of `1 3 4` is 6, of the whole array is 14. The XOR from index 1 to 2 is `3 4` = 7, and it falls out of two boundaries: the running XOR up to 3, which is 6, cancels against the running XOR up to 1, which is 1, leaving `6 ^ 1 = 7`.

The lessons before this one ran the same prefix shape with addition: [Subarray Sum Divisible by K](09-subarray-sum-divisible-by-k.md) folded the prefix modulo a divisor. This row swaps addition for XOR. Addition undoes itself with subtraction; XOR undoes itself with XOR, because every value is its own inverse. That is the cancellation the PDF names: XOR Cancellation.

## What the task asks

I get an array and a family of questions about the XOR of its runs: answer range queries, or count triplets whose two halves carry the same XOR. The array is read-only and the questions repeat, so a stored prefix pays for itself.

## The one idea

Write `pre[j]` for the XOR of the first `j` values, with `pre[0] = 0`. The XOR of a run from `i` to `j` is `pre[j + 1] ^ pre[i]`: the shared prefix appears in both boundaries and cancels, because `x ^ x = 0` and `x ^ 0 = x`. Two boundaries with equal prefix XORs close a run whose total XOR is 0, which is exactly what the counting question of this row needs. The map stores, for each prefix value, how often it appeared and at which positions, seeded with prefix 0 seen once at position 0.

![Diagram: Prefix XOR](../diagrams/10-prefix-xor.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["pre[0] = 0 before the array"] --> B
 B["Fold each value into the running XOR"] --> C
 C["Range XOR = right boundary ^ left boundary"] --> D
 D["Equal boundaries close a zero-XOR run"]
```

</details>

[Editable diagram](../diagrams/10-prefix-xor.mmd).

The code is the class [PrefixXor](../src/main/java/atlas/prefixxor/PrefixXor.java). Its `prefixXors` builds the boundary array. `rangeXorQueries` answers problem 1310 with one cancellation per query. `countTriplets` answers problem 1442 by turning equal halves into equal prefix XORs. `xorOfArray` answers problem 1486, the running XOR of a generated array, which needs no stored prefix at all.

## Three uses

The first use is the plain accumulation. Problem 1486 asks for the XOR of `start, start + 2, start + 4, ...`, and one running value answers it, because the array is generated, not given. It is the warm-up that fixes the operator.

The second use is the row itself. For problem 1310 the prefix XORs of `1 3 4 8` are `0 1 2 6 14`, and each query is one lookup and one XOR: `[1, 2]` is `pre[3] ^ pre[1] = 6 ^ 1 = 7`. The [ledger](../worked-examples/prefixxor-ledger.md) answers all four official queries step by step.

The third use turns a comparison into an equality. In problem 1442 a triplet `i < j <= k` is good when the two halves carry the same XOR, and equal halves mean the whole run `i..k` XORs to 0, which means its two boundaries carry equal prefix XORs. Each earlier boundary with the same prefix closes runs, and each run of length `L` offers `L - 1` places to split it, so the map keeps both a count and a sum of positions.

## A trace of the sample

The printed run of the class is:

- `arr=[1, 3, 4, 8]`
- `queries=[[0, 1], [1, 2], [0, 3], [3, 3]]`
- `rangeXor=[2, 7, 14, 8] oracle=[2, 7, 14, 8]`
- `n=5 start=0`
- `op=8 oracle=8`
- `t=[2, 3, 1, 6, 7]`
- `triplets=4 oracle=4`
- `u=[1, 1, 1, 1, 1]`
- `triplets=10 oracle=10`

## Cost

Building the prefix array is one pass, O(n) time and O(n) space, and each query after that is O(1). The triplet count is one pass with a map, O(n) expected time. The [comparison page](../comparisons/prefixxor-versus-walks.md) sets the walk against answering every query by hand.

## Mistakes worth naming

- Forgetting the seed `pre[0] = 0`. A range that starts at the first value cancels against it.
- Answering a query as `pre[right] ^ pre[left]`. The right boundary belongs one past the run: `pre[right + 1] ^ pre[left]`.
- Building the prefix array for a single one-off question. One range is cheaper walked directly; the prefix pays when questions repeat.
- In problem 1442, counting pairs of equal boundaries as the answer. Each pair closes one zero-XOR run, and a run of length `L` contributes `L - 1` triplets, one per split.
- Assuming XOR needs `long`. XOR is bitwise and stays inside the `int` range; there is no carry and no overflow.
- Reaching for a window with two edges. XOR does not move in one direction as an edge moves, so no shrinking rule exists.

## Recognizing it in a problem

The cues are bitwise XOR over runs of a fixed array, repeated questions about ranges, or a condition that two parts of a run match in XOR. Equality of two XORs is the same as one XOR being 0, and a 0 XOR over a run is the same as two equal boundaries. If the operator were addition rather than XOR, that is the earlier prefix sum lessons; if the question is the longest awesome substring or the beautiful subarrays, those already appear in the hashing chapter.

## Habits that keep it correct

Write the boundary convention in words before coding: `pre[j]` covers the first `j` values, so a range `[l, r]` is `pre[r + 1] ^ pre[l]`. Test the empty prefix, a single value, and a value XORed with itself. Check the prefix answers against a direct walk of every query on small random arrays. The tests in this lesson check 3000 random query batches and 3000 random arrays against direct oracles.

## Questions to answer before moving on

1. Why does the XOR of `arr[l..r]` equal `pre[r + 1] ^ pre[l]`?
2. Why does every value cancel itself under XOR?
3. In problem 1442, why does `a == b` mean the whole run `i..k` XORs to 0?
4. Why does a zero-XOR run of length `L` contribute `L - 1` triplets?
5. When is a stored prefix array the wrong tool?

## Where to go next

The [proof page](../explanations/prefixxor-proof.md) turns these claims into an invariant. The [contract page](../explanations/prefixxor-contract.md) fixes the input rules. The [comparison](../comparisons/prefixxor-versus-walks.md) sets the prefix against direct walks. The [worked ledger](../worked-examples/prefixxor-ledger.md) follows the sample step by step. The [practice set](../problem-sets/prefixxor-practice.md) lists three problems, and the solutions are [1486](../solutions/xor-operation-1486.md), [1310](../solutions/xor-queries-1310.md) and [1442](../solutions/triplet-xor-1442.md). The reusable pattern is [XOR Cancellation](../../patterns/xor-prefix-cancellation.md).
