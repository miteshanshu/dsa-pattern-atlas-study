# A minimum witness is not always a sorted split

[Minimum lesson](../06-searching-algorithms/notes/10-find-minimum-in-rotated-array.md) · [Pattern](../patterns/pivot-based-minimum-search.md) · [Repository](../README.md)

I need to decide what the returned index means before using it elsewhere. For distinct values, minimum index, strict internal drop and normalised rotation split coincide, except that unrotated input uses index 0 by convention. With duplicates these descriptions can disagree.

![Diagram: A minimum witness is not always a sorted split](diagrams/rotated-minimum-witness-and-split.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Duplicate input: 1 1 1 2 1"] --> N1
 N1["Mid 2 and right 4 both hold 1"] --> N2
 N2["Drop index 4; an equal minimum survives"] --> N3
 N3["Continue to minimum witness index 0"] --> N4
 N4["Strict drop was at index 4"] --> N5
 N5["Correct value does not promise sorted split"]
```

</details>

## One counterexample settles the contract

In `[1,1,1,2,1]`, indices 0, 1, 2 and 4 all hold a minimum. Only index 4 follows a strict drop from 2 to 1. Starting at 4 and walking cyclically gives `[1,1,1,1,2]`. Starting at 0 gives the original unsorted physical order. A method that promises any minimum can return 0 correctly while a caller treating 0 as a sorted split is wrong.

The duplicate loop starts `[0,4]`, mid 2. Equality between 1 and 1 lets it remove 4. The minimum value survives at 2. A smaller-middle comparison then keeps [0,1], and one more equal-endpoint removal reaches 0. Every move obeyed the minimum-witness invariant. The loop never promised to preserve the strict drop.

## An induction with the right strength

For a nonempty valid rotation, there is at least one occurrence of the global minimum in `[low,high]`. This is true initially. When middle exceeds right, the smaller run starts strictly after mid, so removing the prefix is safe. When middle is smaller, a minimum exists at mid or before it. When middle equals right, any claim that the removed endpoint is the sole minimum is contradicted by the equal middle value, which remains.

The next interval is a nonempty proper subinterval. Thus termination follows from a nonnegative integer measure, high-low, that decreases. The last position is a minimum. Distinctness is needed only to convert that witness into the unique position and to avoid equality shrink steps.

## Why duplicate equality is genuinely weak

The arrays `[1,0,1,1,1]` and `[1,1,1,0,1]` have identical low, mid, high values initially. The minimum lies on opposite sides. No rule based only on those equal endpoint values can select one half safely for both arrays. Shrinking one endpoint retains information that a half-discard would throw away.

For worst-case reasoning, compare an all-ones array with arrays containing a single zero at an unread position. Every such array is a valid rotated nondecreasing array. Until enough positions have been inspected, the observed ones cannot rule out a zero elsewhere. This gives a linear worst-case probe requirement. It does not imply that every duplicate input takes linear time, or that a particular average follows without an input model.

## Certification versus trusted input

The checked methods count descents around the circular edge sequence. A nondecreasing sorted rotation has at most one strict descent around the circle; all-equal values have none. More than one descent cannot be repaired by a single cut. For the distinct domain equal adjacent circular edges are rejected too. With one descent and all other edges strictly increasing, repeated nonadjacent values are impossible. This avoids allocating a HashSet just to certify distinctness.

The wrap edge matters. `[2,1,3]` has only one internal descent, but also a descent from 3 back to 2. It is not a sorted rotation. An internal-only count would accept it wrongly. Empty and singleton arrays are admitted by the generic checked API, before any wrap-edge comparison.

Certification touches each position. Its linear cost must not disappear inside a method described as logarithmic. The standalone judge solutions trust the official structure. The checked adapters enforce it for local use and are labelled linear overall.

## Ownership and limits

The algorithms only read values. They return indices and immutable trace records rather than retaining the input array. A trace copies the supplied step list, and later changes to the caller's list do not alter it. No thread-safety promise exists if the array is being changed during the call. Null and malformed structure are different from an empty result.

## Questions to explain without memorising

Why may a minimum occurrence be deleted safely? Another equal value remains. Why can a scan return a different index? It promises the first physical minimum, while the fast duplicate loop promises any occurrence. Why is a unique minimum index a useful split? Every value before the drop belongs to the high run, and every later value to the low run. Why not use the same argument with duplicate witnesses? Equal minima can lie on both physical ends. [The comparison guide](../comparisons/rotated-minimum-scan-and-boundary-search.md) turns these contracts into an approach choice.
