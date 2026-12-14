# Sorting Algorithms

Sorting changes a sequence into a chosen order while preserving its occurrences. I first need to know what the order means, whether equal keys must keep their identity order, whether the input may change, and how much time and storage are allowed. Those decisions matter more than recognizing a familiar loop.

This chapter follows all 16 source rows in their original order. Rows 07.01 through 07.14 are privately published with successful exact-head CI. Row 07.15 has locally reviewed teaching and code; final integrity and publication gates remain for this new row. Later rows remain planned, not completed by references from this lesson.

## Prerequisites and terms

Start with [arrays](../04-arrays/README.md), [loops and values](../01-programming-fundamentals/README.md) and [cost analysis](../02-time-and-space-complexity/README.md). A key is the value used to compare records. Stability means equal keys keep their original relative order. In-place describes auxiliary storage, not whether a caller's input stays unchanged. A comparison can do work without changing anything. An inversion is a strict out-of-order pair of positions, not just an adjacent decrease.

## Source order and learning path

Read the row's own note, trace its diagram with actual values, run its implementation and tests, then explain which inputs make the mapped technique fit or fail. Source mappings are preserved even when an alternative algorithm is discussed.

1. [Bubble Sort](notes/01-bubble-sort.md). Locally reviewed teaching and code. Source 07.01. Mapped techniques: Adjacent Swapping; Repeated Passes.
2. [Selection Sort](notes/02-selection-sort.md). Locally reviewed teaching and code. Source 07.02. Mapped techniques: Minimum Selection; In-place Swapping.
3. [Insertion Sort](notes/03-insertion-sort.md). Locally reviewed teaching and code. Source 07.03. Mapped techniques: Sorted Prefix Maintenance; Element Shifting.
4. [Merge Sort](notes/04-merge-sort.md). Locally reviewed teaching and code. Source 07.04. Mapped techniques: Divide and Conquer; Two-Pointer Merge.
5. [Quick Sort](notes/05-quick-sort.md). Locally reviewed teaching and code. Source 07.05. Mapped techniques: Partitioning; Pivot Selection; Divide and Conquer.
6. [Heap Sort](notes/06-heap-sort.md). Locally reviewed teaching and code. Source 07.06. Mapped techniques: Heap Construction; Repeated Root Extraction.
7. [Counting Sort](notes/07-counting-sort.md). Locally reviewed teaching and code. Source 07.07. Mapped techniques: Frequency Counting; Prefix Sum.
8. [Radix Sort](notes/08-radix-sort.md). Locally reviewed teaching and code. Source 07.08. Mapped techniques: Digit-Wise Stable Sorting.
9. [Bucket Sort](notes/09-bucket-sort.md). Locally reviewed teaching and code. Source 07.09. Mapped techniques: Value Distribution; Per-Bucket Sorting.
10. [Sort by Frequency](notes/10-sort-by-frequency.md). Locally reviewed teaching and code. Source 07.10. Mapped techniques: HashMap + Custom Comparator.
11. [Sort by Multiple Conditions](notes/11-sort-by-multiple-conditions.md). Locally reviewed teaching and code. Source 07.11. Mapped techniques: Custom Comparator; Tie-Breaking.
12. [Sort Nearly Sorted Array](notes/12-sort-nearly-sorted-array.md). Locally reviewed teaching and code. Source 07.12. Mapped techniques: Min Heap.
13. [Merge K Sorted Arrays](notes/13-merge-k-sorted-arrays.md). Locally reviewed teaching and code. Source 07.13. Mapped techniques: Min Heap; K-Way Merge.
14. [Count Inversions](notes/14-count-inversions.md). Locally reviewed teaching and code. Source 07.14. Mapped techniques: Merge Sort Modification.
15. [Quickselect](notes/15-quickselect.md). Locally reviewed teaching and code. Source 07.15. Mapped techniques: Partitioning; Selection Algorithm.
16. [Wave / Zigzag Sorting](notes/16-wave-zigzag-sorting.md). Locally reviewed teaching and code. Mapped techniques: Greedy Swapping; Local Ordering.

## Start with local repair, then compare alternatives

[Bubble Sort](notes/01-bubble-sort.md) joins [adjacent exchange repair](../patterns/adjacent-exchange-repair.md) with [repeated passes](../patterns/repeated-sorting-passes.md). Strict neighboring swaps preserve equal-key order and remove exactly one inversion. A left-to-right pass moves a maximum right, certifying a final suffix. Fixed shrinking passes remain quadratic on sorted input; a last-exchange boundary can stop after a no-swap pass and skip a larger certified suffix.

[The complete library](src/main/java/atlas/sorting/AdjacentBubble.java) implements fixed and adaptive int sorting, tagged-reference stability and an immutable actual-comparison trace. It rejects null, accepts empty and singleton arrays, compares signed ints without subtraction, and uses long work counters. Snapshot trace is capped at 64 before mutation and stores more than constant space. [The worked example](../worked-examples/bubble-last-exchange.md) records all six comparisons for [4,1,3,2], including no-swap work. Each teaching document has its own editable Mermaid source plus static PNG and SVG.

[Compare work with swaps](../comparisons/bubble-work-and-swap-count.md) before selecting an algorithm. A small value at the right can take one leftward move per pass, despite few inversions. Ordinary selection's long-distance swap can break stability. Insertion's sorted-prefix schedule handles that directional example differently. These comparisons do not mark the later source algorithms complete.

## Runnable Java and practice

