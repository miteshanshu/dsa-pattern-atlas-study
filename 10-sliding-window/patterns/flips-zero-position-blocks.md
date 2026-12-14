# A longest range sits between excluded zeros

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Keep the zero positions

Let p list the indices of all zeros in order. Suppose there are z zeros. If budget >= z, the whole input is affordable, including when budget is Integer.MAX_VALUE. Return the full nonempty range, or canonical empty for empty input, after whole-input validation.

Otherwise budget k is smaller than z. A maximal affordable nonempty range can be extended until it touches an array edge or the next excluded zero. It contains exactly k consecutive zero positions, except that k=0 means an uninterrupted run between neighboring zeros. Enumerate the first included zero number f from 0 through z-k. Its left boundary is 0 when f=0, otherwise p[f-1]+1. Its exclusive right boundary is n when f+k=z, otherwise p[f+k]. Both excluded boundary zeros stay outside the range.

A candidate between adjacent zeros can be empty when k=0. It never replaces canonical empty or a positive best range. For k>0, each candidate contains exactly k zeros. Recording zeros=k is therefore correct. If the whole array fits, record its actual z instead.

## Why no optimum is missed

Take any affordable range. Extend it left and right while remaining affordable. With k<z, a maximum-length extension either reaches array boundaries or is blocked by excluded zeros. If it used fewer than k zeros, it could cross an adjacent excluded zero and extend farther, unless all zeros were already included. That last case contradicts k<z. Its included zeros are therefore one consecutive block of k positions and it appears in the enumeration. For k=0, the same argument gives a gap between consecutive excluded zeros.

For demo zero positions [1,4,5,9] and k=2, candidates are [0,5), [2,9) and [5,10). Their lengths are 5,7,5. The middle block includes zeros 4 and 5, and its excluded neighbors are 1 and 9. This directly explains the final flip plan.

Building positions costs O(n) time and space. The enumeration has z-k+1 candidates, also O(n). An int array of length n avoids n+2 sentinel-allocation arithmetic. The guard k>=z occurs before any f+k expression, so very large budgets cannot overflow that sum. See the [contract guide](flips-contract-and-plan.md).

The [repaired scan](flips-feasible-start-frontier.md) keeps only the current counter, while this method exposes why an entire prefix of starts is skipped. A native 1004 adapter uses a queue of zero positions to jump beyond the oldest forbidden zero. Its explicit queue takes O(n) space; it is not the scalar implementation under another name.

## Visual reasoning

![Diagram: A longest range sits between excluded zeros](../diagrams/flips-zero-blocks.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
A["Zero positions: 1, 4, 5, 9; budget 2"] --> B["First block includes zeros 1 and 4"]
B --> C["Candidate [0,5), length 5"]
C --> D["Next block includes zeros 4 and 5"]
D --> E["Candidate [2,9), length 7"]
E --> F["Last block includes zeros 5 and 9"]
F --> G["Candidate [5,10), length 5"]
G --> H["Choose [2,9); exclude neighbors 1 and 9"]
```

</details>

The [editable diagram](../diagrams/flips-zero-blocks.mmd) and [SVG export](../diagrams/flips-zero-blocks.svg) keep this argument separate from the other guides.
