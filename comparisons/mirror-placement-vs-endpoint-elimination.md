# Mirror placement, endpoint elimination and ownership

Two loops can begin with left=0,right=n-1 and still answer different questions. Reversal places every occurrence at a specified mirror position. Sorted pair search asks whether some two distinct positions satisfy a target equation. A safe swap is an update primitive; a fresh buffer is a different storage contract. I separate those decisions before choosing an implementation.

## Shared shape, different unfinished work

Both reversal and sorted pair elimination can keep a shrinking interval. The interval does not mean the same thing. In reversal it holds original payloads whose mirror placements are unfinished. Outside it, output positions are final. In sorted pair existence it represents candidate endpoints; rejected endpoints no longer have a possible partner among what remains.

This difference explains movement. Reversal settles two partners and moves both boundaries. If the smallest/largest sorted values sum below a target, pair elimination discards only the smallest; the largest may still pair with another remaining value. Copying a movement rule without its invariant changes the algorithm.

## Mirror placement does not require sorted values

Take [4,1,3]. Reversal swaps four/three to make [3,1,4], then leaves the center alone. The proof uses indices, not payload inequalities. Sorting is unnecessary and would also change the old order being mirrored.

The same original has a target-four pair, one/three. Applying a sorted-only rule to its endpoints sees four+three=seven, drops three, then sees four+one=five and drops one. It misses the valid pair. Unsorted input invalidates that elimination argument. This is not a failure of two pointers as a variable count; it is a failure to prove the move.

The existing [sorted pair guide](../patterns/two-pointers.md) retains its nondecreasing-input assumption. The new generic [Two Pointers guide](../patterns/two-pointers-boundaries.md) distinguishes the family and implements mirror placement. They are not merged by silently changing an earlier reviewed method's preconditions.

## Fresh output versus caller-visible writes

For the range [1,4) of [9,2,7,4,5], a fresh reversed-range copy is [4,7,2]. Its length is three and the original stays unchanged. A range mutator instead leaves the five-slot caller object as [9,4,7,2,5]. Its outside slots and identity stay fixed; aliases see the interior changes.

Both contain a reversed view of the selected original values. They are not interchangeable return contracts. If a caller requests mutation, changing only a local parameter to refer to a copy does not change its object. If it requests preservation, swapping through a shared alias violates it. The [source note](../04-arrays/notes/05-reverse-an-array.md) implements and tests both contracts explicitly.

![Diagram: mirror placement vs endpoint elimination](diagrams/mirror-placement-vs-endpoint-elimination.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Required output is reversed order<br/>Positions choose mirror partners"] --> B["Read-only original<br/>Produce a fresh reversed result<br/>Count its k result slots"]
 B -. "Alternative ownership" .-> C["Caller-visible mutation<br/>Use saved-value endpoint swaps<br/>Constant auxiliary state"]
 C --> D["Both reversal choices are linear<br/>Neither requires sorted values"]
 D -. "Different output contract" .-> E["Target-pair search<br/>Discard by a proved inequality<br/>Unsorted endpoints are not enough"]
```

</details>

[Editable source](diagrams/mirror-placement-vs-endpoint-elimination.mmd).

## What gets optimized

The direct copy is already linear. A length-k copy writes k result slots. An in-place reversal performs floor(k/2) swaps, each with two array writes and one saved scalar. Both have Theta(k+1) work in the usual array-word model. A claim of a quadratic-to-linear improvement would be invented here.

The important reduction is new result storage, and it applies only if changing the original is permitted. Fresh copying retains k new slots. Swapping uses constant auxiliary state and produces its result in the old object. A complete clone-then-swap workflow still allocates k slots, and its read-only preservation comes from that clone, not from the mutator magically becoming nondestructive.

Sorted pair elimination on an already-sorted range has linear worst-case work and may return early. If sorting is added, include its time/storage and preserve original index identity when required. It is not a reversal optimization because it answers another output question.

## When the swap loop is not the whole method

[Reverse String 344](../problem-sets/reverse-string.md) receives a mutable char[]. Its endpoint method really uses O(1) auxiliary workspace and updates the supplied array. Its buffer/copyback baseline produces the correct sample content but violates the official space requirement.

[Reverse Prefix of Word 2000](../problem-sets/reverse-prefix-of-word.md) receives an immutable String and returns a String. Its char-array endpoint loop uses constant scalar state, but obtaining that array and constructing the result are linear copies. Both direct mapping and copied-array swapping have linear storage on a changed prefix case. The inner-loop slogan cannot replace a complete API cost.

## Choosing the method from a concrete contract

If exact mirror order is requested and the original must survive, choose a fresh result. If the old object must change, validate its range and use a safe saved-value swap. Neither requires sortedness. If instead the answer is a target pair, ask whether sorted candidate elimination has a valid ordering proof; otherwise consider enumeration or complement lookup under the actual duplicate/index requirements.

If the desired answer is a scalar sum or maximum, there may be no reason to reverse anything. If only visit order must change, a reverse traversal may be sufficient. If the caller expects human-text characters rather than Java char units, a raw char[] reversal is not automatically the same operation. The unit and object contract are part of selecting the method.

## Mistakes, counterexamples and boundary checks

A center position in an odd reversal maps to itself. Swapping every original index with its mirror undoes each pair. Overwriting left then assigning right from the changed left loses the old left value. Invalid half-open endpoints must reject before writes, not after a partial result.

Empty/singleton arrays test setup and stopping. Duplicates test whether an implementation incorrectly relies on distinct values. Full-int min/max payloads test unnecessary arithmetic swapping. A full reversal and a strict interior range test different outside-preservation obligations. An involution test alone is weak because doing nothing twice also returns the original; use independent expected results too.

## Revision answers

Are Two Pointers and In-place Swapping competing alternatives? No. One chooses positions and proves movement; the other preserves payloads during a write. Can two-pointer reversal handle unsorted input? Yes, because mirror positions do not depend on order comparisons. Does O(1) auxiliary state erase output storage? No. Can an identical sample output prove two APIs interchangeable? No, aliases, mutation, identity and memory requirements can differ.

[Arrays](../04-arrays/README.md) | [In-place Swapping](../patterns/in-place-swapping.md) | [Pattern recognition](../PATTERN-RECOGNITION.md) | [Root](../README.md)
