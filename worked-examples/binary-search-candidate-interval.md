# A binary-search trace must explain every removed index

[Repository](../README.md) · [Searching](../06-searching-algorithms/README.md) · [Binary search](../06-searching-algorithms/notes/02-binary-search.md)

Use values [-7,-2,0,4,4,9,15]. Bounds are inclusive. A probe records low,high,middle and the observed value before any update. The [demo](../06-searching-algorithms/src/main/java/atlas/searching/BinarySearchDemo.java) prints the same records, and [tests](../06-searching-algorithms/src/test/java/atlas/searching/BinarySearchTest.java) check them.

## A successful search

Target 9 begins with candidates 0..6. Middle 3 holds 4. All positions 0..3 hold values at most 4, so each is too small. Low becomes 4, high stays 6. Middle 5 now holds 9 and returns 5. Index 4 was not read. Its value did not have to be known, because it was in the surviving interval until equality ended the task.

Two probes found the answer. They are not two primitive Java comparisons in total. The first probe checks equality and direction; the second checks equality. The trace intentionally counts observations, not machine instructions.

## An absent target

Target 3 also begins 0..6 and observes middle 3,value 4. Every position 3..6 is too large, so high becomes 2. The next interval 0..2 observes middle 1,value -2. Every position 0..1 is too small, so low becomes 2. Now interval 2..2 observes 0. It is too small, so low becomes 3. Low 3 exceeds high 2. Return - 1 without reading index 3 again.

![Diagram: binary search candidate interval](diagrams/binary-search-candidate-interval.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Target 3<br/>Candidates 0..6; middle 3 has 4"] --> B["Discard 3..6 as too large<br/>Keep 0..2"]
 B --> C["Middle 1 has -2<br/>Discard 0..1 as too small"]
 C --> D["Keep 2..2; middle 2 has 0"]
 D --> E["Discard index 2 as too small"]
 E --> F["low 3 exceeds high 2<br/>No candidates; return -1"]
```

</details>

At each row the discarded positions have a mathematical reason to be irrelevant. At the end the interval is empty, not merely unvisited. That distinction is the absence proof.

## Equality does not find a boundary

Target 4 returns index 3 at the first probe. Index 4 also stores 4. Any-match search is done, but last occurrence is not answered. An array of five equal 4s returns 2, which is neither boundary. To find the first equality, equality cannot simply end the search. It must preserve a candidate and continue toward the left, or use a boundary predicate with its own invariant. The detailed later boundary source entries remain planned.

## A deliberately invalid input

For unsorted [5,1,4],target 5, low 0,high 2,middle 1 observes 1. The ordinary rule sets low 2, losing the true answer at 0. Middle 2 observes 4 and the loop returns -1. This is not an off-by-one bug. It is a failed sorted-order precondition.

`checkedIndex` rejects that array before searching. `anyIndex` does not promise a correct result on it. A lucky result for another target would not validate the algorithm for unsorted arrays. The [sorted-space guide](../patterns/binary-search-sorted-space.md) separates checking order from trusting it.

## The maximum numeric domain without a giant array

Practice 374 gives candidates 1..n and a comparison oracle. Let n=Integer.MAX_VALUE and pick=n. A safe long midpoint first guesses 1073741824, hears too low and keeps 1073741825..2147483647. Repeated halving eventually guesses 2147483647 and hears equal. At most 31 oracle calls are needed. No billion-element allocation is involved.

The generic method also uses long for the bounds after the update. If an inconsistent callback always reports too low, low can become 2147483648 and the loop can end safely. It throws rather than wrapping into a negative guess. This defensive behavior does not change the official stable-oracle promise. An oracle that falsely returns 0 cannot generally be exposed by one call.

## Ownership and cost checks

The array remains unchanged. A trace stores observed values, not references to array cells, so later caller mutation does not rewrite past observations. The probe list is copied into an immutable snapshot. Recording it uses O(log(n+1)) space, whereas the plain search uses O(1). These are different APIs with different storage needs.

For n=0 there are no probes. For n=1 at most one. For n=2 at most two. For n=7 at most three, matching both examples. The tests also generate every ternary array of lengths 0..8, sort each, compare membership against a scan, inspect every bound transition and check floor(log2(n))+1 as the probe limit. The generated cases include duplicates; they do not assume the returned index equals the scan's first match.

Next compare [preprocessing choices](../comparisons/binary-search-order-preprocessing-and-answer.md) and use the [practice page](../problem-sets/binary-search-practice.md) to implement the contract without a trace.
