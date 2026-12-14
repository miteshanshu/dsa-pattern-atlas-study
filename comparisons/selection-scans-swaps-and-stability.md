# Measure comparisons, swaps and writes separately

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Measure comparisons, swaps and writes separately](diagrams/selection-scans-swaps-and-stability.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Define the movement contract"] --> B["Equal-key order required?
Use stable movement"]
 B --> C["Otherwise ask if full
suffix scans are affordable"]
 C --> D["If yes: ordinary selection
Quadratic key comparisons"]
 D --> E["At most n-1 real swaps
Two array writes each"]
 E --> F["If scans are too slow
Use output and key bounds"]
 F --> G["Rank, bounded counts, efficient sorting
are different choices"]
```

</details>

[Editable diagram](diagrams/selection-scans-swaps-and-stability.mmd) | [SVG](diagrams/selection-scans-swaps-and-stability.svg)

All these implementations can produce a nondecreasing sequence, but that says little about their cost or identity behavior. I first name the operation being counted. A comparison reads keys. A swap exchanges two endpoints. An array write stores one value in one array slot. A temporary assignment is not an array write here.

## Immediate exchange versus delayed selection

On [4,3,2,1], exchangeOnDiscovery swaps at every smaller discovery. Its pass states end as [1,4,3,2], [1,2,4,3] and [1,2,3,4]. There are six swaps, twelve array writes and six comparisons. Delayed selection ends its passes as [1,3,2,4], [1,2,3,4] and unchanged. It needs two swaps, four writes and the same six comparisons.

Remembering a minimum index removes unnecessary movement within a pass. It does not remove the work of finding the minimum. Both loops have exact n(n-1)/2 comparisons. Calling this an optimisation must say what improved.

## Selection versus adjacent bubble

Selection certifies a final prefix with a full suffix scan. Left-to-right bubble certifies a final suffix through neighbor comparisons. Ordinary selection is not stable because one distant swap can cross equal keys. Strict bubble is stable because it never exchanges an equal adjacent pair.

Bubble's swap count equals strict inversions. Selection's does not. Reverse [4,3,2,1] has six inversions but selection uses two swaps. Selection's sorted input still needs six comparisons at n=4, while the adaptive bubble implementation can stop after three no-swap comparisons. Yet a no-swap selection pass cannot stop: [1,3,2] disproves that rule.

## Stable selection versus insertion-style shifts

Stable selection scans the whole suffix for the first minimum, shifts the intervening range right, then inserts it. This preserves ties but can make quadratic writes. Insertion-style processing instead takes the next key and searches its place within the sorted prefix. Its comparison schedule is different and can exploit already sorted order. Sharing a sorted-prefix picture does not make their invariants or counts interchangeable.

stableItems reports comparisons, zero pair swaps, and actual array writes. For [2A,2B,1C] the count is three comparisons, three writes and two passes. These three writes are two shifts plus insertion of C. Reporting zero swaps does not mean no movement.

## Few writes is not a universal optimum

The guarded selection sorter uses at most n-1 swaps and 2(n-1) array writes. For distinct keys, it also attains minimum arbitrary-swap count for the fixed destination permutation: fixing a nontrivial cycle takes one fewer swap than its cycle length. That statement is about distinct-key destinations and swaps, not writes. Equal keys can have several legal final identity orders, so do not transfer that minimal-swap claim to duplicates.

[2,3,1] is a three-cycle. Selection needs two swaps, four writes. Saving 2 locally, writing 1 to position 0, 3 to position 2 and 2 to position 1 takes three array writes. The linear bound is useful, but it is not a proof that selection minimises all storage writes. The source ledger reconciles different counting conventions and an overbroad community claim.

## Select by the actual contract

For [1051](../solutions/height-checker-selection-1051.md), sorting a copy preserves original positions and quadratic work fits n<=100. For [215](../solutions/kth-largest-bounded-215.md), a rank among up to 100000 values does not justify repeated full scans; the verified bounded key range permits counting. For [41](../solutions/first-missing-positive-placement-41.md), the required linear time rules selection out, while value-to-index placement can settle destinations without searching for minima.

These practice extensions do not complete later heap, cyclic-placement or counting-sort source rows. Read [minimum selection](../patterns/minimum-selection-scan.md), [distant swapping](../patterns/distant-swap-placement.md) and the [pass ledger](../worked-examples/selection-prefix-ledger.md). Explain what remains invariant after each pass before choosing an alternative.
