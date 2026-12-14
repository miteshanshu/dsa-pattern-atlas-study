# Arrays through dependency and state

## What this topic covers

An array gives each value a position. These patterns ask which positions matter, which data must survive a write, and which state can replace repeated work. The first twenty-nine source rows are privately published through Search in Matrix, with successful exact CI and independent backup. Published Atlas coverage is 68/784 reviewed, 716 unfinished. 2D Subarray Problems is locally reviewed and registered, not yet pushed. Later rows remain unfinished.

## Why it matters, uses and prerequisites

Arrays hold inputs, intermediate state and explicit outputs throughout DSA. Their fixed positional meaning makes ordering, ownership and legal indexing important. Start with [arrays and basic collections](../01-programming-fundamentals/notes/08-arrays-and-basic-collections.md), [for loops](../01-programming-fundamentals/notes/04-for-loops.md), [linear complexity](../02-time-and-space-complexity/notes/07-linear-complexity-o-n.md) and [method contracts](../patterns/method-contracts.md).

## Fundamental terms

A processed prefix contains visited earlier positions. A processed suffix contains visited later positions. An invariant states exactly what their retained summary means. Strictly before or after excludes the current position. A copied reference shares the original array; a fresh result has different slots. Auxiliary state and returned storage are different costs.

## Complete source subtopic and technique index

1. [Array Traversal](notes/01-array-traversal.md), Linear Scan; Reverse Traversal. Reviewed teaching note.
2. [Insertion & Deletion](notes/02-insertion-and-deletion.md), Element Shifting; In-place Modification. Reviewed teaching note.
3. [Maximum & Minimum Element](notes/03-maximum-and-minimum-element.md), Single-Pass Tracking. Reviewed teaching note.
4. [Second Largest / Smallest](notes/04-second-largest-smallest.md), Multiple Variable Tracking. Reviewed teaching note.
5. [Reverse an Array](notes/05-reverse-an-array.md), Two Pointers; In-place Swapping. Reviewed teaching note.
6. [Array Rotation](notes/06-array-rotation.md), Reversal Algorithm; Modular Indexing; Cyclic Replacement. Reviewed teaching note.
7. [Move Zeroes](notes/07-move-zeroes.md), Two Pointers; Read-Write Pointers. Reviewed teaching note.
8. [Remove Duplicates](notes/08-remove-duplicates.md), Slow-Fast Pointers; HashSet. Reviewed teaching note, privately published.
9. [Missing Numbers](notes/09-missing-numbers.md), Cyclic Sort; XOR; Mathematical Sum. Reviewed teaching note, privately published with successful exact CI.
10. [Duplicate Numbers](notes/10-duplicate-numbers.md), Frequency Array; HashSet; Floyd's Cycle Detection (when constraints permit). Reviewed teaching note, privately published with successful exact CI.
11. [Majority Element](notes/11-majority-element.md), Boyer-Moore Voting Algorithm; Frequency Counting. Reviewed teaching note, privately published with successful exact CI.
12. [Maximum Subarray Sum](notes/12-maximum-subarray-sum.md), Kadane's Algorithm; Prefix Sum. Reviewed teaching note, privately published with successful exact CI.
13. [Subarray Sum Equals K](notes/13-subarray-sum-equals-k.md), Prefix Sum + HashMap. Privately published with successful exact CI.
14. [Longest Subarray](notes/14-longest-subarray.md), Sliding Window (when valid); Prefix Sum + HashMap. Privately published with successful exact CI.
15. [Pair Sum](notes/15-pair-sum.md), Two Pointers; HashMap. Privately published with successful exact CI.
16. [Three Sum](notes/16-three-sum.md), Sorting + Two Pointers. Privately published with successful exact CI.
17. [Four Sum](notes/17-four-sum.md), Sorting + Nested Loops + Two Pointers. Privately published with successful exact CI.
18. [Product Except Self](notes/18-product-except-self.md), Prefix Product + Suffix Product. Privately published with successful exact CI.
19. [Next Permutation](notes/19-next-permutation.md), Pivot Finding; Reverse Suffix. Privately published with successful exact CI.
20. [Sort 0s, 1s and 2s](notes/20-sort-0s-1s-and-2s.md), Dutch National Flag; Three Pointers. Privately published with successful exact CI.
21. [Merge Sorted Arrays](notes/21-merge-sorted-arrays.md), Two Pointers; Reverse Merge. Privately published with successful exact CI.
22. [Stock Buy & Sell](notes/22-stock-buy-and-sell.md), Minimum Price Tracking; Greedy; State-Based DP. Privately published with successful exact CI.
23. [Trapping Rain Water](notes/23-trapping-rain-water.md), Two Pointers; Prefix-Suffix Maximum; Monotonic Stack. Privately published with successful exact CI.
24. [Container With Most Water](notes/24-container-with-most-water.md), Opposite-Direction Two Pointers. Privately published with successful exact CI.
25. [Maximum Product Subarray](notes/25-maximum-product-subarray.md), Running Maximum and Minimum. Privately published with successful exact CI.
26. [Matrix Traversal](notes/26-matrix-traversal.md), Nested Loops; Boundary Simulation. Privately published; exact CI and independent full-history backup verified.
27. [Spiral Matrix](notes/27-spiral-matrix.md), Four-Boundary Traversal. Privately published with successful exact CI.
28. [Matrix Rotation](notes/28-matrix-rotation.md), Transpose + Reverse; Layer-by-Layer Rotation. Privately published with successful exact CI.
29. [Search in Matrix](notes/29-search-in-matrix.md), Binary Search; Staircase Search. Privately published with successful exact CI.
30. [2D Subarray Problems](notes/30-2d-subarray-problems.md), 2D Prefix Sum; Row Compression. Locally reviewed, not yet pushed.
31. [Rearrange by Sign / Parity](notes/31-rearrange-by-sign-parity.md), Two Pointers; Partitioning. Locally reviewed; publication and exact-head CI remain separate.
32. [Count Inversions](notes/32-count-inversions.md), Modified Merge Sort; Fenwick Tree. Reviewed locally; publication is a separate gate.

The source matrix preserves all 32 original entries. The first twenty-nine are privately published with successful exact CI. Only 04.30 is newly reviewed locally, giving Atlas 69/784 reviewed and 715 unfinished. Publication remains a separate gate. Older sections retain historical counts; the newest checkpoint is at the end.


## Algorithms and related patterns

The [source note](notes/01-array-traversal.md) links both mapped techniques separately. [Linear Scan](../patterns/linear-traversal.md) reuses a prepared total and processed-left state for a leftmost pivot. [Reverse Traversal](../patterns/reverse-traversal.md) keeps the original strict suffix maximum for replacement. The [comparison](../comparisons/forward-vs-reverse-traversal.md) keeps direction, repeated work, stopping and ownership separate. Reverse is not the opposite of linear complexity.

The [structural-update note](notes/02-insertion-and-deletion.md) separates [Element Shifting](../patterns/element-shifting.md) from [In-place Modification](../patterns/in-place-modification.md). Its [comparison](../comparisons/shifting-vs-in-place-modification.md) keeps ownership, capacity, logical size, preserved order and movement costs separate. Batched block insertion and interval erasure differ from repeated local edits.

The [extrema note](notes/03-maximum-and-minimum-element.md) and [Single-Pass Tracking](../patterns/single-pass-tracking.md) keep first original tie indices, a processed-prefix invariant and actual input ownership explicit. Their [comparison](../comparisons/fused-tracking-vs-repeated-queries.md) separates fewer scans from removing quadratic repeated queries.

The [second-rank note](notes/04-second-largest-smallest.md) names distinct-value and positional-occurrence policies separately. Its exact mapped guide is [Multiple Variable Tracking](../patterns/multiple-variable-tracking.md). The [comparison](../comparisons/bounds-vs-ranked-state.md) explains why global bounds discard interior ranks, why duplicates change the answer, and why fewer passes need not change Big O.

The [reversal note](notes/05-reverse-an-array.md) links its exact [Two Pointers](../patterns/two-pointers-boundaries.md) and [In-place Swapping](../patterns/in-place-swapping.md) guides separately. Its [comparison](../comparisons/mirror-placement-vs-endpoint-elimination.md) distinguishes index-based placement, sorted candidate elimination, safe writes and fresh result storage. Reversal needs no sortedness.

The [rotation note](notes/06-array-rotation.md) links [Reversal Algorithm](../patterns/reversal-algorithm.md), [Modular Indexing](../patterns/modular-indexing.md) and [Cyclic Replacement](../patterns/cyclic-replacement.md) separately. Its [comparison](../comparisons/rotation-mapping-vs-reversal-vs-cycles.md) chooses between fresh output, caller-visible writes and read-only sorted-rotation recognition. One cycle is not enough when shift and length share a nontrivial divisor.

The [Move Zeroes note](notes/07-move-zeroes.md) uses [Two Pointers](../patterns/two-pointers-boundaries.md) with a different same-direction invariant, developed in [Read-Write Pointers](../patterns/read-write-pointers.md). Its [comparison](../comparisons/stable-compaction-vs-permutation.md) separates a stable kept prefix, a required zero suffix and a prescribed permutation. The two linear methods differ in gap state and slot-write cost, not asymptotic class.

The reviewed [Remove Duplicates note](notes/08-remove-duplicates.md) separates [Slow-Fast Pointers](../patterns/slow-fast-pointers.md) from [HashSet membership](../patterns/hash-set-membership.md). Its [comparison](../comparisons/sorted-runs-vs-membership.md) asks whether sortedness, retained history or explicit membership is sufficient. Stable arbitrary-input output follows the input scan, not set iteration.

## Implementations and actual output

[ArrayTraversalPatterns](src/main/java/atlas/arrays/ArrayTraversalPatterns.java) contains two pivot methods, a mutating direct suffix baseline, a mutating reverse method and a fresh-output alternative. [ArrayTraversalDemo](src/main/java/atlas/arrays/ArrayTraversalDemo.java) runs the examples. [JUnit tests](src/test/java/atlas/arrays) check independent exact-sum and suffix oracles, result identity, input preservation and domain boundaries.