From the repository root run `mvn -B clean verify`, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.AdjacentBubbleDemo`. See [JUnit tests](src/test/java/atlas/sorting/AdjacentBubbleTest.java). Two clean whole-repository Java 17 builds passed 1217 tests in 131 suites. The six new methods use exhaustive small arrays, independent sorted/inversion oracles, tagged identities, seeded full-int inputs, trace replay, rejected nulls and over-limit trace calls, and a 100000-value ordered array.

[Practice with hints](../problem-sets/bubble-sort-practice.md) distinguishes answers. [Height Checker](../solutions/height-checker-1051.md) is Easy and counts mismatched positions using a sorted copy, not swaps. Its [exact standalone](judge/height-checker-1051/Solution.java) passed 102658 independent local cases. [HackerRank Sorting: Bubble Sort](../solutions/hackerrank-ctci-bubble-sort.md) is Easy and prints exact swap-count/first/last lines. Its [current List function](judge/hackerrank-ctci-bubble-sort/Result.java) preserves the statement's n complete passes and passed 100655 independent value/stdout cases, including official length-600 boundaries.

Medium 912 explicitly requires O(n log n), so bubble is not a complete solution. Hard 1703 groups k ones rather than globally sorting. Both are verified explained extensions only. No online submission, personal solve or acceptance is claimed.

## Common mistakes and revision

Do not confuse a swap count with mismatched positions, or a small swap count with fast comparisons. Do not compare by subtraction, swap equal keys, read j+1 past the active boundary, stop after one ordered pair, or give a retained-snapshot debugger the sorter's constant-space claim. Sorting a copy still costs storage.

Before the next source row, derive the suffix invariant and last-exchange boundary, explain strict tie stability, replay both directional examples, and choose a method from the requested target and constraints. Later counting and efficient-sort rows remain unfinished. Return to the [repository](../README.md) or source inventory.


## Find the next minimum before moving it

[Selection Sort](notes/02-selection-sort.md) joins [minimum selection](../patterns/minimum-selection-scan.md) with [distant in-place swapping](../patterns/distant-swap-placement.md). A full suffix scan proves which value belongs at the next prefix position. Delaying movement until that scan ends keeps swaps at most n-1, while comparisons remain exactly n(n-1)/2 on every input order. A no-swap selection pass is not a safe early-stop signal. Distant swapping can reverse equal-key identities even with a strict first-minimum tie rule.

The [pass ledger](../worked-examples/selection-prefix-ledger.md) separates scan decisions from immutable before/after pass snapshots. The [comparison guide](../comparisons/selection-scans-swaps-and-stability.md) distinguishes key comparisons, pair swaps, array writes and stable shifts. Stable selection preserves identity order by shifting but loses the linear-write bound. All nine new teaching documents have distinct editable Mermaid sources plus static PNG and SVG.

Run the root build, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.MinimumSelectionDemo`. The [library](src/main/java/atlas/sorting/MinimumSelection.java) implements immediate-exchange baseline, delayed selection, bounded immutable pass trace, tagged unstable swapping and stable shifting. The [five JUnit methods](src/test/java/atlas/sorting/MinimumSelectionTest.java) check 9841 exhaustive ternary arrays, 3000 seeded full-int arrays, 500 independent pass replays, 1000 tagged identity/write checks, null and trace-limit rejection before mutation, immutable snapshot ownership, and a 10000-value reverse array with 49995000 exact comparisons. Two clean Java 17 builds passed 1222 tests in 132 suites. The earlier bubble build counts above are historical.

[Verified practice with hints](../problem-sets/selection-sort-practice.md) provides three separate original complete functions. [Easy 1051 selection on a clone](../solutions/height-checker-selection-1051.md) preserves original positions. [Medium 215 bounded frequency](../solutions/kth-largest-bounded-215.md) selects a rank while counting duplicate occurrences. [Hard 41 guarded placement](../solutions/first-missing-positive-placement-41.md) meets its required linear time and constant auxiliary space without selection sorting. Together their exact native standalones pass 98868 independent official-domain cases. These extensions do not mark later counting, heap, partition or cyclic-placement source rows complete. No online acceptance is claimed.

Revision means explaining both source mappings, the prefix and candidate invariants, why strict ties do not prove stability, and why a no-swap pass cannot stop. Derive comparisons and writes separately, then reject the sorter when the actual task's bounds require another approach. Only 07.02 added coverage at that checkpoint. The insertion checkpoint below adds 07.03; rows 07.05 through 07.16 remain unfinished.


## Grow the sorted consumed prefix

[Insertion Sort](notes/03-insertion-sort.md) joins [sorted prefix maintenance](../patterns/incremental-sorted-prefix.md) with [saved-key shifting](../patterns/saved-key-shifting.md). Before each pass the prefix contains exactly the consumed occurrences in sorted order. Its positions are not globally final. Save the next key before moving larger predecessors right. Strict shifts and an upper-bound binary search preserve equal-key identity order. A stationary key does not justify stopping before future input.

[The pass ledger](../worked-examples/insertion-gap-ledger.md) tracks the logical hole and saved key. Four strict inversions in [4,2,3,2] produce four shifts, seven slot writes and six comparisons. Linear search takes Theta(n+I) time for nonempty input with I inversions. Binary search reduces worst-case comparisons but keeps the same shifts and quadratic worst-case movement. Ordinary state is constant; retained full snapshots are quadratic and bounded at 64 before mutation. [The comparison](../comparisons/insertion-search-versus-movement.md) separates search from representation costs.

Run the root build, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.PrefixInsertionDemo`. The [library](src/main/java/atlas/sorting/PrefixInsertion.java) implements adjacent exchange, saved-key shifts, binary upper-bound insertion and tagged stable variants. [Six new JUnit methods](src/test/java/atlas/sorting/PrefixInsertionTest.java) check 9841 exhaustive ternary arrays,3000 full-int seeded arrays,500 pass replays,1500 tagged identity schedules, exact long counters, rejection before mutation and immutable snapshots. Two clean whole Java 17 builds pass 1228 tests in 133 suites. Earlier counts above are historical.

[Verified practice and hints](../problem-sets/insertion-sort-practice.md) use each contract rather than forcing array insertion everywhere. [Easy 88](../solutions/merge-sorted-array-backward-88.md) merges backward into supplied slots. [Medium 147](../solutions/insertion-sort-list-stable-147.md) relinks original nodes with stable ties and a tail append guard. [Hard 1649](../solutions/create-sorted-array-frequencies-1649.md) counts strict ranks using a one-based frequency tree instead of materializing an array. Exact native functions pass 89859 local cases. These extensions do not complete later source rows. No online acceptance is claimed.

Revision means proving the consumed-prefix and logical-hole invariants, deriving shifts=I and writes=I+M, explaining stable upper bound and rejecting quadratic movement for unrestricted large input. Only 07.03 adds coverage at this checkpoint. Rows 07.05 through 07.16 remain unfinished.


## Sort balanced children, then merge their frontiers

[Merge Sort](notes/04-merge-sort.md) separates [balanced range decomposition](../patterns/balanced-range-decomposition.md) from [two-frontier merging](../patterns/sorted-frontier-merge.md). Each contiguous child returns sorted original occurrences. The combine consumes the smaller unread head, drains an exhausted side and chooses left on ties. A recursive shape alone proves neither sortedness nor preservation. [The actual ledger](../worked-examples/merge-range-ledger.md) runs [4,1,3,2] through three merges, five comparisons, eight scratch writes and eight destination writes.

[Compare schedules and storage](../comparisons/merge-schedules-space-and-stability.md). Plain top-down and bottom-up array sorts are Theta(n log n) even on ordered input because they still copy and merge. An explicit post-child boundary check makes ordered input linear, but keeps the linear buffer. Bottom-up removes frames, not scratch. Full retained traces store quadratic output and reject length above 64 before writes. [The library](src/main/java/atlas/sorting/RangeMerge.java), [small compiled templates](src/main/java/atlas/sorting/RangeMergeTemplates.java) and [tests](src/test/java/atlas/sorting/RangeMergeTest.java) distinguish these costs and ownership contracts.

Run the root build, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.RangeMergeDemo`. Two clean whole Java 17 builds pass 1234 tests in 134 suites. Six new JUnit methods include 9841 exhaustive arrays,3000 full-int seeds,1500 tagged identity cases,500 trace replays, exact counters and a 200003-value reverse array. Nine new teaching documents have distinct editable Mermaid and static PNG/SVG diagrams. Earlier build counts are historical.

[Practice and increasing hints](../problem-sets/merge-sort-practice.md) compare [Easy977](../solutions/sorted-squares-two-frontiers-977.md) with opposite magnitude fronts, [Medium148](../solutions/sort-list-bottom-up-148.md) with stable iterative original-node merging and [Hard493](../solutions/reverse-pairs-cross-half-493.md) with cross-half counting before merge. Exact native functions pass 575437local cases. The linked solution meets its constant-extra-space follow-up; a linear-buffer array sort is not called the smallest-space solution to912. No online acceptance is claimed.

Revision means proving both child contracts, the unread-frontier invariant, occurrence preservation and stable ties. Explain why ordered-child skipping cannot bypass reverse-pair counting, and derive time, peak live arrays, allocation volume and retained trace output separately. Only07.04 adds coverage here. Rows 07.05 through 07.16 remain unfinished, including independent Count Inversions and Merge K Sorted Arrays lessons.


## Partition first, then finish only the unequal sides

[Quick Sort](notes/05-quick-sort.md) joins [four-region partitioning](../patterns/four-region-partitioning.md), [pivot selection](../patterns/quick-pivot-selection.md) and [partition-based divide and conquer](../patterns/partition-divide-and-conquer.md). Save the pivot value before swaps can move its original slot. Maintain a less prefix, equal middle, unknown range and greater suffix. Every case shrinks unknown by one. A greater-value swap leaves scan in place because the incoming value has not been classified. The equal band is finished, but neither unequal side is sorted yet.

[Compare return contracts](../comparisons/quick-partition-contracts.md) before choosing recursive bounds. A Lomuto final position, a Hoare split boundary and a three-way equal band are different answers. Their recursive ranges are not interchangeable. The [actual ledger](../worked-examples/quick-partition-ledger.md) sorts [3,1,3,5,2,3] with 8 examined values, 8 key comparisons, 3 actual non-self swaps, 2 partitions and one live frame. Median-of-three adds exactly three key comparisons per partition in this implementation. It is a sampling heuristic, not a worst-case guarantee.