From the repository root:

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.ArrayTraversalDemo
```

Actual output:

```text
pivot by rescanning = 3
pivot with total = 3
first zero pivot = 0
fresh right maxima = [18, 6, 6, 6, 1, -1]
original remains = [17, 18, 5, 4, 6, 1]
in-place right maxima = [18, 6, 6, 6, 1, -1]
same result object = true
negative course case = [-7, -1]
```

## Block-edit and mutation demo

[ArrayRangeEdits](src/main/java/atlas/arrays/ArrayRangeEdits.java) has checked block insertion, independent inserted copies and stable half-open interval erasure. [ArrayMutationPractice](src/main/java/atlas/arrays/ArrayMutationPractice.java) compares three fixed-length zero-expansion methods and two checked sorted-prefix methods. [ArrayRangeEditsDemo](src/main/java/atlas/arrays/ArrayRangeEditsDemo.java) prints the states.

```sh
java -cp 04-arrays/target/classes atlas.arrays.ArrayRangeEditsDemo
```

Actual output:

```text
after block insertion = [2, 4, 6, 8, 10]
capacity stays = 7
unused last slot = 123
after interval erasure = [2, 8, 10]
new logical size = 3
fresh block result = [2, 4, 6, 8, 10]
source remains = [2, 8, 10]
fixed-length zero expansion = [1, 0, 0, 2, 3, 0, 0, 4]
unique count = 5
stable unique prefix = [0, 1, 2, 3, 4]
```

The insertion block must not alias mutable storage; the fresh-copy method has separate ownership and permits its read-only inputs to alias. Interval erasure explicitly clears vacated slots, while unique-prefix compaction leaves trailing slots unspecified.

## Read-only extrema and tracking demo

[ArrayExtremaTracker](src/main/java/atlas/arrays/ArrayExtremaTracker.java) compares two scans with a fused min/max and first-index summary. [SalaryTrackingPractice](src/main/java/atlas/arrays/SalaryTrackingPractice.java) keeps a long total and excludes one occurrence of each extreme. [InteriorCountPractice](src/main/java/atlas/arrays/InteriorCountPractice.java) compares repeated witness search, two passes and one-pass boundary counts. [ExtremaTrackingDemo](src/main/java/atlas/arrays/ExtremaTrackingDemo.java) prints these actual results.

```sh
java -cp 04-arrays/target/classes atlas.arrays.ExtremaTrackingDemo
```

Actual output:

```text
separate scans = Snapshot[minimum=-4, minimumIndex=1, maximum=8, maximumIndex=0]
single pass = Snapshot[minimum=-4, minimumIndex=1, maximum=8, maximumIndex=0]
unchanged input = [8, -4, 8, -4, 3]
all equal = Snapshot[minimum=5, minimumIndex=0, maximum=5, maximumIndex=0]
negative maximum = Snapshot[minimum=-8, minimumIndex=0, maximum=-2, maximumIndex=1]
three-pass salary average = 2500.0
single-pass salary average = 2500.0
remove one occurrence each = 6.0
wide salary sum = 2.147483647E9
interior by rescanning = 2
interior in two passes = 2
interior by boundary counts = 2
all equal has no strict interior = 0
empty course count = 0
```

The salary duplicate extension excludes only two positions. Strict-interior counting excludes every boundary occurrence and handles equal bounds before subtracting both counts. These contracts are not interchangeable.

## Rank policies and actual output

[SecondExtrema](src/main/java/atlas/arrays/SecondExtrema.java) provides two-scan and tracking implementations for both second-rank policies. [ThirdMaximumPractice](src/main/java/atlas/arrays/ThirdMaximumPractice.java) extends distinct ranking to three with maximum fallback. [RankedProductPractice](src/main/java/atlas/arrays/RankedProductPractice.java) uses two occurrences, permits equal values and separates the official positive domain from a full-signed long course extension. All inputs stay unchanged.

```sh
java -cp 04-arrays/target/classes atlas.arrays.SecondExtremaDemo
```

Actual output:

```text
distinct second smallest = 5
distinct second largest = 5
positional second smallest = 1
positional second largest = 9
input remains = [9, 9, 1, 1, 5]
equal values, distinct rank = absent
equal values, positional rank = 7
minimum int is a valid rank = -2147483648
third distinct maximum = 1
missing third falls back to maximum = 2
equal values at separate positions = 16
signed course pair = 110
negative pair answer = -1
wide course product = 4611686022722355201
```

OptionalInt absence never consumes a valid int payload. The pair-product int adapters check exact narrowing rather than silently overflowing. The independent rank/set and BigInteger tests also check duplicate policies and input ownership. The scan baselines for fixed ranks are already linear; all-pairs product enumeration is the genuinely quadratic baseline.

## Reversal contracts and actual output

[ArrayReversal](src/main/java/atlas/arrays/ArrayReversal.java) provides fresh whole/range results and checked caller-visible whole/range mutations. [ReverseStringPractice](src/main/java/atlas/arrays/ReverseStringPractice.java) contrasts a buffered copyback with genuine constant-workspace swaps. [PrefixReversalPractice](src/main/java/atlas/arrays/PrefixReversalPractice.java) compares direct mapping with copied-character prefix swaps under an immutable String contract. [ReversalDemo](src/main/java/atlas/arrays/ReversalDemo.java) runs them.

```sh
java -cp 04-arrays/target/classes atlas.arrays.ReversalDemo
```

Actual output:

```text
fresh whole reversal = [5, 4, 7, 2, 9]
original remains = [9, 2, 7, 4, 5]
fresh object = true
only reversed range = [4, 7, 2]
alias sees range writes = [9, 4, 7, 2, 5]
same reversal twice = [9, 2, 7, 4, 5]
caller-visible whole reversal = [5, 4, 7, 2, 9]
constant-workspace char reversal = [o, l, l, e, h]
buffer baseline = [h, a, n, n, a, H]
first matching prefix = dcbaefd
direct mapped prefix = dcbaefd
immutable original = abcdefd
first match already at zero = abac
absent match = abcd
```

The fresh range result contains only the requested interval. In-place range writes preserve outside positions and remain visible through caller aliases. Both copy and swap methods are linear; storage and ownership distinguish them. Reverse String's buffer baseline violates its official constant-workspace rule. Reverse Prefix's complete String workflow copies characters even though its inner swap uses constant scalar state.

## Rotation contracts and actual output

[RangeRotations](src/main/java/atlas/arrays/RangeRotations.java) provides a fresh selected range and three mutators with checked half-open intervals and signed long right distances. [RotateArrayPractice](src/main/java/atlas/arrays/RotateArrayPractice.java) compares repeated shifts, buffer copyback, three reversals and destination cycles under a nonempty/nonnegative-int contract. [SortedRotationPractice](src/main/java/atlas/arrays/SortedRotationPractice.java) compares every cyclic cut with strict circular-drop counting, without mutation. [RotationPatternsDemo](src/main/java/atlas/arrays/RotationPatternsDemo.java) runs the actual examples.

```sh
java -cp 04-arrays/target/classes atlas.arrays.RotationPatternsDemo
```

Actual output:

```text
fresh right range = [4, 5, 1, 2, 3]
original remains = [90, 1, 2, 3, 4, 5, 80]
alias sees range rotation = [90, 4, 5, 1, 2, 3, 80]
inverse restores range = [90, 1, 2, 3, 4, 5, 80]
two disjoint cycles = [4, 5, 0, 1, 2, 3]
minimum long normalized = 2
empty fresh length = 0
189 cyclic replacement = [5, 6, 7, 1, 2, 3, 4]
189 repeated shifts = [3, 99, -1, -100]
189 buffer copyback = [3, 99, -1, -100]
189 three reversals = [3, 99, -1, -100]
1752 all cuts = true
1752 circular drops = true
two drops reject = false
equal boundaries are legal = true
already sorted is legal = true
```

A fresh range result owns new slots even at zero distance. A zero-shift mutator instead does constant work after validation. Reversal exchanges blocks while restoring their order. Cycles must finish every gcd class and save the displaced original before each write. Sorted-rotation recognition includes the final-to-first edge and treats equality as legal. Official 189 requests right motion; official 1752's source formula uses positive left lookup. Course domain extensions are explicit in each practice.

## Stable compaction and sequential-operation demo

[ZeroCompaction](src/main/java/atlas/arrays/ZeroCompaction.java) provides fresh selected output and three checked range mutators with absolute zero-suffix boundaries. [MoveZeroesPractice](src/main/java/atlas/arrays/MoveZeroesPractice.java) compares stable shifts, an explicitly non-admissible buffer baseline, zero-gap swapping and guarded overwrite. [ApplyOperationsPractice](src/main/java/atlas/arrays/ApplyOperationsPractice.java) compares a read-only two-array baseline, two mutation phases and safe fused finalization. [ZeroCompactionDemo](src/main/java/atlas/arrays/ZeroCompactionDemo.java) prints the actual states.

```sh
java -cp 04-arrays/target/classes atlas.arrays.ZeroCompactionDemo
```

Actual output:

```text
original: [90, 0, 4, 0, 2, 7, 0, 80]
fresh selected range: [4, 2, 7, 0, 0, 0]
input after copy: [90, 0, 4, 0, 2, 7, 0, 80]
absolute zero boundary: 4
overwrite: [90, 4, 2, 7, 0, 0, 0, 80]
swap frontier: [90, 4, 2, 7, 0, 0, 0, 80]
stable shifts: [90, 4, 2, 7, 0, 0, 0, 80]
283: [1, 3, 12, 0, 0]
2460 copied: [1, 4, 2, 0, 0, 0]
2460 original: [1, 2, 2, 1, 1, 0]
2460 fused: [1, 4, 2, 0, 0, 0]
do not merge repeatedly: [4, 4, 0]
do not compact before operations: [2, 2, 0]
```

The copied range contains only selected slots in independent storage. Mutators preserve outside sentinels. Overwrite must clear its stale tail after reading; swap maintains a processed zero gap throughout. In 2460, pair operations precede compaction. Safe fusion finalizes each current item first, and does not remove upfront validation or final fill.

## Duplicate-removal boundaries and unique-intersection demo

[DistinctPrefixes](src/main/java/atlas/arrays/DistinctPrefixes.java) provides validated sorted compaction, constant-state prefix scanning, stable hash membership and fresh copied output for checked ranges. [BoundedDuplicatesPractice](src/main/java/atlas/arrays/BoundedDuplicatesPractice.java) keeps at most two sorted copies with shifting, run counts or retained output history. [UniqueIntersectionPractice](src/main/java/atlas/arrays/UniqueIntersectionPractice.java) compares direct scanning with consume-once membership while preserving both caller inputs. [DistinctPrefixesDemo](src/main/java/atlas/arrays/DistinctPrefixesDemo.java) prints the actual boundaries and outputs.

```sh
java -cp 04-arrays/target/classes atlas.arrays.DistinctPrefixesDemo
```

Actual output:

```text
absolute unique end: 4
selected unique prefix: [-2, 0, 5]
stable fresh result: [4, 2, 1]
original unchanged: [90, 4, 2, 4, 1, 2, 80]
hash unique end: 4
stable prefix: [4, 2, 1]
80 count: 5
80 prefix: [1, 1, 2, 2, 3]
349 unique intersection: [9, 4]
```

An absolute end must be reduced by from to get a count. The selected unused tail is not answer data. Sortedness is validated before mutation; arbitrary global repeats use a prefix scan or set membership. Fresh output owns separate slots. These earlier methods alone do not complete the separate Missing Numbers or Duplicate Numbers source rows. Missing Numbers and Duplicate Numbers now have their own separately reviewed teaching.

## Diagrams

The note embeds [original suffix-state movement](diagrams/01-array-traversal.mmd) and a separate [dependency choice](diagrams/01-traversal-dependency-choice.mmd). The guides, comparison and original practices have their own specific editable sources. Every diagram is embedded where its state is explained. The structural note adds a block-edit trace and a lost-original counterexample. Both mapped guides, its comparison and practices add six other distinct diagrams, including virtual truncated expansion and validated stable run compaction.

The extrema material adds eight different editable diagrams: first-index ties, a zero-seed failure, prefix-state design, pass-count versus repeated-query choices, salary tracking, remove-one versus remove-all, boundary-frequency resets and all-equal overlap. Each is embedded in its matching explanation.

The second-rank material adds eight specific diagrams: four-field promotion, distinct versus positional views, lost-old-rank write order, bounds information loss, third-rank promotion, missing-third fallback, legal equal-value pair positions and a signed-domain counterexample. Every editable source is embedded beside its explanation.

The reversal checkpoint adds nine distinct editable diagrams: whole/range placement, two-boundary proof choice, saved payload lifetime, storage versus elimination, character reversal and overwrite failure, first-prefix placement and last-match failure. Every source is embedded beside the reasoning it explains.

The rotation checkpoint adds ten distinct editable diagrams beside actual block states, direct destinations, disjoint routes, overwrite failure, contract choice and circular-drop counterexamples.

The compaction checkpoint adds nine distinct editable diagrams for the range trace, processed-region invariants, prefix-only versus full-tail output, precise slot-write costs, zero-gap swaps, sequential pair operations, safe fused finalization and ownership/selection choices.

The locally reviewed deduplication checkpoint adds nine distinct editable diagrams: sorted and unsorted core traces, separate frontier/membership invariants, a contract comparison, two-copy retained-history reasoning, an overwritten read-2 counterexample and two unique-intersection states. Each source is embedded next to the relevant explanation.

## Practice by difficulty

### Easy

[Find Pivot Index](../problem-sets/find-pivot-index.md), official 724, teaches strict-side sums, state reuse and the leftmost stopping rule. [Replace Elements with Greatest Element on Right Side](../problem-sets/replace-elements-with-greatest-element-on-right-side.md), official 1299, teaches suffix reuse and preserved original values. Both have verified references, increasing hints and separate original explanations, code, proofs, traces and tests.

[Duplicate Zeros](../problem-sets/duplicate-zeros.md), official 1089, compares repeated shifting, linear copy-back and backwards virtual expansion. [Remove Duplicates from Sorted Array](../problem-sets/remove-duplicates-from-sorted-array.md), official 26, compares repeated stable deletion with validated run compaction. These exercises alone do not complete the separate Remove Duplicates source row; its own reviewed note and practices provide that coverage.

[Average Salary Excluding the Minimum and Maximum Salary](../problem-sets/average-salary-excluding-the-minimum-and-maximum-salary.md), official 1491, compares already-linear separate and fused aggregates. [Count Elements With Strictly Smaller and Greater Elements](../problem-sets/count-elements-with-strictly-smaller-and-greater-elements.md), official 2148, contrasts repeated witness queries, global bounds and boundary multiplicities. Both have checked official examples, constraints and Java stubs, increasing hints and separate original solutions.

[Third Maximum Number](../problem-sets/third-maximum-number.md), official 414, compares separate rank scans with one-pass distinct top-three state. [Maximum Product of Two Elements in an Array](../problem-sets/maximum-product-of-two-elements-in-an-array.md), official 1464, compares all pairs with positional endpoint tracking. Both are Easy, with every official example, actual Java entry, increasing hints, complete independent solutions, proofs, diagrams and tests.

[Reverse String](../problem-sets/reverse-string.md), official 344, requires writes to the supplied char array with constant extra space. [Reverse Prefix of Word](../problem-sets/reverse-prefix-of-word.md), official 2000, first selects an inclusive first-match boundary and returns String content. Both are Easy. Their different object, character-domain and whole-method storage contracts remain explicit.

[Check if Array Is Sorted and Rotated](../problem-sets/check-if-array-is-sorted-and-rotated.md), official Easy 1752, requires only a boolean about some nondecreasing rotation. It includes an all-cuts baseline, a strict-drop scan and real ordinary-instance local judge checks.

[Move Zeroes](../problem-sets/move-zeroes.md), official Easy 283, requires stable nonzeros in the supplied full array without copying. [Apply Operations to an Array](../problem-sets/apply-operations-to-an-array.md), official Easy 2460, first applies adjacent operations sequentially. Both have verified official statements, Java entries, increasing hints and complete original solutions. Local example adapters are not online accepted submissions.

[Intersection of Two Arrays](../problem-sets/intersection-of-two-arrays.md), official Easy 349, needs unique common membership. The course preserves both inputs and returns a fresh result in second-input encounter order. Both official examples and actual Java entry are checked.

### Medium

[Rotate Array](../problem-sets/rotate-array.md), official Medium 189, requires mutation in a specified right direction. Four approaches, their different workspace contracts and actual ordinary-instance local judge checks remain explicit.

[Remove Duplicates from Sorted Array II](../problem-sets/remove-duplicates-from-sorted-array-ii.md), official Medium 80, keeps at most two sorted copies in constant extra space. Its three independent approaches distinguish shifting, run counts and retained output two-back history.

## Recommended learning order and common mistakes

Follow the source index. Start from the direct definition, trace a baseline, identify overlap and prove the retained state before comparing costs. Do not treat value as index, reverse traversal as reversal, or an output sentinel as a universal lower bound. Count both passes in the pivot method and new result slots in the fresh suffix alternative. State mutation before calling an in-place method. For read-only bounds, seed from real input, keep first-index ties strict and distinguish one excluded occurrence from every extreme occurrence. Neither fewer loops nor one pass alone proves an asymptotic improvement. Name distinct values versus occurrences before updating a second rank. Save an old first rank before demotion, and represent absence separately from every valid int.

For reversal, settle the ownership contract before changing storage. Save an overwritten payload, validate the complete range before writes and stop when the mirror boundaries meet. A raw char-unit reversal is not automatically a Unicode text reversal. The next note, [Array Rotation](notes/06-array-rotation.md), composes reversals with modular destination and all-cycle proofs; reversal by itself does not complete it. Then read [Move Zeroes](notes/07-move-zeroes.md). Its write frontier preserves encounter order; its final suffix contract decides whether fill is required. The reviewed [Remove Duplicates](notes/08-remove-duplicates.md) row next compares sorted one-run summaries with stable arbitrary-input membership. It is privately published. Missing Numbers is privately published with successful exact CI. Duplicate Numbers is privately published with successful exact CI. Majority Element is privately published with successful exact CI. Maximum Subarray Sum is privately published with successful exact CI. Subarray Sum Equals K is privately published with successful exact CI. Longest Subarray is privately published with successful exact CI. Later source rows remain unfinished. Do not compact before original-index pair operations or claim that a minimum-write metric minimizes every operation.

## Related topics

[Programming fundamentals](../01-programming-fundamentals/README.md) supplies control and ownership basics. [Complexity](../02-time-and-space-complexity/README.md) supplies the cost model. [Pattern recognition](../PATTERN-RECOGNITION.md) connects the concrete output to its sufficient state and failure cases.

## Revision checklist

Can I state exactly what the current summary represents? Does it exclude the current position when required? Can I justify direction and stopping independently? Which original values does a write destroy? Can I explain a failing seed or overwrite order? Have I counted all visits, auxiliary state and returned storage? For compaction, is the gap zero or unspecified? Is the suffix part of the answer? When is a transformed item final? Is a write count being confused with total operations?

Learning roadmap | [Repository root](../README.md)


## Published missing-domain checkpoint

The next [Missing Numbers note](notes/09-missing-numbers.md) asks which universe and multiplicity promise make a value absent. [Cyclic Sort](../patterns/cyclic-sort.md) uses writable value-to-home positions. [XOR](../patterns/xor-cancellation.md) cancels expected and actual contributions. [Mathematical Sum](../patterns/mathematical-sum.md) subtracts received contributions from an exact long total. The [comparison](../comparisons/missing-domain-checksums-vs-placement.md) keeps validation, ownership, output storage and range conventions separate.

[MissingNumberPractice](src/main/java/atlas/arrays/MissingNumberPractice.java) implements a read-only scanning baseline, XOR, exact long sum, mutable zero-based placement and a separate fully checked read-only wrapper. [DisappearedNumbersPractice](src/main/java/atlas/arrays/DisappearedNumbersPractice.java) implements scanning, boolean presence and guarded repeated-value placement. [MissingNumbersDemo](src/main/java/atlas/arrays/MissingNumbersDemo.java) prints actual answers and caller-array states.

```sh
java -cp 04-arrays/target/classes atlas.arrays.MissingNumbersDemo
```

Actual output:

```text
2
2
2
2
[0, 1, 3]
[5, 6]
[5, 6]
[1, 2, 3, 4, 3, 2, 7, 8]
```

[Missing Number](../problem-sets/missing-number.md), official Easy 268, specifies distinct values in 0..n and one answer. [Find All Numbers Disappeared in an Array](../problem-sets/find-all-numbers-disappeared-in-an-array.md), official Easy 448, permits repeats in 1..n and asks for every gap. Both have separate original teaching and complete Java. Seven local ordinary-instance judge adapters check all 18 applicable official example runs. No online acceptance is claimed. Nine new editable diagrams explain the different invariants. This row is privately published with successful exact CI. Duplicate Numbers is privately published with successful exact CI. Majority Element is privately published with successful exact CI. Maximum Subarray Sum is privately published with successful exact CI. Subarray Sum Equals K is privately published with successful exact CI. Longest Subarray is privately published with successful exact CI. Later source rows remain unfinished.


## Published Duplicate Numbers checkpoint

[Duplicate Numbers](notes/10-duplicate-numbers.md) asks for the output before selecting storage. [Frequency Array](../patterns/frequency-array.md) uses checked small-domain counters. Existing [HashSet membership](../patterns/hash-set-membership.md) explains processed distinct membership. [Conditional Floyd](../patterns/floyd-index-successor.md) follows a safe positive index-successor graph, proves the reachable entry is repeated and distinguishes it from the first collision. The [comparison](../comparisons/duplicate-membership-vs-cycle-entry.md) keeps all three domains and resource requirements separate.

[DuplicateDetection](src/main/java/atlas/arrays/DuplicateDetection.java) implements read-only pair, set and checked dense-count existence checks. [CycleDuplicate](src/main/java/atlas/arrays/CycleDuplicate.java) implements a read-only pair baseline and Floyd with the same checked positive index shape. It does not silently verify unique multiplicity using extra memory. [DuplicateNumbersDemo](src/main/java/atlas/arrays/DuplicateNumbersDemo.java) prints the following actual output.

```sh
java -cp 04-arrays/target/classes atlas.arrays.DuplicateNumbersDemo
```

```text
pair duplicate = true
set duplicate = true
frequency duplicate = true
distinct = false
cycle entry = 2
many copies = 3
```

The separate [Contains Duplicate membership explanation](../problem-sets/contains-duplicate-membership.md) rechecks official Easy 217 without changing the earlier complexity practice page. [Find the Duplicate Number](../problem-sets/find-the-duplicate-number.md), official Medium 287, requires no mutation and constant extra space. Four local ordinary-instance adapters passed twelve official examples. This is not an online acceptance claim. Eleven new editable diagrams are rendered. Local technical, visual and instruction checks passed. Registration, source audit and all eight regression fixtures passed. Private publication and exact CI succeeded. Majority Element is privately published with successful exact CI. Maximum Subarray Sum is privately published with successful exact CI. Subarray Sum Equals K is privately published with successful exact CI. Longest Subarray is privately published with successful exact CI. Later source rows remain unfinished.


## Published Majority Element checkpoint

[Majority Element](notes/11-majority-element.md) distinguishes strict majority from mode and candidate survival from verified frequency. [Boyer-Moore Voting Algorithm](../patterns/boyer-moore-voting.md) preserves an existing strict majority through unequal-pair cancellation. [Frequency Counting](../patterns/frequency-counting.md) retains exact prefix counts. The [comparison](../comparisons/majority-frequency-vs-voting.md) asks for the threshold, output, memory and replay contract before choosing state.

[MajorityVotes](src/main/java/atlas/arrays/MajorityVotes.java) compares rescanning, exact sparse counts and verified voting over arbitrary signed ints without mutation. [MajorityElementPractice](src/main/java/atlas/arrays/MajorityElementPractice.java) converts a verified result to official 169's int return and rejects a missing answer outside its promise. [ThirdMajorities](src/main/java/atlas/arrays/ThirdMajorities.java) compares rescanning, frequency and [two-candidate triple cancellation](../patterns/misra-gries-two-candidates.md) for the n/3 extension. Its result is a fresh unique ascending list, and matching live slots precedes vacancies.

Try official [Majority Element, Easy 169](../problem-sets/majority-element.md) and [Majority Element II, Medium 229](../problem-sets/majority-element-ii.md). Both have separate original explanations, increasing hints, proof, dry run, tested Java and diagrams. Six local ordinary-instance adapters pass fifteen official examples. The 169 adapters retain the separately compiled helper dependency, which both complete teaching classes expose; 229 adapters are standalone. No online acceptance is claimed.

```sh
java -cp 04-arrays/target/classes atlas.arrays.MajorityElementDemo
```

Actual output:

```text
2
2
2
false
0
[1, 2]
[]
[1, 2]
```

The fourth line rejects a false survivor on [1,2,3]. The fifth shows zero as a valid majority, not an absence marker. The last three lines show two, zero and two n/3 answers. Balance is not original frequency. This Majority row passed source audit and all eight regression fixtures, then private publication and exact CI. Maximum Subarray Sum is privately published with successful exact CI. Subarray Sum Equals K is privately published with successful exact CI. Longest Subarray is privately published with successful exact CI. Later source rows remain unfinished.


## Published Maximum Subarray Sum checkpoint

[Maximum Subarray Sum](notes/12-maximum-subarray-sum.md) asks for a nonempty contiguous range in original order. [Kadane](../patterns/kadane.md) keeps the best range ending here; [Prefix Sum](../patterns/prefix-sum.md) subtracts the least eligible earlier total. The [comparison](../comparisons/kadane-vs-prefix-minimum.md) separates their state meanings, update order, tie rules and resource costs. Prefix-table all-pairs enumeration stays quadratic even though one range difference is constant-time.

[MaximumSegments](src/main/java/atlas/arrays/MaximumSegments.java) compares cubic recomputation, rolling quadratic sums, stored prefixes, streaming minimum prefix and Kadane. Its immutable Segment returns a long sum and zero-based half-open range; ties choose earlier start then earlier end. Null/empty arrays are rejected and input stays unchanged. [MaximumSubarrayPractice](src/main/java/atlas/arrays/MaximumSubarrayPractice.java) supplies official 53's int-result shape plus its divide-and-conquer follow-up. [CircularMaximums](src/main/java/atlas/arrays/CircularMaximums.java) compares bounded circular enumeration and the maximum/minimum complement method, with an explicit nonempty guard.

Try [Maximum Subarray, Medium 53](../problem-sets/maximum-subarray.md) and [Maximum Sum Circular Subarray, Medium 918](../problem-sets/maximum-sum-circular-subarray.md). Each has four increasing hints, original proofs/traces, complete compiled owning classes and explicit helper links. Six ordinary-instance dependency-explicit adapters pass eighteen official examples. They are not standalone pasted submissions; no online acceptance is claimed.

```sh
java -cp 04-arrays/target/classes atlas.arrays.MaximumSubarrayDemo
```

Actual output:

```text
Segment[sum=6, startInclusive=3, endExclusive=7]
Segment[sum=6, startInclusive=3, endExclusive=7]
Segment[sum=-3, startInclusive=1, endExclusive=2]
Segment[sum=0, startInclusive=0, endExclusive=1]
4294967294
6
10
-2
```

The first two lines agree on the exact winning tuple. The third keeps an all-negative answer nonempty. The fourth uses the earlier end on a zero tie. The fifth requires long arithmetic. The final two distinguish a legal wrap from a forbidden empty complement. Local technical, pixel, instruction and source review passed. Only 04.12 adds reviewed coverage, giving 51/784 locally reviewed. Source audit and all eight regression fixtures pass. Private publication and exact CI succeeded for Maximum Subarray Sum. Subarray Sum Equals K is privately published with successful exact CI. Longest Subarray is privately published with successful exact CI. All later source rows remain unfinished.


## Published Subarray Sum Equals K checkpoint

[Subarray Sum Equals K](notes/13-subarray-sum-equals-k.md) counts nonempty contiguous ranges, not their greatest sum or length. [Prefix Sum + HashMap](../patterns/prefix-sum-frequency-map.md) turns one ending boundary into a lookup for earlier prefix frequencies. Seed the zero boundary, query before insertion and retain every occurrence. The [comparison](../comparisons/prefix-minimum-vs-prefix-frequency.md) explains why a least-prefix summary cannot answer an exact-target count.

[TargetSubarrays](src/main/java/atlas/arrays/TargetSubarrays.java) compares cubic rescans, quadratic running sums, quadratic prefix pairs and expected-linear frequency counting. Sums and counts use long. A conservative impossible-target guard also keeps prefix-target subtraction safe for any long target. Input stays unchanged; null is rejected and empty input returns zero. [SubarraySumPractice](src/main/java/atlas/arrays/SubarraySumPractice.java) uses checked conversion for official 560's int result. [BinarySumCounts](src/main/java/atlas/arrays/BinarySumCounts.java) validates the whole binary input before applying map, dense-prefix or separately proved at-most difference methods.

Try official [Subarray Sum Equals K, Medium 560](../problem-sets/subarray-sum-equals-k.md) and [Binary Subarrays With Sum, Medium 930](../problem-sets/binary-subarrays-with-sum.md). Both have increasing hints, proofs, full compiled classes, dependency links, dry runs, failure cases and follow-up answers. Six local dependency-explicit ordinary-instance adapters pass twelve official examples. No online submission or acceptance is claimed.

```sh
java -cp 04-arrays/target/classes atlas.arrays.TargetSubarraysDemo
```

Actual output:

```text
3
3
3
3
2
4
15
1
```

The first four counts agree on signed [1,-1,0] at target zero. The fifth reproduces official 560's repeated-one example. The next two show dense binary counting and all-zero window multiplicity. The final line finds a sum above int range without wrapping. Local technical, pixel, instruction and source review passed. Only 04.13 adds reviewed coverage, now 52/784 locally reviewed and 732 unfinished. Source audit and all eight regression fixtures passed. Private publication and exact CI succeeded for Subarray Sum Equals K. Later source rows stay unfinished.


## Published Longest Subarray checkpoint

[Longest Subarray](notes/14-longest-subarray.md) first asks which ranges are valid. For exact target sums, compare two quadratic baselines with [earliest matching prefixes](../patterns/earliest-prefix-boundary.md) and a [nonnegative window](../patterns/monotone-valid-window.md). Both mapped approaches have separate proofs. An overshot nonnegative sum cannot recover through extension, but a signed sum can. The map keeps an earliest boundary, not a frequency. Equality in the nonnegative window must retain leading zeros.

[LongestTargetRanges](src/main/java/atlas/arrays/LongestTargetRanges.java) returns a nonempty half-open range, or (0,0) when absent. Equal maximum lengths choose the earlier start. Sums and targets use long; a conservative guard protects subtraction and the prefix buffer checks n+1. The window checks the full nonnegative domain before shortcuts. No method changes the input.

Try official [Contiguous Array, Medium 525](../problem-sets/contiguous-array.md) and [Max Consecutive Ones III, Medium 1004](../problem-sets/max-consecutive-ones-iii.md). Equal binary counts need repeated balance; a flip budget needs a restored zero-count inequality. Each practice has hints, complete compiled baseline and optimized code, proofs, traces, costs and questions. Four dependency-explicit ordinary-instance adapters pass ten official examples locally. No online acceptance is claimed. The [decision comparison](../comparisons/longest-window-vs-earliest-prefix.md) and [contract-switch worked example](../worked-examples/recognise-longest-range-contract.md) use [0,1,0] to explain different answers to different questions.

```sh
java -cp 04-arrays/target/classes atlas.arrays.LongestRangesDemo
```

Actual output:

```text
Range[startInclusive=0, endExclusive=4]
Range[startInclusive=0, endExclusive=4]
Range[startInclusive=0, endExclusive=5]
Range[startInclusive=0, endExclusive=3]
Range[startInclusive=0, endExclusive=2]
Range[startInclusive=0, endExclusive=3]
2
4
Range[startInclusive=0, endExclusive=0]
```

The first two records agree on a signed exact-sum range. The next two retain zeros in valid nonnegative windows. Next come the signed overshoot counterexample, all zeros, two distinct binary-practice answers and an impossible-target no-answer record. Local technical, pixel, source and instruction review passed, with 629 JUnit methods and all eight audit fixtures passing. Only 04.14 adds reviewed coverage, now 53/784 reviewed and 731 unfinished. Private publication and exact CI succeeded for Longest Subarray, including all 261 diagram renders. Later repeated source rows remain unfinished.


## Published Pair Sum checkpoint

[Pair Sum](notes/15-pair-sum.md) chooses two distinct original positions, not a contiguous range. Compare unordered nested pairs, [earlier-value complement lookup](../patterns/earlier-value-complement.md), [sorted endpoint elimination](../patterns/two-pointers.md) and decoration before sorting. The [comparison](../comparisons/pair-two-pointers-vs-hashmap.md) separates sortedness, memory, identity and tie policies. The [worked example](../worked-examples/pair-sum-order-and-identity.md) shows an unsorted endpoint walk dropping the only answer on [1,9,2,6], target eight.

[PairSums](src/main/java/atlas/arrays/PairSums.java) returns an immutable Optional index pair with first<second or absence. It rejects null, leaves input unchanged and uses exact long arithmetic for two full-int values. The HashMap method guards impossible long targets before subtraction and queries before inserting. inSorted validates the entire nondecreasing precondition before any match. Nested, hash and sorted tie rules are explicit rather than falsely promised identical.

The existing [Two Sum Easy 1 practice](../problem-sets/two-sum.md) and sorted [two-pointer guide](../patterns/two-pointers.md) are reused unchanged. The new [Two Sum II Medium 167 practice](../problem-sets/two-sum-sorted-positions.md) explains the constant-space rule and one-based judge boundary. Four dependency-explicit ordinary-instance adapters pass 12 official examples. No online acceptance is claimed.

```sh
java -cp 04-arrays/target/classes atlas.arrays.PairSumsDemo
```

Actual output:

```text
nested: Optional[IndexPair[first=1, second=2]]
earlier value: Optional[IndexPair[first=1, second=2]]
decorated sort: Optional[IndexPair[first=1, second=2]]
sorted positions: Optional[IndexPair[first=0, second=2]]
single 3: Optional.empty
two 3s: Optional[IndexPair[first=0, second=1]]
full-int sum: Optional[IndexPair[first=0, second=1]]
nested tie: Optional[IndexPair[first=0, second=3]]
earlier-value tie: Optional[IndexPair[first=1, second=2]]
sorted tie: Optional[IndexPair[first=0, second=3]]
```

The first three lines preserve original positions. The fourth uses sorted coordinates, a different input order. A singleton cannot pair with itself, but two equal values can. The full-int sum does not wrap. The final three lines show different valid tie choices. Whole-atlas Java 17 clean verify passes 643 JUnit methods, 373 Arrays and 14 new. Local technical, prose, pixel, instruction and source review passed. All eight audit fixtures pass. Only 04.15 adds reviewed coverage, now 54/784 reviewed and 730 unfinished. Private publication and exact CI succeeded for Pair Sum, including all 270 diagram renders. Later source rows remain unfinished.


## Historical Three Sum local-review checkpoint

[Three Sum](notes/16-three-sum.md) fixes one earliest sorted position and reduces the suffix to a pair search. Its mapped [Sorting + Two Pointers guide](../patterns/fixed-anchor-pair-search.md) proves each strict endpoint discard, handles equality according to the output contract and gives a complete tested template. Three distinct positions may hold equal values. Four zeros create four index triples but only one unique value triple. A contiguous-range algorithm solves a different problem.

[ThreeSums](src/main/java/atlas/arrays/ThreeSums.java) contains exhaustive and sorted-copy methods for exact triples and closest sums. Exact methods return immutable lexicographically ordered value triples. Closest methods require three values, return long and prefer a smaller sum on a tie. Inputs stay unchanged. Numeric widening happens before addition. The closest target remains int because the proven distance bound does not extend to arbitrary long targets.

The exhaustive exact baseline counts its TreeSet insertion and output-copying costs. The optimized scan is quadratic in the worst case, plus sorting, copying and answer construction. The owned input copy, platform sorting workspace and possible quadratic output are not called constant space.

Try the verified free Medium practices [3Sum](../problem-sets/three-sum-zero.md) and [3Sum Closest](../problem-sets/three-sum-closest.md). Each has hints, a separate original solution, proof, worked trace, complexity and a dependency-explicit compiled ordinary-instance adapter. All five official examples pass locally; no online submission is claimed.

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.ThreeSumDemo
```