Run the root build, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.PivotPartitionDemo`. The [library](src/main/java/atlas/sorting/PivotPartition.java) separates FIRST, MEDIAN_OF_THREE and RANDOM policies. The [small compiled template](src/main/java/atlas/sorting/PivotPartitionTemplates.java) gives the core contracts without instrumentation. Recursing only on the smaller side and looping on the larger side bounds live call frames by O(log n), even when partition work is quadratic. This unstable in-place rearrangement does not preserve equal-key identity order. Full retained snapshots use quadratic storage and reject length above 64 before writes.

Two clean whole-repository Java 17 builds pass 1243 tests in 135 suites. The [nine new JUnit methods](src/test/java/atlas/sorting/PivotPartitionTest.java) cover 88573 exhaustive sort inputs under every policy and the compiled template, 1500 seeded full-int inputs, structured arrays, 5985 every-pivot/subrange cases, range isolation and rejected writes, exact quadratic FIRST work with one frame, a 200003-value random array and detached immutable traces. Ten new teaching documents have distinct editable Mermaid sources and static PNG/SVG diagrams. Earlier build counts above are historical.

[Practice and increasing hints](../problem-sets/quick-partition-practice.md) distinguish [Easy 905 predicate grouping](../solutions/parity-predicate-partition-905.md), [Medium 75 three-label ordering](../solutions/color-three-way-partition-75.md) and [Hard 315 stable value-partition counting](../solutions/smaller-right-stable-partition-315.md). The first two need one partition rather than full quicksort. The Hard extension retains original-index order in stable value buckets and counts strict smaller-right contributions before scattering. It uses O(n) arrays, expected O(n log n) time and quadratic worst time. It is not the unstable main sort. Three ordinary native Java functions compile independently and pass all seven official examples, exhaustive short inputs and native maximum-domain tests. No online acceptance is claimed.

Revision means proving the four-region invariant, strict progress and occurrence preservation, deriving bounds from the exact return contract, and separating time, stack and retained-output costs. Explain why greater-side swaps must be re-examined, why equal keys finish together and why stable original-index order matters for smaller-right counts. Only 07.05 adds coverage here. Rows 07.06 through 07.16 remain unfinished, including the independent Quickselect lesson.


## Build a useful partial order, then shrink its boundary

[Heap Sort](notes/06-heap-sort.md) joins [bottom-up heap construction](../patterns/bottom-up-heap-construction.md) with [repeated root extraction](../patterns/shrinking-root-extraction.md). Reverse internal-node order gives every repaired root two heap-ordered children. The maximum root can then move to the last active slot. Shrink the boundary before sinking its replacement. The active prefix is heap-ordered, not sorted; the finished suffix is ascending and dominates every active value.

[The complete ledger](../worked-examples/heap-boundary-ledger.md) starts with [4,1,7,3,2]. Build takes four key comparisons and two exchanges to reach [7,3,4,1,2]. Drain takes five key comparisons and six exchanges, including four boundary exchanges. The [comparison guide](../comparisons/heap-sort-and-priority-frontiers.md) separates complete order from a dynamic maximum, a batch rank and stable ordering. Full sorting is unnecessary for the three practice problems.

Run the root Java 17 build, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.HeapBoundaryDemo`. The [library](src/main/java/atlas/sorting/HeapBoundary.java) sorts half-open ranges with relative indices, iterative sinking and an overflow guard before child-index arithmetic. Ordinary sort uses O(1) extra space and has O(n log n) worst-case time. This early-stop version is linear on all-equal keys. It is unstable. Optional immutable full snapshots use quadratic output storage and reject lengths above 64 before writes. The separate [owning min/max frontier](src/main/java/atlas/sorting/ExtremumFrontier.java) clones its input and supports arrivals between removals. Its O(n) storage must not be called the sorter's constant workspace.

Two clean whole-repository builds pass 1251 tests in 137 suites. Eight new JUnit methods check exhaustive short ranges, independent sorted/permutation and trace invariants, measured build/drain work, rejected metadata, detached snapshots, 100003 values, 100000 mixed multiset-oracle operations per queue orientation, sorted rank oracles and exhaustive project schedules. Nine teaching documents have distinct editable Mermaid and static PNG/SVG diagrams. Eleven new Java files include three independently compiled native judge functions. Earlier build counts above are historical.

[Practice and hints](../problem-sets/heap-frontier-practice.md) distinguish [Easy1046 dynamic stone reduction](../solutions/stone-reduction-1046.md), [Medium215 bounded min-frontier rank](../solutions/bounded-selection-215.md) and [Hard502 sorted eligibility plus maximum profit](../solutions/capital-frontier-502.md). Native functions pass 12000,15000 and5000 seeded independent checks respectively, plus all six official examples. IPO capital thresholds are not money spent. Independent nonnegative profits make the exchange argument work; a heap alone does not prove greediness. No online acceptance is claimed.

Revision means proving why leaves need no repair, why reverse parent order works and why the larger child must be selected. Derive the linear build by node heights rather than multiplying loose bounds. Explain why boundary shrinking protects the sorted suffix, why equal keys can reverse identity, and why a priority queue is not a globally sorted traversal. Only07.06 adds coverage here. Rows07.07 through07.16 remain unfinished, including the independent nearly-sorted, k-way merge and Quickselect lessons.


## Assign destinations from bounded counts

[Counting Sort](notes/07-counting-sort.md) joins [bounded frequency counting](../patterns/bounded-key-frequencies.md) and [exclusive prefix destinations](../patterns/exclusive-prefix-destinations.md). Counts give group sizes. Prefixes reserve disjoint output intervals. A forward scan takes each key's next unused slot, preserving original order among equal records. These are separate invariants; a sorted list of values alone cannot prove stability.

[The destination ledger](../worked-examples/counting-destination-ledger.md) follows keys [2,-1,2,0,-1] with labels A through E. Counts are [2,1,0,2], starts [0,2,3,3], original-index order [1,4,3,0,2] and label order B,E,D,A,C. The empty key 1 bucket has no output positions. Original starts remain fixed; a private working cursor changes after each placement.