Actual output:

```text
[Triple[first=-1, second=-1, third=2], Triple[first=-1, second=0, third=1]]
[Triple[first=-1, second=-1, third=2], Triple[first=-1, second=0, third=1]]
[Triple[first=0, second=0, third=0]]
[]
2
2
0
```

The first two lines agree on the two unique zero triples. Four zeros give one unique value triple; [0,1,1] has none. Both closest methods return two for [-1,2,1,-4] at target one. The final line uses the library's smaller-sum tie rule, outside the official unique-solution promise. Whole-atlas Java 17 clean verify passes 657 JUnit methods, 387 Arrays and 14 new. Technical, prose, pixel, instruction and source review passed. Source audit and all eight regression fixtures pass. Only 04.16 adds local reviewed coverage, now 55/784 reviewed and 729 unfinished. Private publication, backup and exact CI remain separate gates. Four Sum and every later source row remain unfinished.


## Historical Four Sum local review after verified Three Sum

Three Sum is privately published at a0e15802ef223b88592277e8617875a44c678836 with successful [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45105120553), all 13 steps and 276 diagram renders verified. Its full-history backup and four parts were verified and received. Earlier local-pending Three Sum paragraphs above describe that historical checkpoint, not current publication. Published atlas coverage is 55/784 reviewed, 729 unfinished. Handbook Lower Bound and Upper Bound is privately published at 34/268 with successful exact CI, all 13 steps and 133 diagram renders. Combined published coverage is 89/1052 reviewed, 963 unfinished.

[Four Sum](notes/17-four-sum.md) fixes two sorted anchors and searches the remaining suffix with two pointers. The [dedicated pattern](../patterns/two-anchors-pair-frontier.md) proves strict endpoint exclusion and all duplicate rules. Four distinct positions can hold equal values. Unique value outputs, any original-index witness and counts across independent arrays have different obligations. A contiguous range is not the same problem.

[FourSums](src/main/java/atlas/arrays/FourSums.java) compares exhaustive enumeration, the mapped sorted method, an earlier-pair witness and independent-array pair frequencies. It preserves inputs, widens before addition and checks count narrowing. The baseline counts TreeSet insertion; the sorted approach counts copying, sorting and output. None is presented as constant total space.

Try the verified free Medium practices [4Sum](../problem-sets/four-sum-unique-values.md) and [4Sum II](../problem-sets/four-array-zero-counts.md). Both have hints, original proofs, traces, complexity and compiled dependency-explicit ordinary-instance adapters. All four official examples run locally. No online acceptance is claimed.

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.FourSumDemo
```

Actual output:

```text
unique values: [Quadruple[first=-2, second=-1, third=1, fourth=2], Quadruple[first=-2, second=0, third=0, fourth=2], Quadruple[first=-1, second=0, third=0, fourth=1]]
all equal: [Quadruple[first=2, second=2, third=2, fourth=2]]
short: []
full-int sum: [Quadruple[first=2147483647, second=2147483647, third=2147483647, fourth=2147483647]]
original indices: Optional[Indices[first=0, second=1, third=2, fourth=3]]
four arrays count: 2
zero tuple multiplicity: 16
input unchanged: [1, 0, -1, 0, -2, 2]
```

The first line lists all three unique zero quadruplets. Repeated twos produce one value answer; short input produces none. The full-int case returns the exact long sum rather than int wraparound. Original indices are kept by the different witness method. Four-array outputs count multiplicity, and the last line confirms caller input order. Whole-atlas clean Java 17 verify passes 671 JUnit methods, 401 Arrays and 14 new. Two clean builds, complete technical/prose/pixel review, source audit and all eight regression fixtures pass. Only 04.17 adds local reviewed coverage, now 56/784 reviewed and 728 unfinished. Final changed-status pixels, private push, backup and exact new CI remain separate gates. Later source rows remain unfinished.


## Historical Four Sum publication closure and Product Except Self local review

Atlas Four Sum is privately published at 7d84eddff313c34a7697a6ee004aa9172196f6c3 with successful [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45108983143), all 13 steps and 282 diagram renders checked. Its independent full-history backup and five parts were verified and received. Handbook Binary Search on Answer is privately published at 98eadd2570f4e5cef1965fb45c1e39b9cfc06831 with successful [exact CI](https://github.com/miteshanshu/dsa-complete-handbook/actions/runs/45110423022), all 13 steps and 137 diagram renders checked. Its independent full-history backup and three parts were verified and received. Earlier pending paragraphs preserve their historical checkpoint, not current publication. Published atlas coverage is 56/784 reviewed, 728 unfinished. Handbook coverage is 35/268 reviewed, 233 unfinished. Combined published coverage is 91/1052 reviewed, 961 unfinished. These runs do not validate later work.

Locally reviewed [Product Except Self](notes/18-product-except-self.md) derives exclusive prefix and suffix products, then reuses output for the left summaries. Its [mapped guide](../patterns/exclusive-product-sweeps.md) proves both boundary invariants and combine-before-include order. Try free Medium [238](../problem-sets/product-except-self.md) and [2906](../problem-sets/construct-product-matrix.md) after their increasing hints. Exact BigInteger, checked bounded-int and modular matrix contracts remain separate. Only 04.18 adds local reviewed coverage, now 57/784 reviewed, 727 unfinished. Technical/pixel review, two clean builds, source audit and all eight regression fixtures passed. Final changed-status pixels, private publication, independent backup and exact new CI remain separate gates. Both histories stay independent and private, existing login only, no new token, spending or visibility change.

[ExcludingProducts](src/main/java/atlas/arrays/ExcludingProducts.java) retains quadratic and buffered derivations, exact output-reused products, checked int products and a positive rectangular modular matrix helper. [Tests](src/test/java/atlas/arrays/ExcludingProductsTest.java) include 19531 small arrays, 1500 seeded full-int cases and 700 matrices checked against independent exact products. Five formatted Java/test files compile. Two whole-atlas Java 17 clean verifies pass 685 JUnit methods, 415 Arrays and 14 new, with zero failures/errors/skips. Four official examples also pass an independent retained-adapter harness. No online acceptance is claimed.

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.ExcludingProductDemo
```