Run `mvn -B clean verify` at the root, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.CountingPositionsDemo`. The [library](src/main/java/atlas/sorting/CountingPositions.java) accepts an inclusive signed interval and caller bucket budget. It widens before subtraction, validates keys before the counter allocation, and leaves input unchanged. Counting and stable distribution take O(n+R) time and O(n+R) storage, even though the input may be empty. A full signed range needs 4294967296 buckets and is rejected. A numeric overflow guard does not promise available heap. Optional immutable traces reject more than 64 records or 256 buckets.

[Choose the output contract](../comparisons/counting-sort-and-domain-reduction.md) before allocating a histogram. [Practice](../problem-sets/counting-destinations-practice.md) compares [Easy 1051 height mismatches](../solutions/height-mismatch-1051.md), [Medium 274 capped citation thresholds](../solutions/capped-citations-274.md) and [Hard 41 in-place positive occupancy](../solutions/positive-occupancy-41.md). The first emits expected heights without a full stable permutation. The second scans suffix counts rather than smaller-key prefixes. The third uses input slots to meet constant auxiliary space and is not stable counting sort. Input mutation is explicit.

Two clean Java 17 builds pass 1,258 tests in 139 suites. Ten new Java files and nine teaching documents with distinct editable/static diagrams were reviewed. Three exact native functions compile independently and pass 42,000 seeded cases plus eight official examples. These are local tests, not online acceptance. Earlier counts above describe prior batches.

For revision, prove interval disjointness, complete filling and tied-record order separately. Explain why exclusive starts pair with a forward input scan, while inclusive ends pair with a backward scan. Give a case where a huge sparse range makes counting unattractive, why h-index capping is valid, and why auxiliary counting fails First Missing Positive's space contract. Only 07.07 adds coverage. Rows 07.08 through 07.16 remain unfinished.


## Keep earlier digit order inside the next digit group

[Radix Sort](notes/08-radix-sort.md) joins [stable digit composition](../patterns/stable-digit-composition.md) with the earlier bounded counting pass. Four byte passes order signed Java keys by transforming the sign bit, counting each selected byte, reserving exclusive intervals and scattering the current occurrence order forward. Stable lower-digit order survives inside higher-digit ties. A pass must not restart from original order.

[The actual pass ledger](../worked-examples/radix-signed-byte-ledger.md) follows repeated 256, negative values and both signed extremes through shifts 0, 8, 16 and 24. Equal keys retain original indices. [Compare representation and required output](../comparisons/radix-width-domain-and-comparisons.md) before choosing a histogram, radix or general comparator. Fixed width and affordable digit alphabet are part of the cost argument.

Run the root Java 17 build, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.DigitRadixDemo`. The [library](src/main/java/atlas/sorting/DigitRadix.java) leaves input unchanged and returns detached original-index order or copied values. Its four retained immutable trace snapshots use O(4n) output, with a pre-allocation bound of 64 keys. The [minimal template](src/main/java/atlas/sorting/DigitRadixTemplates.java) omits tracing. A separate decimal alternative accepts only nonnegative keys and uses a long exponent.

Two clean full builds pass 1,266 tests in 141 suites. Eight new JUnit methods include exhaustive short arrays, full signed ints, independent masked-suffix trace oracles, 100,003 values and native boundaries. Eleven Java files and eight teaching documents with distinct editable/static diagrams were reviewed. Six complete-class fences match compiled source. Earlier counts above are historical.

[Practice with increasing hints](../problem-sets/radix-stable-digits-practice.md) distinguishes [Easy 1051 positions](../solutions/radix-height-checker-1051.md), [Medium 2191 stable original payloads](../solutions/stable-mapped-radix-2191.md) and [Hard 493 original-index pairs](../solutions/radix-ranked-pairs-493.md). Three native classes compile independently and pass 39,000 seeded cases plus seven official examples. Reverse Pairs also needs original-arrival rank counts and takes O(n log n) overall. Optional 164 Maximum Gap is currently Medium. No online acceptance is claimed.

For revision, prove the processed-suffix invariant, explain why forward distribution is stable, derive signed order without absolute value and separate sort workspace from trace output. Explain the actual requested output before choosing a method. Only 07.08 adds coverage. Rows 07.09 through 07.16 remain unfinished, including independent Bucket Sort and Count Inversions lessons.


## Distribute ranges, then finish each range

[Bucket Sort](notes/09-bucket-sort.md) separates [Value Distribution](patterns/value-distribution.md) from [Per-Bucket Sorting](patterns/per-bucket-sorting.md). Monotone range IDs establish order between slices. Stable scatter keeps occurrence order inside a slice, and strict-greater insertion finishes local order without swapping equal keys. A bucket number alone does not sort its members.

[The distribution ledger](worked-examples/bucket-distribution-ledger.md) keeps original positions visible through counts, exclusive boundaries, stable scatter and the unsorted 42, 38, 30 slice. [Compare bucket, counting and radix contracts](comparisons/bucket-counting-radix.md) before choosing. Local insertion has cost tied to squared occupancy. Expected linear time needs a stated input model, not a convenient bucket count.

Run the root Java 17 build, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.DistributionBucketsDemo`. The [library](src/main/java/atlas/sorting/DistributionBuckets.java) leaves inputs unchanged and supports signed integer original-index ordering or copied sorted values, plus finite normalized doubles. Resource and numeric contracts are explicit. Two immutable snapshots are capped before allocation.

Two clean full builds pass 1,273 tests in 143 suites. Seven new JUnit methods cover exhaustive and seeded cases, full signed endpoints, stable ownership, finite-double rejection, signed zero and large arrays. Ten Java files, nine teaching documents and nine distinct diagrams were reviewed. Five complete-class fences match compiled source. Earlier counts above are historical.

[Practice hints](problem-sets/bucket-contract-practice.md) distinguish [Easy 1051 positional mismatch](solutions/bucket-height-checker-1051.md), [Medium 164 maximum gap summaries](solutions/range-gap-164.md) and [Hard 220 active window cells](solutions/window-buckets-220.md). Three independently compiled native classes pass 45,000 seeded cases and seven official examples. The last two deliberately avoid local sorting because the output needs less information. No online acceptance is claimed.

For revision, prove inter-bucket order, local stability and the occupancy cost. Explain why observed endpoints do not create an independent uniform model. Derive the maximum-gap width bound and justify window expiry separately. Only 07.09 adds coverage. Rows 07.10 through 07.16 remain unfinished.


## Count, freeze, rank and expand

[Sort by Frequency](notes/10-sort-by-frequency.md) teaches the exact HashMap + Custom Comparator mapping through [count, freeze, sort, expand](../patterns/count-freeze-sort-expand.md). Count all occurrences before comparing groups. Freeze final counts and required tie metadata, sort only distinct keys, then emit each full group. HashMap iteration order is not a valid tie policy.

[The worked ledger](worked-examples/frequency-order-ledger.md) keeps counts, first positions, group ranks and output writes separate. [Contract comparison](comparisons/frequency-order-contracts.md) separates increasing and decreasing frequency, numeric ties, first-appearance grouping and dynamic recency. Its independent choices are not consecutive algorithm stages. First-appearance grouping is not occurrence-level stable sorting.

Run the root Java 17 build, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.FrequencyOrderingDemo`. The [library](src/main/java/atlas/sorting/FrequencyOrdering.java) offers all six direction/tie combinations, quadratic reference, comparison measurements and bounded immutable trace. Input is unchanged and output arrays are defensive. Expected time is O(n+u log u), group workspace O(u), output O(n). Trace retains O(u) groups but construction has O(n+u) peak space.

Two clean builds pass 1,278 tests in 144 suites. Five new methods cover six contracts over 9,841 exhaustive ternary arrays, signed extremes, comparator laws, ownership, trace limits and 100,000 distinct values. Nine Java files, eight teaching documents and eight distinct diagrams are checked. Four complete-class fences match compiled sources. Earlier counts above are historical.

[Practice hints](problem-sets/frequency-order-practice.md) lead to [Easy 1636 increasing frequency](solutions/frequency-array-1636.md), [Medium 451 grouped text](solutions/frequency-text-451.md) and [Hard 895 dynamic frequency stack](solutions/frequency-stack-895.md). Three independently compiled native classes pass 36,000 seeded checks and seven official examples. The dynamic heap uses immutable occurrence levels and times, not a changing count-map comparator. No online acceptance is claimed.

For revision, derive the multiset invariant, freeze boundary and tuple order. Explain why reversing a whole result changes both ranking and ties. Distinguish contiguous groups from stable occurrences and retained trace space from peak construction space. Only 07.10 adds coverage. Rows 07.11 through 07.16 remain unfinished.


## Decide the first differing key

[Sort by Multiple Conditions](notes/11-sort-by-multiple-conditions.md) teaches Custom Comparator and Tie-Breaking. State each key and its direction before composing the rule. Compare the next key only when every earlier key ties. [Comparator laws](comparisons/lexicographic-order-contracts.md) explain safe signed comparisons, zero classes, null fields and fixed keys. [Stable ties](comparisons/stability-and-explicit-ties.md) separates stable sorting, explicit arrival indices and least-important-first stable passes.

The [worked ledger](worked-examples/multiple-key-decision-ledger.md) traces group, score and label decisions. Run `java -cp 07-sorting-algorithms/target/classes atlas.sorting.MultiKeyOrderingDemo` after the root Java 17 build. The [library](src/main/java/atlas/sorting/MultiKeyOrdering.java) returns copied, unmodifiable lists. It includes direct insertion, composed sorting, separate stable passes and bounded actual-decision measurement. With fixed numeric keys the composed sort is O(n log n); label comparisons add string-length work. Copies and sorting use O(n) workspace. Trace decisions are retained only for input lengths at most 32.

Two complete clean builds pass 1,283 tests in 145 suites, including five new JUnit methods, comparator laws, signed extremes, null labels, ownership and 100,000 rows. Three isolated native classes pass 24,000 seeded checks plus 6 official examples and 2 maximum cases. [Practice hints](problem-sets/multiple-conditions-practice.md) lead to [Easy 1337 row strength](solutions/multiple-conditions-1337.md), [Medium 937 log ordering](solutions/multiple-conditions-937.md) and [Hard 354 envelope reduction](solutions/multiple-conditions-354.md). No online acceptance is claimed.

For revision, explain why reversing a whole comparator changes every earlier direction. Distinguish stable ties from a value tie-breaker and comparator zero from record equality. Show why equal-width envelopes need descending heights before strict LIS. Only 07.11 adds coverage. Rows 07.12 through 07.16 remain unfinished; historical counts above describe their earlier checkpoints.


## Keep only the next possible values

[Sort Nearly Sorted Array](notes/12-sort-nearly-sorted-array.md) teaches the exact Min Heap mapping. A stated maximum displacement k makes the first k+1 un-emitted candidates sufficient. The [bounded-frontier proof](patterns/bounded-displacement-frontier.md) explains candidate completeness and safe read/write indices. [Promise checking](patterns/displacement-promise-checking.md) is separate general-sort work, never silently included in the small-k bound. The [frontier comparison](comparisons/displacement-versus-run-frontiers.md) separates displacement windows, stone simulation and one head per sorted run.