Actual output:

```text
[24, 12, 8, 6]
[0, 0, 9, 0, 0]
[0, 0, 0]
[1]
[]
[4611686014132420609, 4611686014132420609, 4611686014132420609]
[[24, 12], [8, 6]]
[[2], [0], [0]]
```

The first two lines are official array examples. Two zeros give all zeros; singleton and empty results show documented library extensions. Three maximum ints yield exact two-factor values. The final two lines preserve both official matrix shapes and modulo results. This preparation does not complete later matrix or prefix-pattern source rows.


## Product publication closed; Next Permutation local review

Atlas Product Except Self is privately published at fabeab193424f04509826e6892fb90c21f575d0d with successful [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45112544747), all 13 steps and 286 diagram renders checked. Its five verified full-history backup parts were received. Handbook Search in Rotated Sorted Array is privately published at 3e8a0fb92c19a06b37eeae3254888b7bd598a2ee with successful [exact CI](https://github.com/miteshanshu/dsa-complete-handbook/actions/runs/45114661745), all 13 steps and 141 diagram renders checked. Its three verified full-history backup parts were received. Earlier pending paragraphs preserve historical checkpoints. Published atlas coverage is 57/784 reviewed, 727 unfinished; handbook 36/268 reviewed, 232 unfinished; combined 93/1052 reviewed, 959 unfinished. Prior CI does not validate new work.

Locally reviewed [Next Permutation](notes/19-next-permutation.md) separates [Pivot Finding](../patterns/rightmost-pivot-finding.md) from [Reverse Suffix](../patterns/reverse-nonincreasing-suffix.md). Trace the [duplicate successor and wrap](../worked-examples/next-permutation-duplicate-trace.md), then try free Medium [31](../problem-sets/next-permutation.md) and [556](../problem-sets/next-greater-element-iii.md) after their hints. Compare bounded factorial enumeration, suffix sorting and the linear in-place method. State mutation, wrap, equality and decimal overflow separately. Only 04.19 adds local reviewed coverage, now 58/784 reviewed and 726 unfinished. Technical/pixel review, two clean builds, all five independently compiled official examples, source audit and all eight regression fixtures passed. Final changed-status pixels, private push, independent backup and exact new CI remain separate gates. Both histories remain independent/private, existing login only, unchanged zero-dollar guard, no new token, spending or visibility change.

[LexicographicPermutations](src/main/java/atlas/arrays/LexicographicPermutations.java) compares a bounded streaming enumeration baseline, pivot/least-successor plus suffix sort, and in-place pivot/rightmost-successor plus suffix reverse. [Tests](src/test/java/atlas/arrays/LexicographicPermutationsTest.java) use independent index-selection/sorted-order oracles for every ternary multiset through length seven, 140 seeded full-int arrays, 800 dense-duplicate arrays, complete cycles and 400 decimal cases. Two whole-atlas Java 17 clean verify builds pass 699 JUnit methods, 429 Arrays and 14 new, zero failures/errors/skips. Both ordinary-instance adapters pass all five official examples in JUnit. No online acceptance is claimed.

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.PermutationDemo
```

Actual output:

```text
[1, 3, 3, 2] -> [2, 1, 3, 3], advanced=true
[3, 2, 1] -> [1, 2, 3], advanced=false
[1, 1, 5] -> [1, 5, 1], advanced=true
[] -> [], advanced=false
[7] -> [7], advanced=false
enumerated: true [2, 3, 1]
suffix sort: true [2, 3, 1]
decimal12: 21
decimal21: -1
last fitting: 2147483647
overflow: -1
```

The first line traces a duplicate suffix. The next four distinguish maximum wrap, repeated values, empty and singleton extensions. Enumeration and suffix-sort lines reach the same next array. Decimal examples distinguish a strict successor, absent successor, the final fitting int and overflow. Only 04.19 is locally reviewed; later source occurrences remain unfinished.


## Permutation and Bubble Sort publication closed; color partition local review

Atlas Next Permutation is privately published at 6e3f2975e2241e4ac4cca727a4cd2764470b12fa with successful [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45117475713), all 13 steps, 699 JUnit methods and 292 diagram renders checked. Its five verified full-history backup parts were received. Handbook Bubble Sort is privately published at adb871bd6768acbcef86726199d1f9a76b5705a6 with successful [exact CI](https://github.com/miteshanshu/dsa-complete-handbook/actions/runs/45119803836), all 13 steps, 639 JUnit methods and 145 diagram renders checked. Its four verified backup parts were received. Published atlas coverage is 58/784 reviewed, 726 unfinished; handbook 37/268 reviewed, 231 unfinished; combined 95/1052 reviewed, 957 unfinished. Earlier pending paragraphs preserve historical checkpoints. Prior runs do not validate new work.

Locally reviewed [Sort 0s, 1s and 2s](notes/20-sort-0s-1s-and-2s.md) separates [Dutch National Flag](../patterns/dutch-national-flag-regions.md) from [Three Pointers](../patterns/three-pointers-classification.md). Compare [counting, swapping and stable output](../comparisons/counting-vs-three-region-partition.md), then try free Easy [905](../problem-sets/parity-region-boundary.md) and Medium [75](../problem-sets/sort-colors-three-regions.md) after their hints. State the four regions, reclassify the item imported from high and prove exact unknown-region progress. Separate promised one-pass classification from checked prevalidation, scalar rewrite from payload preservation, and partition from general sorting. Only 04.20 adds local reviewed coverage, now 59/784 reviewed and 725 unfinished. Two clean builds, complete prose/code/pixel review, source/instruction checks, registration, source audit and all eight fixtures passed. Final changed-status pixels, private publication, independent backup and exact new CI remain separate gates. Both repositories remain independent/private, existing login only, unchanged zero-dollar guard, no new token, spending or visibility change.

[ThreeRegionPartition](src/main/java/atlas/arrays/ThreeRegionPartition.java) compares adjacent insertion, count/rewrite and promised/checked DNF. It also returns a full-int pivot equal interval and transfers binary grouping to parity. [TaggedColorPartition](src/main/java/atlas/arrays/TaggedColorPartition.java) makes unstable swaps and stable fresh output observable. [Tests](src/test/java/atlas/arrays/ThreeRegionPartitionTest.java) use independent sorting, multiset, group, boundary, exact-count and stable-reference oracles. Two whole-atlas Java 17 clean verify builds pass 713 JUnit methods, 443 Arrays and 14 new, zero failures/errors/skips. A separately compiled harness passes all four official examples. No online acceptance is claimed.

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.ThreeRegionDemo
```

Actual output:

```text
Result[equalStart=2, equalEnd=4, classifications=6, swapCalls=4]
colors [0, 0, 1, 1, 2, 2]
Result[equalStart=2, equalEnd=4, classifications=6, swapCalls=4]
partition [1, 3, 5, 5, 7, 9]
stable [Item[color=1, label=X], Item[color=2, label=A], Item[color=2, label=B]]
swapped [Item[color=1, label=X], Item[color=2, label=B], Item[color=2, label=A]]
parity [2, 4, 3, 1]
```

The first result excludes the checked validation scan from classification count. The pivot example happens to end sorted; that is not a general contract. Tagged payloads distinguish stable fresh output from in-place order loss. The parity result is one allowed permutation. Only 04.20 is locally reviewed; later source rows stay unfinished.


## Merge Sorted Arrays local review

Atlas Sort 0s, 1s and 2s is privately published at adb2d26d354da81292cf86aef4e79429d48d1e51. Its [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45122132061) passed all 13 steps, 713 JUnit methods and 298 diagram renders. All six verified full-history backup parts were received. Handbook Selection Sort is privately published at 68b0fcb58b07ad12a8c492ba223297130253e967. Its [exact CI](https://github.com/miteshanshu/dsa-complete-handbook/actions/runs/45123782932) passed all 13 steps, 656 JUnit methods and 149 diagram renders. All four verified backup parts were received. Published coverage is atlas 59/784 reviewed, 725 unfinished; handbook 38/268 reviewed, 230 unfinished; combined 97/1052 reviewed, 955 unfinished. Earlier checkpoint sections retain their historical counts. Prior runs do not validate new work.

Locally reviewed [Merge Sorted Arrays](notes/21-merge-sorted-arrays.md) treats [Two Pointers](../patterns/two-pointer-ordered-merge.md) and [Reverse Merge](../patterns/reverse-merge-spare-tail.md) separately. The [comparison](../comparisons/forward-merge-vs-backward-merge.md) chooses direction from output ownership and spare capacity. Easy [Merge Sorted Array](../problem-sets/merge-sorted-array-spare-tail.md) mutates a reserved tail; Easy [Merge Two 2D Arrays by Summing Values](../problem-sets/merge-id-value-streams.md) combines equal ids into fresh rows. Both include increasing hints, original solutions and all official examples. Only 04.21 adds local reviewed coverage, now atlas 60/784 reviewed and 724 unfinished. Combined local coverage is 98/1052 reviewed and 954 unfinished. Source, instruction, navigation and technical review, registration, full source audit and all eight regression fixtures passed. Final changed-status pixels, private push, independent backup and exact new CI remain separate gates. Both repositories remain private and independent. Existing login only, no new token, spending or visibility change. The full project is unfinished.

Six teaching documents, six distinct editable diagrams and six Java/test files passed local review. Two clean whole-atlas Java 17 builds pass 727 JUnit methods, including 457 Arrays and 14 new, with zero failures/errors/skips. An independent javac build of both ordinary-instance adapters passes all five official examples. Tests cover 7,056 exhaustive sorted ternary pairs, 1,000 seeded full-int pairs, 600 stable tagged pairs, 700 id/value pairs, input preservation, alias rejection, extra tails, exact core work and checked addition. No online submission or acceptance is claimed.

[SortedArrayMerge](src/main/java/atlas/arrays/SortedArrayMerge.java) compares copy/sort, fresh forward output, checked backward output and stable tagged variants. [IdValueMerge](src/main/java/atlas/arrays/IdValueMerge.java) consumes equal ids together and checks sum overflow. [Tests](src/test/java/atlas/arrays/SortedArrayMergeTest.java) use independent sort, stable-reference and TreeMap oracles. The [demo](src/main/java/atlas/arrays/SortedMergeDemo.java) runs from the repository root after the Java 17 build:

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.SortedMergeDemo
```

Actual output:

```text
forward [1, 2, 2, 3, 5, 6]
backward Work[comparisons=4, writes=4]
destination [1, 2, 2, 3, 5, 6, 99]
source [2, 5, 6]
stable [Item[key=2, label=A], Item[key=2, label=B], Item[key=2, label=C]]
rows [[1, 6], [2, 3], [3, 2], [4, 6]]
```

Four core writes leave the first two values in place. The final 99 is outside the requested result, and the source remains unchanged. Labels expose stable order across equal keys. Explain why write=i+j+1 protects the unread prefix, why ties go right-first backward, and why checked validation still scans when the source is empty. Cornell's external printed leftover-copy error is recorded in the source ledger, not treated as a source-PDF erratum.


## Stock Buy & Sell local review

Atlas Merge Sorted Arrays is privately published at 9e4d681fea04cd7f9d4158c79e35c98e6b416425. Its [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45126461642) passed all 13 steps, 727 JUnit methods and 304 diagram renders. All six independently verified full-history backup parts were received. Handbook Insertion Sort is privately published at 4e2e65aa5accded0eae88cc29c90a9bd57713017. Its [exact CI](https://github.com/miteshanshu/dsa-complete-handbook/actions/runs/45128625556) passed all 13 steps, 670 JUnit methods and 153 diagram renders. All four verified backup parts were received. Published coverage is atlas 60/784 reviewed, 724 unfinished; handbook 39/268 reviewed, 229 unfinished; combined 99/1052 reviewed, 953 unfinished. Earlier checkpoint sections preserve historical counts. Prior CI does not validate new work.

Locally reviewed [Stock Buy & Sell](notes/22-stock-buy-and-sell.md) separates [Minimum Price Tracking](../patterns/minimum-price-tracking.md), [Greedy daily rises](../patterns/stock-positive-rises-greedy.md) and [State-Based DP](../patterns/stock-cash-hold-state-dp.md). The [cooldown worked example](../worked-examples/stock-cooldown-ready-sold.md) shows why yesterday's sale cannot fund today's buy. [Four practice problems](../problem-sets/stock-trading-contracts.md) have progressive hints, separate original solutions and all nine official examples. Only 04.22 adds local reviewed coverage. Atlas is now 61/784 locally reviewed, 723 unfinished; combined local coverage is 100/1052, 952 unfinished. Technical and pixel review, full instruction audit, registration and all eight audit fixtures passed. Final status pixels, private publication, independent backup and exact CI remain separate gates. Both repositories remain independent and private, with existing login only, no new token, spending or visibility change. The full project is unfinished.

Six teaching documents, six distinct editable diagrams and seven Java/test files passed local review. Two clean whole-atlas Java 17 builds pass 741 JUnit methods, including 471 Arrays and 14 new, with zero failures/errors/skips. The tests include 9,841 exhaustive ternary price arrays through length eight, 500 seeded price arrays, independent legal-action enumeration, all nine official examples, wide totals, ties, fees, cooldown, no mutation and invalid input. All nine official examples also pass through independently compiled ordinary-instance adapters.

[StockTrading](src/main/java/atlas/arrays/StockTrading.java) implements pair enumeration, earlier minimum, greedy, full table, rolling fee states and cooldown states. [Tests](src/test/java/atlas/arrays/StockTradingTest.java) compare them with independent legal-schedule enumeration. The [demo](src/main/java/atlas/arrays/StockTradingDemo.java) runs from the repository root after the Java 17 build:

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.StockTradingDemo
```

Actual output:

```text
one Trade[buyDay=1, sellDay=4, profit=5]
unlimited greedy 7
unlimited table 7
unlimited states 7
fee2 8
cooldown 3
wide total 4294967294
```

One transaction and unlimited trading differ on the same input. The fee and cooldown examples change the legal transitions. The wide total deliberately exceeds int and remains long. Empty and one-day inputs return no completed profit; negative prices reject without mutation. These are algorithm contracts, not investment advice.


## Trapping Rain Water local review

Atlas Stock Buy & Sell is privately published at 673984cf134556980e58eaa96451dd8c67f37238. Its [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45133347821) passed all 13 steps, 741 JUnit methods and 310 diagram renders. All six independently verified full-history backup parts were received. Handbook Merge Sort is privately published at 652637fa2050296f4961f8a31be27e42720b66d3. Its [exact CI](https://github.com/miteshanshu/dsa-complete-handbook/actions/runs/45136709007) passed all 13 steps, 688 JUnit methods and 156 diagram renders. All four verified backup parts were received. Published coverage is atlas 61/784 reviewed, 723 unfinished; handbook 40/268 reviewed, 228 unfinished; combined 101/1052 reviewed, 951 unfinished. Earlier sections preserve historical counts. Prior CI does not validate this new work.

Locally reviewed [Trapping Rain Water](notes/23-trapping-rain-water.md) separates [processed-max two pointers](../patterns/rainwater-two-pointers.md), [inclusive prefix/suffix maxima](../patterns/prefix-suffix-maximum.md) and [monotonic-stack basin layers](../patterns/monotonic-stack-basins.md). The [comparison](../comparisons/rainwater-columns-vs-layers.md) distinguishes per-column and horizontal-layer accounting. The [worked example](../worked-examples/rainwater-layer-accounting.md) reconciles both totals. [Practice](../problem-sets/rainwater-and-warmer-days.md) separates strict-right maximum values, first-warmer distances and water volume. Only 04.23 adds local reviewed coverage. Atlas is 62/784 locally reviewed, 722 unfinished; combined local coverage is 102/1052, 950 unfinished. Registration, instruction audit and all eight audit fixtures passed. Final status pixels, private push, independent backup and exact CI remain separate gates. Both repositories remain independent and private. No new token, spending or visibility change is permitted. The whole project remains unfinished.

Seven teaching documents, seven distinct editable diagrams and seven Java/test files passed technical and visual review. Two clean whole-atlas Java 17 builds pass 757 JUnit methods, including 487 Arrays and 16 new, with zero failures/errors/skips. An independent unit-cell oracle checks 21,845 quaternary terrains through length seven. A separate first-warmer oracle checks 9,841 ternary arrays through length eight. Each family also has 700 seeded full-int cases. Tests cover exact operation counts, plateau policy, inclusive termination, wide multiplication, official maxima, no mutation and invalid input. Five official examples pass through two separately compiled ordinary-instance adapters; two existing Easy examples also pass without changing their implementation. No online acceptance is claimed.

[RainWater](src/main/java/atlas/arrays/RainWater.java) implements the baseline, inclusive prefix/suffix arrays, processed-max two pointers, strict-pop basin stack and per-column output. [WarmerDays](src/main/java/atlas/arrays/WarmerDays.java) returns first-warmer distances, not water. [RainWaterTest](src/test/java/atlas/arrays/RainWaterTest.java) and [WarmerDaysTest](src/test/java/atlas/arrays/WarmerDaysTest.java) use independent small-input oracles. Run from the repository root after building with Java 17:

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.RainWaterDemo
```

Actual output:

```text
brute Work[volume=9, scans=42, pushes=0, pops=0]
prefix Work[volume=9, scans=18, pushes=0, pops=0]
pointers Work[volume=9, scans=6, pushes=0, pops=0]
stack Work[volume=9, scans=6, pushes=6, pops=5]
columns [0, 2, 4, 1, 2, 0]
original [4, 2, 0, 3, 2, 5]
wide 4294967294
waits [1, 1, 4, 2, 1, 1, 0, 0]
```

The four total methods agree on nine units. Their counters measure different operations, so six scanned bars does not mean only six stack operations. The separate columns sum to the same total. Input is preserved. The wide terrain deliberately exceeds int, and warmer-day distances demonstrate a different monotonic-stack contract.


## Container With Most Water local review

Atlas Trapping Rain Water is privately published at 5b6db49725972a52dc1ac264a939975bcbe62294. Its [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45139780460) passed all 13 steps, 757 JUnit methods, eight audit fixtures and 317 diagram renders. All six independently verified full-history backup parts were received. Handbook Quick Sort is privately published at 7adc270c938785cccd615652858b6c3cd29ec412. Its [exact CI](https://github.com/miteshanshu/dsa-complete-handbook/actions/runs/45144037613) passed all 13 steps, 704 JUnit methods, six audit fixtures and 160 diagram renders. All four independently verified backup parts were received. Published coverage is atlas 62/784 reviewed, 722 unfinished; handbook 41/268 reviewed, 227 unfinished; combined 103/1052 reviewed, 949 unfinished. Earlier sections preserve historical counts. Prior CI does not validate new work.

[Container With Most Water](notes/24-container-with-most-water.md) has passed local review and registration. Its exact mapped [opposite-direction endpoint pattern](../patterns/opposite-endpoint-container.md) proves which family of pairs a move removes. The [comparison](../comparisons/container-vs-trapped-rain-water.md) separates maximum pair area from summed per-column volume. The [worked trace](../worked-examples/container-endpoint-elimination.md) accounts for measured and bounded pairs. [Practice](../problem-sets/container-endpoint-contracts.md) has Medium 11 and retained Medium 167 as a sorted-sum contrast, increasing hints and separate original solutions. No later source row gains coverage. Two clean whole-atlas Java 17 builds pass 771 JUnit methods, including 501 Arrays and 14 new, with zero failures, errors or skips. Five official examples pass through one new and one unchanged ordinary-instance adapter. The library returns long area and one first-visited maximizing witness, not all tied pairs. Only 04.24 adds local reviewed coverage. Teaching and code pixels, navigation, fresh source inventories, complete instruction audit, registration, the full local audit and all eight regression fixtures passed. Only 04.24 adds local reviewed coverage. Local Atlas coverage is 63/784 reviewed, 721 unfinished; combined local coverage is 104/1052 reviewed, 948 unfinished. Published coverage remains 103/1052 until this checkpoint is pushed. Final registered-status pixels are inspected before sealing. Private push, independent full-history backup and exact new CI remain separate gates. Both repositories remain independent and private. Existing login only, no new token, spending or visibility change. The full project is unfinished.

[WaterContainers](src/main/java/atlas/arrays/WaterContainers.java) measures all pairs, removes one shorter endpoint, or removes both equal endpoints after measurement. [Tests](src/test/java/atlas/arrays/WaterContainersTest.java) check an independent oracle, witness validity, ownership, validation, overflow and exact work. [The demo](src/main/java/atlas/arrays/WaterContainersDemo.java) contrasts area with rain-water volume and zero-area witness ties.

From the repository root after building with Java 17:

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.WaterContainersDemo
```

Actual output:

```text
all pairs: Work[area=49, left=1, right=8, candidates=36, moves=0]
one endpoint: Work[area=49, left=1, right=8, candidates=8, moves=8]
equal ends together: Work[area=49, left=1, right=8, candidates=7, moves=8]
zero-area all-pairs witness: Work[area=0, left=0, right=1, candidates=3, moves=0]
zero-area inward witness: Work[area=0, left=0, right=2, candidates=2, moves=2]
container area: 8
trapped volume: 4
full-int area: 4294967294
```

Different pair counts are expected. The result is a maximum area, not a claim that the pointer method measures every pair. Zero-area tied witnesses may differ between methods. The shared source order and later unfinished rows remain unchanged.


## Maximum Product Subarray local review

Atlas Container With Most Water is privately published at 7324175ff86d7743868505b23a1581811939fad4. Its [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45147912687) passed all 13 steps, 771 JUnit methods, eight audit fixtures and 322 diagram renders. All six independently verified full-history backup parts were received. Handbook HeapSort is privately published at 0685a3d2556f6d1fd1b87e456b7cdd1f70fac318. Its [exact CI](https://github.com/miteshanshu/dsa-complete-handbook/actions/runs/45152408169) passed all 13 steps, 718 JUnit methods, six audit fixtures and 164 diagram renders. All four independently verified backup parts were received. Published coverage is Atlas 63/784 reviewed, 721 unfinished; Handbook 42/268 reviewed, 226 unfinished; combined 105/1052 reviewed, 947 unfinished. Earlier sections preserve historical counts. Prior CI does not validate new work.

[Maximum Product Subarray](notes/25-maximum-product-subarray.md) has passed local review and registration. Its exact mapped [running maximum and minimum pattern](../patterns/running-product-extrema.md) retains both ending products because a negative multiplier reverses order. The [comparison](../comparisons/product-extrema-vs-sum-and-prefix.md) separates maximum-sum Kadane, product extrema and the integer prefix/suffix argument. The [worked trace](../worked-examples/product-sign-and-zero-trace.md) checks sign reversal and earliest-start zero witnesses. [Practice](../problem-sets/product-state-contracts.md) has Easy 628 and Medium 152/1567, increasing hints and separate original solutions. No Hard reference is forced. Two clean whole-Atlas Java 17 builds pass 782 JUnit methods, 63 suites, 512 Arrays and 11 new methods, with zero failures, errors or skips. Eight current official examples pass through independently compiled ordinary-instance adapters, not online acceptance. General products use exact BigInteger arithmetic and an earliest-start, then earliest-end witness. The checked-long alternative may throw when a required ending product overflows. Current 152 guarantees every subarray product fits 32 bits, not merely the final answer. Only 04.25 adds local reviewed coverage. Teaching and code pixels, navigation, fresh source inventories, the full instruction audit, local registration and all eight regression fixtures passed. Local Atlas coverage is 64/784 reviewed, 720 unfinished; combined local coverage is 106/1052 reviewed, 946 unfinished. Published coverage remains 105/1052 until this checkpoint is pushed. Final registered-status pixels are inspected before sealing. Private push, independent full-history backup and exact new CI remain separate gates. Both repositories remain independent and private. Existing login only, no new token, spending or visibility change. The full project is unfinished.

[ProductSegments](src/main/java/atlas/arrays/ProductSegments.java) provides exact running states, a quadratic baseline, integer prefix/suffix value and a checked-long contrast. [ProductPractice](src/main/java/atlas/arrays/ProductPractice.java) separates sign-length tracking from any-three selection. [Tests](src/test/java/atlas/arrays/ProductSegmentsTest.java) compare values and witnesses against independently recomputed interval products, including exhaustive five-value arrays through length seven, full-int random cases and explicit overflow. [The demo](src/main/java/atlas/arrays/ProductSegmentsDemo.java) prints the different result contracts.

From the repository root after building with Java 17:

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.ProductSegmentsDemo
```

Actual output:

```text
maximum=24 range=[0,3)
prefix-suffix=24
checked-long=24
positive-length=3
any-three=500
```

The exact method counts O(n) arithmetic operations, not constant-time arbitrary-precision multiplication or constant-byte storage. The checked fixed-width method has the word-RAM cost only under its explicit product-range contract. None of these implementations sorts or changes the input. The shared source order and later unfinished rows remain unchanged.


## Matrix Traversal local review

Atlas Maximum Product Subarray is privately published at 3c13f31092472d92327012ec81082e28875b9521. Its [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45157394970) passed all 13 steps, 782 JUnit methods, eight audit fixtures and 327 diagram renders. All seven independently verified full-history backup parts were received. Handbook Counting Sort is privately published at 24e3e585a65a41d249d104a221a1b1647f159a28. Its [exact CI](https://github.com/miteshanshu/dsa-complete-handbook/actions/runs/45162170590) passed all 13 steps, 731 JUnit methods, six audit fixtures and 168 diagram renders. All five independently verified backup parts were received. Published coverage is Atlas 64/784 reviewed, 720 unfinished; Handbook 43/268 reviewed, 225 unfinished; combined 107/1052 reviewed, 945 unfinished. Earlier sections preserve historical counts. Prior CI does not validate new work.

[Matrix Traversal](notes/26-matrix-traversal.md) has passed local review and registration. The mapped Nested Loops foundation remains [explicit enumeration](../patterns/nested-enumeration.md), with a separate [matrix scan guide](../patterns/nested-grid-scans.md). [Boundary Simulation](../patterns/shrinking-grid-boundaries.md) compresses visited state only when the unvisited cells remain rectangular. The [comparison](../comparisons/grid-scans-vs-boundary-simulation.md) separates order, shape and storage. The [worked trace](../worked-examples/grid-boundary-trace.md) checks collapsed rows and columns. [Practice](../problem-sets/matrix-traversal-contracts.md) has Easy 867/1572 and Medium 54, increasing hints and original solutions. All seven official examples passed independently compiled ordinary-instance adapters, not online acceptance. Two clean whole-Atlas Java 17 builds passed 794 JUnit methods, 64 suites, 524 Arrays and 12 new methods, with zero failures, errors or skips. All walks leave source values and row references unchanged. Row-major supports ragged nonnull rows; other walks require a rectangle. Time is O(R+N), including row validation on zero-column input. Boundary auxiliary state is constant beyond returned output; visited simulation retains O(R+N) extra state. Only 04.26 adds local reviewed coverage. The separate 04.27 Spiral Matrix row stays unfinished. Teaching and code pixels, navigation, fresh source inventories, the full instruction audit, local registration and eight fixtures passed. Local Atlas coverage is 65/784 reviewed, 719 unfinished; combined local coverage is 108/1052 reviewed, 944 unfinished. Published coverage remains 107/1052 until this checkpoint is pushed. Final registered-status pixels are inspected before sealing. Private push, independent full-history backup and exact new CI remain separate gates. Both repositories remain independent and private. Existing login only, no new token, spending or visibility change. The full project is unfinished.

[GridWalks](src/main/java/atlas/arrays/GridWalks.java) provides row, column, boundary and visited orders. [MatrixPractice](src/main/java/atlas/arrays/MatrixPractice.java) provides a fresh transpose and long diagonal sum. [Tests](src/test/java/atlas/arrays/GridWalksTest.java) compare traversal against independent coordinate ranks, including thin, empty, ragged and aliased shapes. [The demo](src/main/java/atlas/arrays/GridWalksDemo.java) prints each order beside the unchanged source.

From the repository root after building with Java 17:

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.GridWalksDemo
```

Actual output:

```text
rows [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12]
columns [1, 5, 9, 2, 6, 10, 3, 7, 11, 4, 8, 12]
boundary [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]
visited [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]
transpose [[1, 5, 9], [2, 6, 10], [3, 7, 11], [4, 8, 12]]
diagonals 25
source [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12]]
```

The returned N values are output storage. Boundary compression removes a visited table, not those values or the need to read them. A fresh transpose also stores output row references. Empty output cannot encode a hidden column dimension. Later spiral, rotation, matrix search and 2D prefix rows retain their own teaching and audit gates.


## Spiral Matrix preparation

Atlas Matrix Traversal is privately published at 07e9a779dc38f04cb63fef88a351cca8ba801cf9. Its [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45165650999) passed all 13 steps, 794 JUnit methods, eight audit fixtures and 333 diagram renders. All seven independently verified full-history backup parts were received. Handbook Radix Sort is privately published at 61ed8286ede1af0a3c56acce8291b599c9e460b9. Its [exact CI](https://github.com/miteshanshu/dsa-complete-handbook/actions/runs/45168903636) passed all 13 steps, 742 JUnit methods, six audit fixtures and 173 diagram renders. All five independently verified full-history backup parts were received. Published coverage is Atlas 65/784 reviewed, 719 unfinished; Handbook 44/268 reviewed, 224 unfinished; combined 109/1052 reviewed, 943 unfinished. Earlier sections retain historical counts. Prior CI does not validate new work.

[Spiral Matrix](notes/27-spiral-matrix.md) is locally reviewed and registered, not yet published. Its mapped [Four-Boundary Traversal](../patterns/four-boundary-traversal.md) guide explains corner ownership, rectangular remainders and collapsed-edge guards. The prior [Boundary Simulation](../patterns/shrinking-grid-boundaries.md) guide and existing GridWalks reader remain unchanged. A new fresh rectangular writer separates output allocation from coordinate order. The [worked trace](../worked-examples/spiral-placement-trace.md) follows every side of a 4-by-5 layout. The [comparison](../comparisons/shrinking-vs-expanding-spirals.md) explains why an interior expanding walk needs growing legs rather than shrinking bounds. [Practice](../problem-sets/spiral-contracts.md) has current Medium 54, 59 and 885 with increasing hints and original solutions. All six official examples passed three independently compiled ordinary-instance adapters, not online acceptance. Two clean whole-Atlas Java 17 builds passed 804 JUnit methods in 65 suites, including 534 Arrays and 10 new methods, with zero failures, errors or skips. Fresh writer rows are independent and input values remain unchanged. Checked long cell counts precede output allocation; valid arithmetic does not promise sufficient heap. Writer time/output are O(R+N), including Java row storage; auxiliary state is O(1) beyond output. Expanding practice time is O(max(R,C)^2), not generally `O(R * C)`, because outside steps still count. Only 04.27 gains new local coverage. Local Atlas is 66/784 reviewed, 718 unfinished. Source 04.28 Matrix Rotation and later rows remain unfinished. Teaching and navigation inspection, fresh source/instruction audit, registration and all eight fixtures passed. Final registered-status pixels, private push, independent full-history backup and exact-head CI remain gates. Both repositories remain independent and private. Existing login only, no new token, spending or audience change. The full project is unfinished.

[SpiralLayouts](src/main/java/atlas/arrays/SpiralLayouts.java) writes fresh numbered or supplied-value layouts. [ExpandingSpiral](src/main/java/atlas/arrays/ExpandingSpiral.java) is a separate growing-leg contrast under current official practice limits. [Tests](src/test/java/atlas/arrays/SpiralLayoutsTest.java) use independent arithmetic ranks for both coordinate orders. [The demo](src/main/java/atlas/arrays/SpiralLayoutsDemo.java) shows output beside unchanged source values.

From the repository root after building with Java 17:

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.SpiralLayoutsDemo
```

Actual output:

```text
numbered [[1, 2, 3, 4], [10, 11, 12, 5], [9, 8, 7, 6]]
read [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12]
placed [[7, 7, -1], [9, 9, 0]]
source [7, 7, -1, 0, 9, 9]
expanding [[0, 0], [0, 1], [0, 2], [0, 3]]
```

The problem 54 list adapter also stores a temporary primitive result before boxing. Its O(N) extra space is distinct from the primitive reader's constant auxiliary state beyond output. Generating a fresh matrix is not rotating an existing one; source 04.28 remains independent.


## Matrix Rotation local checkpoint

Atlas Spiral Matrix is privately published at f3efa59a59768d890a045cd124dfe8c32566a419. Its [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45172492615) passed all 13 steps, 804 JUnit methods, eight audit fixtures and 338 diagram renders. All seven independently verified full-history backup parts were received. Handbook Hash Functions is privately published at b443a3e23d22c78984f345ce8084afe4e5e256f8. Its [exact CI](https://github.com/miteshanshu/dsa-complete-handbook/actions/runs/45175608838) passed all 13 steps, 753 JUnit methods, six audit fixtures and 177 diagram renders. All five independently verified full-history backup parts were received. Published coverage is Atlas 66/784 reviewed, 718 unfinished; Handbook 45/268 reviewed, 223 unfinished; combined 111/1052 reviewed, 941 unfinished. Older checkpoint paragraphs retain historical states. Prior CI does not validate new work.

[Matrix Rotation](notes/28-matrix-rotation.md) is locally reviewed and registered, not yet published. Local Atlas coverage is 67/784 reviewed and 717 unfinished; with Handbook 45/268, combined local coverage is 112/1052 reviewed and 940 unfinished. Both source techniques have separate teaching: [transpose and reverse](../patterns/transpose-and-reverse.md) derives the coordinate composition, and [layer-by-layer rotation](../patterns/layer-by-layer-rotation.md) proves disjoint four-cell ownership and safe write order. The [worked trace](../worked-examples/square-turn-trace.md) records every write. The [ownership comparison](../comparisons/physical-turns-and-views.md) separates physical mutation, fresh output and library views. [Practice](../problem-sets/matrix-turn-contracts.md) has current Easy 1886 and Medium 48 with increasing hints, proofs and original Java. Five official examples passed two separately compiled ordinary-instance standalone assemblies, not online accepted submissions. Two clean whole-Atlas Java 17 builds passed 815 JUnit methods in 66 suites, including 545 Arrays tests and 11 new methods, with zero failures, errors or skips. Both square mutation methods use O(n^2) time and O(1) auxiliary storage, including pairwise row-identity validation before writes. Fresh rectangular output and signed square turns have separate ownership contracts. Read-only equality checks all four coordinate maps without allocating another matrix. Only 04.28 is newly registered. Search in Matrix and later source rows remain unfinished. The full instruction/source audit, all eight fixtures and local registration passed. Final status inspection, private push, independent full-history backup and exact-head CI remain separate gates. Both repositories remain independent and private. Existing login only, no new token, spending or visibility change. The project is unfinished.

[MatrixTurns](src/main/java/atlas/arrays/MatrixTurns.java) keeps both original square mutation techniques and fresh-copy contracts together. [RotationalEquality](src/main/java/atlas/arrays/RotationalEquality.java) compares orientation without mutation. [The tests](src/test/java/atlas/arrays/MatrixTurnsTest.java) use an independently indexed destination-first oracle and verify row ownership.

From the repository root after building with Java 17:

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.MatrixTurnsDemo
```

Actual output:

```text
transpose/reverse: [[7, 4, 1], [8, 5, 2], [9, 6, 3]]
layers: [[7, 4, 1], [8, 5, 2], [9, 6, 3]]
rectangular copy: [[4, 1], [5, 2], [6, 3]]
minus one turn: [[2, 4], [1, 3]]
rotation matches: true
```

Four turns restoring input is insufficient alone, because a no-op also restores input. Exact one-turn coordinate comparisons detect that error. A quarter turn is not a one-cell spiral shift. Only source 04.28 is newly registered here.


## Search in Matrix preparation

Atlas Matrix Rotation is privately published at 85c0621e2a4099c0c6a683c9028b1b01c322f538. Its [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45180081704) passed all 13 steps, 815 JUnit methods, eight audit fixtures and 344 diagram renders. All seven independently verified full-history backup parts were received. Handbook Hash Tables is privately published at 4e78493e7b86dfe3e66738003e26915c9bd3f191. Its [exact CI](https://github.com/miteshanshu/dsa-complete-handbook/actions/runs/45184094975) passed all 13 steps, 764 JUnit methods, six audit fixtures and 181 diagram renders. All five independently verified full-history backup parts were received. Published coverage is Atlas 67/784 reviewed, 717 unfinished; Handbook 46/268 reviewed, 222 unfinished; combined 113/1052 reviewed, 939 unfinished. Older checkpoint paragraphs retain historical states. Prior CI does not validate new work.

[Search in Matrix](notes/29-search-in-matrix.md) is locally reviewed and registered, not yet pushed. [Virtual row-major binary search](../patterns/virtual-row-major-binary-search.md) derives a half-open interval over a total reading order. [Staircase elimination](../patterns/staircase-rectangle-elimination.md) proves a shrinking rectangle under sorted rows and columns, even when row ranges overlap. The [comparison](../comparisons/matrix-search-order-contracts.md) separates four order contracts and dimension-aware costs. [Practice](../problem-sets/matrix-membership-search.md) has current Medium 74 and 240, increasing hints, proofs and original Java. Four official examples passed two separately compiled ordinary-instance standalone assemblies, not online accepted submissions. Two clean whole-Atlas Java 17 builds passed 826 JUnit methods in 67 suites, including 556 Arrays tests and 11 new methods, with zero failures, errors or skips. Checked helpers validate all row shapes before searching, permit shared rows and never mutate input. Their O(m) shape cost stays separate from query work. The ordinary 74 adapter relies on statement guarantees and keeps logarithmic query time. Long virtual offsets avoid an int dimension-product overflow. Only 04.29 is locally registered, giving Atlas 68/784 reviewed and 716 unfinished. Published coverage above remains the last remote checkpoint. 2D Subarray Problems and later source rows remain unfinished. Full instruction/source audit and all eight fixtures passed. Final registered-status inspection, private push, independent full-history backup and exact-head CI remain separate gates. Both repositories remain independent and private. Existing login only, no new token, spending or visibility change. The project is unfinished.

[MatrixSearches](src/main/java/atlas/arrays/MatrixSearches.java) implements a scan, per-row binary search, virtual binary search and staircase. [The tests](src/test/java/atlas/arrays/MatrixSearchesTest.java) use a full cell-scan oracle, exhaustive small rectangles, seeded ordered matrices and explicit invalid-precondition counterexamples. They verify unchanged values and row identities.

From the repository root after building with Java 17:

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.MatrixSearchDemo
```

Actual output:

```text
reading-order 16: true
reading-order 13: false
overlapping staircase 4: true
overlapping flattened 4 (invalid precondition): false
rows-only binary 1: true
rows-only staircase 1 (invalid precondition): false
```

A successful call on one overlapping-row example does not justify flattened search. The demo deliberately shows a present target missed under an invalid premise. Ordering is a caller precondition, not a hidden scan. Only source 04.29 is newly registered here.


## 2D Subarray Problems preparation

Atlas Search in Matrix is privately published at 61c2bb6ed2c0417d5bd75b4ecaf90595636d59ef. Its [exact CI](https://github.com/miteshanshu/dsa-pattern-atlas/actions/runs/45187837772) passed all 13 steps, 826 JUnit methods, eight audit fixtures and 349 diagram renders. Its seven independently verified full-history backup parts were transferred. Handbook HashMap is privately published at 73678dcbe4fce318da2fdc83d9405dfb541e2ec9. Its [exact CI](https://github.com/miteshanshu/dsa-complete-handbook/actions/runs/45192318161) passed all 13 steps, 775 JUnit methods, six audit fixtures and 185 diagram renders. Its five independently verified full-history backup parts were transferred. Published coverage is Atlas 68/784 reviewed, 716 unfinished; Handbook 47/268 reviewed, 221 unfinished; combined 115/1052 reviewed, 937 unfinished. Older checkpoint sections are historical. Prior CI does not validate this draft.

[2D Subarray Problems](notes/30-2d-subarray-problems.md) is locally reviewed and registered, not yet pushed. The source means contiguous rectangular submatrices here. [2D Prefix Sum](../patterns/2d-prefix-sum.md) derives an owned padded table and four-corner cancellation. [Row Compression](../patterns/row-compression.md) fixes boundaries on the shorter axis and counts earlier prefix occurrences in each fresh band. The [worked trace](../worked-examples/rectangle-boundaries-and-bands.md) follows table entries and all three signed bands. The [comparison](../comparisons/rectangle-prefix-vs-compression.md) separates specified-region queries, target counting and other inner objectives. [Practice](../problem-sets/rectangle-sums-and-target-counts.md) has current Medium 304 and Hard 1074, increasing hints and original ordinary-class adapters. Two standalone assemblies passed all four official examples, producing six values. That is not online acceptance. Two clean Java 17 builds passed 837 JUnit methods across 68 suites, including 567 Arrays tests and 11 new methods, with zero failures, errors or skips. General helpers use long and checked arithmetic, reject malformed shapes and do not mutate input. The prefix table is detached; valid empty queries return zero. Compression handles signed cells, keeps frequencies rather than a set, and queries before recording. Expected time is O(s squared times l) under dispersed hashes, with O(l) live working state. Collision and total-allocation caveats are separate. Only 04.30 is locally registered, giving Atlas 69/784 reviewed and 715 unfinished. Published coverage above remains the last remote checkpoint. Rearrange by Sign / Parity and later rows remain unfinished. Full instruction/source audit and all eight fixtures passed. Final registered-status inspection, private push, independent full-history backup and exact-head CI remain separate gates. Both repositories remain independent and private. Existing login only, no new token, spending or visibility change. The project is unfinished.

[RectangleSums](src/main/java/atlas/arrays/RectangleSums.java) owns a padded prefix table. [TargetRectangles](src/main/java/atlas/arrays/TargetRectangles.java) pairs the shorter axis without allocating a transpose. [Tests](src/test/java/atlas/arrays/RectanglePatternsTest.java) use direct BigInteger cell scans, exhaustive small matrices, seeded full-int cases, transposes, ownership checks, shape/bound errors and counts beyond int.

From the repository root after building with Java 17:

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.RectanglePatternsDemo
```

Actual output:

```text
whole=6
right block=4
empty=0
detached=2
zero rectangles=5
wide zeros=6
tall zeros=6
```

A constant-time region sum does not count all rectangles in constant time. The objective decides which repeated work to remove. Only source 04.30 is newly registered here.


## Current checkpoint, Rearrange by Sign / Parity

The preceding 2D Subarray Problems and rendering/navigation releases are privately published with successful exact-head CI and independent backups. Older status paragraphs above are retained as historical checkpoint context, not current publication state.

[Rearrange by Sign / Parity](notes/31-rearrange-by-sign-parity.md) is newly reviewed locally. [Two Pointers](../patterns/two-pointers-boundaries.md) proves each boundary move; [Partitioning](../patterns/partitioning.md) proves category regions. The existing Two Pointers guide retains its exact reviewed bytes. [BinaryPartitions](src/main/java/atlas/arrays/BinaryPartitions.java) separates inward unstable parity, scan/write negatives and stable buffered parity. [StableSignAlternation](src/main/java/atlas/arrays/StableSignAlternation.java) validates a balanced nonzero domain before positive-first stable placement. Run `java -cp 04-arrays/target/classes atlas.arrays.PartitionDemo` after compilation.

The [worked trace](../worked-examples/partition-boundaries-and-stable-slots.md), [comparison](../comparisons/partition-stability-vs-alternation.md) and [practice](../problem-sets/parity-partition-and-sign-alternation.md) distinguish grouping, stability and alternating output. Five distinct static diagrams retain editable Mermaid. Two independent ordinary adapters passed all four official 905/2149 examples locally, not online acceptance. Two clean full Java 17 builds passed 849 JUnit methods/69 suites, 579 Arrays methods, 12 new methods, zero failures/errors/skips.

Only 04.31 adds coverage. Local Atlas 70/784, 714 unfinished; Handbook 48/268, combined 118/1052, 934 unfinished. Count Inversions and later Partitioning occurrences remain unfinished. Private publication, final registered navigation checks, backup and exact-head CI are separate gates. Revision checklist: state predicate, boundary, order, mutation and zero policy; recheck unknown incoming values; test permutation separately from grouping; preserve both groups before claiming stability; distinguish category slots from contiguous partitioning.


## Count Inversions checkpoint

Older checkpoint paragraphs above are historical. The prior 31 Arrays source rows, rendering and navigation releases are privately published with exact-head CI and independent backups.

[Count Inversions](notes/32-count-inversions.md) is newly reviewed locally. [Modified Merge Sort](../patterns/modified-merge-sort-inversions.md) partitions pairs by original index halves and batches remaining left values. [Fenwick Tree](../patterns/fenwick-inversion-counting.md) scans a suffix multiset and queries strict rank prefixes. The [worked trace](../worked-examples/inversions-halves-and-ranks.md), [comparison](../comparisons/merge-count-vs-fenwick.md) and [practice](../problem-sets/inversion-counts-and-right-smaller.md) separate total counts from per-position results. Six distinct diagrams retain editable Mermaid and visible PNG images.

[InversionCounts](src/main/java/atlas/arrays/InversionCounts.java) preserves the input and accepts full-int values. [CountSmallerFenwick](src/main/java/atlas/arrays/CountSmallerFenwick.java) returns the LeetCode list shape. [InversionCountInput](src/main/java/atlas/arrays/InversionCountInput.java) reads the SPOJ whitespace-separated input shape. Both ordinary judge assemblies compile alone and pass all five official examples locally, not online acceptance. Two clean full Java 17 builds passed 861 tests in 71 suites, including 12 new methods. Run `java -cp 04-arrays/target/classes atlas.arrays.InversionCountInput` after compilation and supply the sample input from practice.

Only 04.32 adds reviewed source coverage. Atlas 71/784 and Handbook 50/268 give combined 121/1052, with 931 rows unfinished. All 32 Arrays rows are now reviewed, not all later mapped uses of their patterns. Registration is not publication. Final navigation inspection, private push, independent backup and exact-head CI remain gates.

Revision checklist: define strict positional pairs; take left on merge equality; add the entire remaining-left count; distinguish compressed coordinates from frequencies and tree blocks; query the strict suffix prefix before updating; promote total arithmetic; state mutation and output storage separately.