The [worked ledger](worked-examples/displacement-frontier-ledger.md) traces actual candidate snapshots and admitted values. Run `java -cp 07-sorting-algorithms/target/classes atlas.sorting.DisplacementHeapDemo` after the root Java17 build. The [library](src/main/java/atlas/sorting/DisplacementHeap.java) has copying and mutating APIs, a separate checker, two general comparison references and an immutable trace capped at48 values. For h=min(n,k+1), the fast method uses O(n log(h+1)) time and O(h) heap storage, including the linear k=0 case. Width clamps safely before k+1. The copy API adds O(n) result storage; trace snapshots have larger stated costs.

Two complete clean builds pass 1,288 tests in 146 suites, including five new methods, exhaustive duplicate arrays through length 8, full-int shuffles, ownership, false promises, trace limits and native bounds. Three isolated native classes pass 24,000 seeded checks, seven official examples and five boundary cases. [Practice hints](problem-sets/nearly-sorted-practice.md) lead to [Easy 1046 heap warm-up](solutions/nearly-1046.md), [direct Medium GFG](solutions/nearly-gfg.md) and [Hard 23 run heads](solutions/nearly-23.md). No online acceptance is claimed. List merging does not complete the next array-merging source row.

For revision, prove why the window has k+1 rather than k values. Explain why the read frontier protects unread input and why a tiny unseen value can break a false promise. Distinguish the optional checker and bounded trace costs from the fast method. Only 07.12 adds coverage; rows 07.13 through 07.16 remain unfinished. Historical counts above belong to earlier checkpoints.


## Merge only the next value from each sorted source

[Merge K Sorted Arrays](notes/13-merge-k-sorted-arrays.md) covers Min Heap and K-Way Merge, the exact source mappings. The [one-head guide](patterns/one-head-per-source.md) proves why hidden values cannot beat their own source head. The [cursor guide](patterns/k-way-merge-cursors.md) starts with a simple scan before replacing repeated head selection with a heap. [Heap versus balanced rounds](../comparisons/frontier-heap-vs-merge-rounds.md) compares separate algorithms, not consecutive phases. The [worked ledger](../worked-examples/merge-sources-ledger.md) tracks seven occurrences across ragged rows, duplicates and an empty source.

The checked [SortedSources library](src/main/java/atlas/sorting/SortedSources.java) returns fresh arrays and keeps inputs unchanged. It includes heap, scan, flattened-sort and balanced-round methods, deterministic origin records and immutable capped teaching traces. With k supplied rows, r nonempty rows and N values, checked heap merging takes O(k+N log(1+r)) time, O(r) frontier storage and O(N) output. Null or unsorted rows are rejected. Long length accumulation protects result indexing, not available machine memory. Run `java -cp 07-sorting-algorithms/target/classes atlas.sorting.SortedSourcesDemo` after the root Java17 build.

Two full clean single-reactor builds pass 1,297 tests in 148 suites with no failures, errors or skips. Nine new JUnit methods compare four array algorithms against an independent oracle, check trace frontiers and ownership, and exercise three native contracts. Three isolated native classes pass 24,000 seeded cases, eight official examples and eight boundary shapes. [Practice](problem-sets/multiway-practice.md) leads to [Easy 88 backward merge](../solutions/multiway-backward-88.md), [Medium 373 implicit pair rows](../solutions/multiway-pairs-373.md) and [Hard 23 copied list output](../solutions/multiway-list-copy-23.md). No online acceptance is claimed.

For revision, explain why only a winning source advances. Distinguish supplied k, active r and total N. Account for output memory and all-empty row inspection. Equal occurrences remain distinct, and Java heap iteration is not sorted output. Only 07.13 adds coverage; 07.14 through 07.16 remain unfinished. Historical checkpoint counts above stay attached to their earlier batches.


## Count strict pairs while merging sorted halves

[Count Inversions](notes/14-count-inversions.md) applies [merge-sort modification](patterns/strict-cross-inversion-batches.md). A smaller right head beats every unconsumed left occurrence. Add the remaining suffix length, then move that right value. Equal heads take the left value and add zero. Child counts and cross-half counts cover disjoint original pairs.

[The batch ledger](../worked-examples/inversion-batches-ledger.md) gives six inversions for [3, -1, 3, 2, -1]. Its records show working indices, not reconstructed original pair identities. [The comparison](../comparisons/inversions-vs-displacement.md) separates strict pairs, misplaced positions, adjacent swaps and arbitrary swaps. Insertion-sort successful shifts equal inversions; its total comparisons need not.

Run the root Java 17 build, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.InversionCounterDemo`. The [library](src/main/java/atlas/sorting/InversionCounter.java) provides quadratic counting, merge counting, an immutable sorted result and a bounded trace. Fast methods use long counts, O(n log(n+1)) time and O(n) auxiliary space without mutating input. Retaining sorted suffix evidence can take quadratic work and storage, so tracing rejects more than 48 values.

Two complete clean validations pass 1,302 tests in 149 suites each. Each validation uses three bounded reactor selections covering every module once, not one reactor process. [Five new JUnit methods](src/test/java/atlas/sorting/InversionCounterTest.java) cover exhaustive ternary arrays, seeded independent oracles, official examples, signed extremes, overflow-sized totals, trace ownership and large shapes. Eight teaching documents and eight distinct diagrams were inspected on desktop and phone. Earlier counts above are historical.

[Practice and increasing hints](problem-sets/inversion-practice.md) distinguish [Easy 1051 misplaced heights](solutions/inversion-height-1051.md), [Medium 775 nonlocal inversion existence](solutions/inversion-ideal-775.md) and [Hard 315 per-origin smaller counts](solutions/inversion-smaller-315.md). Three standalone native classes compile independently and pass 24,000 seeded oracle checks. Eight official examples and seven boundary shapes are covered separately by JUnit. No online acceptance is claimed.

For revision, prove the cross-batch addition, exclude ties and explain why recursive pair classes cannot overlap. Keep output identity separate from working slots. Only 07.14 adds source coverage here. Quickselect and Wave / Zigzag Sorting remain unfinished.


## Keep only the interval containing one rank

[Quickselect](notes/15-quickselect.md) separates [three-region partitioning](../patterns/three-region-rank-partition.md) from [one-active-interval selection](../patterns/one-active-rank-interval.md), matching Partitioning and Selection Algorithm in source 07.15. A copied pivot value gives a nonempty equal band. Keep the strict side containing the absolute ascending target, or return when the target lies in the band. A right swap does not advance the unknown pointer. Duplicate occurrences count as positions.

[The worked example](../worked-examples/quickselect-equal-band.md) follows left, equal and right decisions. [The comparison](../comparisons/rank-selection-sort-heap.md) treats sorting, streaming heaps and selection as alternatives, not stages. Run the root Java 17 build and then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.RankSelectionDemo`. The [library](src/main/java/atlas/sorting/RankSelection.java) has preserving and mutating randomized methods, exact-k smallest output, a separate groups-of-five worst-case linear method and immutable diagnostic snapshots capped at 48 values.

Uniform random pivots give expected O(n) work but quadratic worst-case time. A fixed seed makes runs reproducible, not protected from bad choices. The iterative method has constant auxiliary selection state; preserving input adds a linear clone. Recursive selection of the median prefix gives the deterministic method logarithmic stack space, with duplicate-safe non-strict discard counts. The retained full-snapshot diagnostic can take quadratic work and storage.

Two complete clean validations pass 1,309 tests in 150 suites each. Each uses three bounded reactor selections covering every module once, not one reactor process. Seven new JUnit methods cover all ranks, exact-k prefixes, partition and multiset invariants, immutable traces, seven official examples and large boundary shapes. Nine original teaching documents have nine distinct diagrams. Four complete Java fences match compiled sources. Earlier counts are historical.

[Practice and increasing hints](problem-sets/quickselect-practice.md) distinguish [215 raw rank](../solutions/quickselect-rank-215.md), [973 whole-point distance keys](../solutions/quickselect-points-973.md) and [347 frequency after counting](../solutions/quickselect-frequency-347.md). All three verified problems are Medium. No difficulty label is filled with an invented exercise. Three original native classes each passed 8,000 isolated checks. The earlier heap-based 215 class remains unchanged. No online acceptance is claimed.

For revision, derive n-k, prove equal-band progress, explain the unexamined incoming swap value and separate expected work from deterministic guarantees. State each API's ownership and storage costs. Only 07.15 adds source coverage here. Wave / Zigzag Sorting remains unfinished. Prior checkpoint counts and future-row statements above describe those earlier checkpoints, not current coverage.


## Repair adjacent order without sorting everything

[Wave / Zigzag Sorting](notes/16-wave-zigzag-sorting.md) maps to [Greedy Swapping](../patterns/greedy-neighbor-swapping.md) and [Local Ordering](../patterns/alternating-local-order.md), the exact source techniques. Write the neighboring inequalities first. Non-strict repair, strict duplicate-aware wiggle, sorted smallest lexicographic wave and fixed-rating candy allocation are different contracts.

[The prefix ledger](../worked-examples/wave-prefix-ledger.md) follows every repair. A swap lowers a previous valley or raises a previous peak, so the completed prefix stays correct. [The comparison](../comparisons/wave-contracts-and-local-repair.md) keeps alternative algorithms separate. The non-strict pass is O(n) time and O(1) state. The copying sorted baseline does more work but makes the rank construction easy to see.

Run the root Java 17 build, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.AlternatingOrderDemo`. The [library](src/main/java/atlas/sorting/AlternatingOrder.java) provides both non-strict orientations, sorted baseline, atomic strict reverse halves, median virtual partition, validators and owned immutable traces capped at 48 values. Strict failure preserves the input. Median selection is expected linear but worst quadratic, and its atomic working copy is linear space. Diagnostic whole-array snapshots have quadratic retained cost. Overflow-safe virtual indexing uses long before doubling.

Two complete clean validations pass 1,315 tests in 151 suites each. Each uses three bounded reactor selections covering all modules once, not one reactor process. Six new JUnit methods cover exhaustive duplicate feasibility, multiset preservation, both orientations, signed extremes, large shapes, virtual bijections, immutable replayed traces and eleven official examples. Eleven original teaching pages have eleven distinct diagrams. Six full Java fences match compiled sources; five native adapters change only package and class declarations. Five original standalone classes pass 40,000 isolated seeded checks in total. Earlier counts above belong to their own checkpoints.

[Practice and increasing hints](problem-sets/wave-practice.md) identify [Easy 922 parity placement](../solutions/wave-parity-922.md), [Medium GFG sorted smallest wave](../solutions/wave-gfg.md), [Medium 1968 distinct neighbor averages](../solutions/wave-average-1968.md), [Medium 324 strict duplicate-aware wiggle](../solutions/wave-strict-324.md) and [Hard 135 fixed-rating allocations](../solutions/wave-candy-135.md). Warmup and transfer roles are explicit. Current GFG permits duplicates and uses sortInWave(int[]); its equality-aware minimal-pair proof is checked separately. No online acceptance is claimed.

For revision, prove prefix preservation, explain why equality breaks a naive strict pass, derive the virtual order and distinguish total wrapper space from partition-loop state. Explain why candy cannot rearrange ratings. Only 07.16 adds source coverage here after all publication gates. All sixteen sorting rows then have individual reviewed teaching, but later chapters remain unfinished. Prior checkpoint counts and future-row statements above describe their earlier batches.
