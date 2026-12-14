# Two Pointers Technique

[Repository](../README.md) | Source coverage

I use two pointers when two positions can describe the work that remains. That alone does not give an algorithm. The useful part is the rule that makes one movement safe. This chapter begins with opposite ends, then follows the PDF into forward readers, pair searches, transformations and linked-list pointers.

## Before starting

Read [array indexing and mutation](../04-arrays/README.md), [loops](../01-programming-fundamentals/README.md), [time and space](../02-time-and-space-complexity/README.md) and [sorting](../07-sorting-algorithms/README.md). An index names a position, not a value. A saved value and a second pointer serve different purposes. For linked structures, a pointer refers to a node rather than an array offset; later sliding-pointer source rows remain planned.

## What the state means

In opposite-end work, left and right bound an unresolved interval. A symmetric swap makes two destinations final. A sorted pair comparison can eliminate every remaining partner for one endpoint. A container comparison can show that all nearer partners for a shorter wall are dominated. These are different invariants, even when the loop header looks the same.

A same-direction reader and writer instead separate inspected input from final output. A sliding window maintains a contiguous aggregate and needs a valid rule for removing its left boundary. Slow-fast linked-list pointers reason about relative progress. Pointer switching reasons about path lengths. Do not transfer one movement rule between these states without a proof.

The main terms are endpoint, unresolved region, invariant, retirement and termination measure. Retirement means that no required answer depends on processing that endpoint again. For the first lesson the gap decreases every iteration. Constant work per movement, plus a linear validation pass, gives linear time. Two indices do not make an inner rescan disappear.

## Source-order index

Only 09.01 through 09.20 have locally reviewed teaching and code in this checkpoint. Later rows are an honest index of the PDF, not links to unwritten notes. Practice applications do not complete those later rows. Earlier validation counts below belong to their named checkpoint.

- 09.01 [Opposite Direction Two Pointers](notes/01-opposite-direction-two-pointers.md) | Left-Right Convergence | Locally reviewed teaching and code.
- 09.02 [Same Direction Two Pointers](notes/02-same-direction-two-pointers.md) | Slow-Fast / Read-Write Pointers | Locally reviewed teaching and code.
- 09.03 [Pair Sum in Sorted Array](notes/03-pair-sum-in-sorted-array.md) | Left-Right Pointers | Locally reviewed teaching and code.
- 09.04 [Three Sum](notes/04-three-sum.md) | Sorting + Fixed Element + Two Pointers | Locally reviewed teaching and code.
- 09.05 [Four Sum](notes/05-four-sum.md) | Sorting + Two Fixed Elements + Two Pointers | Locally reviewed teaching and code.
- 09.06 [Remove Duplicates](notes/06-remove-duplicates.md) | Slow-Fast Pointers | Locally reviewed teaching and code.
- 09.07 [Move Zeroes](notes/07-move-zeroes.md) | Read-Write Pointers | Locally reviewed teaching and code.
- 09.08 [Reverse Array / String](notes/08-reverse-array-string.md) | Opposite-Direction Pointers | Locally reviewed teaching and code.
- 09.09 [Valid Palindrome](notes/09-valid-palindrome.md) | Two Pointers + Character Skipping | Locally reviewed teaching and code.
- 09.10 [Container With Most Water](notes/10-container-with-most-water.md) | Greedy Two Pointers | Locally reviewed teaching and code.
- 09.11 [Trapping Rain Water](notes/11-trapping-rain-water.md) | Two Pointers + Running Maximum | Locally reviewed teaching and code.
- 09.12 [Merge Two Sorted Arrays](notes/12-merge-two-sorted-arrays.md) | Merge Pointers | Locally reviewed teaching and code.
- 09.13 [Sorted Squares](notes/13-sorted-squares.md) | Compare Absolute Values from Both Ends | Locally reviewed teaching and code.
- 09.14 [Dutch National Flag](notes/14-dutch-national-flag.md) | Low-Mid-High Pointers | Locally reviewed teaching and code.
- 09.15 [Partition Array](notes/15-partition-array.md) | Two-Pointer Partitioning | Locally reviewed teaching and code.
- 09.16 [Linked List Cycle Detection](notes/16-linked-list-cycle-detection.md) | Floyd's Slow-Fast Pointers | Locally reviewed teaching and code.
- 09.17 [Find Middle of Linked List](notes/17-find-middle-of-linked-list.md) | Slow-Fast Pointers | Locally reviewed teaching and code.
- 09.18 [Find Intersection of Linked Lists](notes/18-find-intersection-of-linked-lists.md) | Pointer Switching | Locally reviewed teaching and code.
- 09.19 [Count Subarrays Under Valid Constraints](notes/19-count-subarrays-under-valid-constraints.md) | Sliding Two Pointers | Locally reviewed teaching and code.
- 09.20 [Pair Difference Problems](notes/20-pair-difference-problems.md) | Sorting + Two Pointers | Locally reviewed teaching and code.

## Start with the proof, then run it

The [opposite-direction lesson](notes/01-opposite-direction-two-pointers.md) derives reversal, exact integer palindrome checks, sorted-pair search and container area. It starts with direct-copy or all-pairs baselines before removing work. The [Left-Right Convergence pattern](patterns/left-right-convergence.md) names the preconditions and gives a separately compiled [sorted-pair template](templates/SortedPairConvergence.java). The [worked ledger](worked-examples/convergence-ledger.md) traces discarded candidates as well as actual output. The [comparison](comparisons/convergence-or-window.md) separates convergence, read-write pointers, windows and rainwater state.

[OppositeEnds.java](src/main/java/atlas/twopointers/OppositeEnds.java) contains the standalone core. [OppositeEndsDemo.java](src/main/java/atlas/twopointers/OppositeEndsDemo.java) runs concrete examples. [Core tests](src/test/java/atlas/twopointers/OppositeEndsTest.java) compare against independent baselines, cover all small value arrays, and check arithmetic, mutation and large inputs. [Practice tests](src/test/java/atlas/twopointers/adapters/convergence/ConvergencePracticeTest.java) use separate oracles for the judge adapters.

From the repository root, run:

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.OppositeEndsDemo
```

Java 17 and Maven are required. The ordinary judge classes under `judge/` compile separately because each uses the platform name `Solution`. The standalone template also compiles separately. Neither is pulled into the Maven source tree by accident.

## Diagrams and practice

Each of the eight teaching pages has a distinct [editable Mermaid source](diagrams/01-opposite-direction-two-pointers.mmd), inline Mermaid and a static image. Begin with the main lesson diagram, then compare the proof-specific diagrams linked from the pattern, ledger, comparison and three solutions. Separate boxes represent alternative uses, not stages that every algorithm must execute.

The [practice route](problem-sets/convergence-practice.md) has nine increasing hints and separate original explanations: Easy [344 Reverse String](solutions/reverse-344.md), Medium [11 Container With Most Water](solutions/container-11.md) and Hard [42 Trapping Rain Water](solutions/rain-42.md). Reversal settles destinations. Container search retires a dominated wall. Rainwater settles one contribution using a certified side maximum. Each native Java class passes 30000 independent local queries and both official examples. This is local validation, not an online acceptance or a personal solved claim.

## Learning order and mistakes

Read the main note, state each invariant without looking at code, then follow the pattern and ledger. Try the easy exercise before container area, and container area before rainwater. Revisit the comparison when similar loop shapes tempt you to reuse the wrong proof. Continue through the source index in order as those lessons are written.

Do not sort heights: original widths are part of the problem. Do not run sorted-pair movement on unsorted input. Do not move both pointers after a failed sum merely because reversal moves both. Widen arithmetic before multiplication or addition. Distinguish a returned array from in-place mutation, and char code units from Unicode grapheme clusters. Include validation and output in complexity claims.

The earlier [hashing chapter](../08-hashing/README.md) gives an alternative for unsorted complement queries and counted prefix states. The [sorting chapter](../07-sorting-algorithms/README.md) explains the cost and consequences of ordering. Related sliding-window and linked-list source rows remain on the full roadmap; mentioning them here does not claim their teaching is complete.

## Revision checklist

- Name exactly what the two pointers represent.
- Explain what becomes final or impossible after each movement.
- Give the data preconditions and an input where they fail.
- Show why the loop stops and count the work per step.
- State mutation, null, empty-input and overflow behavior.
- Trace actual values, then justify the movement without them.
- Compare reversal, pair existence, container maximum and rainwater sum.
- Check the source index before treating a later application as covered.


## Forward travel needs its own state

The [same-direction lesson](notes/02-same-direction-two-pointers.md) separates two meanings of forward travel. A reader and writer finalize an output prefix without touching unread input. Slow and fast cursors follow one successor and use relative progress to detect a cycle. Node IDs need not increase. Neither proof says that a sliding window remains valid.

Start with the [read-write pattern](patterns/read-write-commit.md). Repeated suffix deletion is an O(n squared) baseline. A separate output buffer is linear but allocates. Stable compaction scans once, writes no later than read, and returns a logical length. Sorted run capping compares with committed output, not with overwritten input history. Whole-run compression consumes a run before emitting a character and decimal digits. The nonexpansion bound protects unread input. The standalone [reader-writer template](templates/StableReadWrite.java) specializes stable integer removal and compiles separately.

The [slow-fast pattern](patterns/slow-fast-orbits.md) has a different model. There is one deterministic successor per state. A visited boolean table is the simple baseline. Floyd moves once and twice, compares after movement, then resets one cursor to recover the entry. The [orbit template](templates/OrbitSlowFast.java) assumes prevalidated IDs. Our core validates the whole successor table, including unreachable entries, so its total time is O(n), even when the reachable orbit is short. Both methods leave successors unchanged. This is a mapped technique introduction, not completion of the later linked-list cycle lesson.

Follow the [state ledger](worked-examples/forward-state-ledger.md) for retained prefixes, run boundaries and exact meeting/recovery pairs. The [state comparison](comparisons/forward-state-contracts.md) distinguishes scratch space, a candidate window, one successor orbit and two independent readers. Expanding an encoding in place may overwrite unread input. A window cannot discard a character just because right advanced. A repeated payload does not prove a repeated node.

[ForwardPointers](src/main/java/atlas/twopointers/ForwardPointers.java) and its [demo](src/main/java/atlas/twopointers/ForwardPointersDemo.java) contain the core and real local outputs. The core rejects null, checks sortedness and allowance before any run-cap mutation, permits empty inputs, and leaves returned array tails unspecified. Compression uses UTF-16 code units, not graphemes. Integer payloads are compared directly without subtraction. Filtering and compression take O(n) time and O(1) auxiliary space. Detached-copy filtering allocates O(n). Validated Floyd uses O(1) auxiliary space; the visited-table baseline uses O(n).

Run from the repository root.

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.ForwardPointersDemo
```

The [forward practice route](problem-sets/forward-practice.md) gives nine increasing hints and separate original solutions for Easy [27 Remove Element](solutions/remove-27.md), Medium [443 String Compression](solutions/compress-443.md) and Hard [76 Minimum Window Substring](solutions/window-76.md). The first commits retained values, the second emits a fully consumed run, and the third tracks required character multiplicities. In 76, record a valid candidate before removing left, then keep shrinking only while it remains valid. That exercise is a contrast with compaction, not another completed source row. The fixed 128-cell table follows the official English-letter domain. The returned substring costs O(L) output storage.

Two complete clean Java 17 validations pass 1444 tests in 189 suites with no failures, errors or skips. Core tests enumerate short arrays, compression strings and every successor table through five nodes with every head. They also cover full-int values, digit boundaries, invalid contracts, unchanged successors, and 200000-element inputs. Each of the three native classes passes 30000 independent local queries and all eight official examples across the set. Both standalone templates pass 30000 queries each. These are local checks, not online verdicts. The nine new teaching pages have distinct editable diagrams and static images. Only two of this chapter's twenty source rows are locally reviewed. Publication, backup, exact-head CI and actual GitHub rendering remain separate gates.

Before moving on, explain why write<=read needs unchanged unread input, why counts must be emitted as separate decimal characters, why the initial slow==fast is not cycle evidence, and why minimum-window validity is occurrence-based rather than set membership. Trace a new input without looking at code. Then check the source-order index for the next lesson.


## Pair sums need an output contract

The [pair-sum lesson](notes/03-pair-sum-in-sorted-array.md) begins with all-pairs enumeration. The checked endpoint walk finds any witness. A per-first-index lower bound finds the smallest first index, then the smallest second index. Those are different promises. Neither method sorts the input or changes it. Both check the entire array before returning, including before an early match.

The [Left-Right Pointers pattern](patterns/sorted-pair-boundaries.md) derives strict-boundary counting. If the smallest unresolved value plus the largest partner is below target, every partner in between qualifies. Charge that row once and advance left. Otherwise retire right. The separately compiled [template](templates/SortedPairBoundary.java) implements that rule. The [output comparison](comparisons/sorted-pair-output-contracts.md) separates a witness, index multiplicity, unique value pairs and disjoint pairs. The [domain comparison](comparisons/one-array-versus-cross-list-pairs.md) explains why one array uses a triangular candidate domain, while two independent lists use a rectangle.

[SortedPairQueries](src/main/java/atlas/twopointers/SortedPairQueries.java) reuses the earlier endpoint implementation without changing it. It adds a lexicographic witness, strict counts and inclusive sum ranges. Inclusive counts subtract a strict lower boundary from an inclusive upper boundary, without computing lower minus one. Arithmetic widens before addition and the count is long. Null, unsorted arrays and reversed intervals are checked. Empty and singleton arrays have no pair. The [worked ledger](worked-examples/sorted-pair-boundary-ledger.md) traces rejected endpoints and exact multiplicities. Its output comes from the compiled [demo](src/main/java/atlas/twopointers/SortedPairQueriesDemo.java).

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.SortedPairQueriesDemo
```

The [practice route](problem-sets/sorted-pair-practice.md) has nine increasing hints. Easy [2824 Count Pairs Whose Sum is Less than Target](solutions/count-below-2824.md) sorts a copy because only the count matters. Medium [167 Two Sum II](solutions/sorted-two-sum-167.md) preserves the sorted input positions and returns one-based indices. Hard [1755 Closest Subsequence Sum](solutions/closest-subsequence-1755.md) first enumerates two lists of half-subset sums, then minimizes error across their rectangular product. Its scan is linear in the generated lists, not in original n. Empty half-subsets remain legal choices. Record the current error before retiring a row or column. Reusing left<right across these separate arrays would discard legal candidates.

Two complete clean Java 17 validations pass 1452 tests in 191 suites with no failures, errors or skips. Eight new test methods cover exhaustive five-value arrays through length seven, full-int arrays, arbitrary long targets, invalid inputs, unchanged inputs, 200000 equal values and a 19999900000 pair count. Each native practice class passes 30000 independent local queries and all eight official examples across the set. Hard practice uses a full-subset oracle on short inputs and forty-element extreme cases. The standalone template passes 30000 queries and the long-multiplicity case. These are local checks, not online verdicts. Nine original pages have distinct editable diagrams and static images. Only three of this chapter's twenty source rows are locally reviewed. Publication, independent backup, exact-head CI and actual GitHub rendering remain separate gates.

Before continuing, explain which output allows immediate return, why duplicate occurrences still count separately, why a strict boundary rejects equality, and why two lists need separate index bounds. State what sorting would destroy before choosing it. The next source row is Three Sum. Its teaching is still unfinished.


## Fix an anchor without losing the answer contract

The [Three Sum lesson](notes/04-three-sum.md) derives the source mapping Sorting + Fixed Element + Two Pointers. Earlier [Arrays Three Sum](../04-arrays/notes/16-three-sum.md) teaching, unique-value code and closest-sum solutions stay unchanged. This row develops fixed-anchor ownership and occurrence counting rather than duplicating that earlier note. A suffix scan resets for every anchor. Strict comparisons retire impossible rows or columns; equality must follow the requested output identity.

Read the [fixed-anchor counting pattern](patterns/fixed-anchor-counting.md), then the [count ledger](worked-examples/fixed-anchor-count-ledger.md). A strict-below boundary credits right-left partners at once. Exact occurrence equality credits unequal endpoint-run products or choose(width,2) for an all-equal suffix. Equal anchors must remain for occurrence counts. The [output comparison](comparisons/triple-output-and-duplicate-rules.md) keeps unique values, occurrence counts, existence, witnesses and closest sums separate. The [constraint comparison](comparisons/fixed-anchor-versus-cardinality-state.md) explains why equal-cardinality partition needs count buckets before its pair search.

[FixedAnchorTriples](src/main/java/atlas/twopointers/FixedAnchorTriples.java) returns exact BigInteger counts. It clones and sorts input, widens three-int sums before adding, compares directly with arbitrary long targets and computes inclusive intervals without lower-1. Local run products fit long, but the full choose(n,3) count may not. Pointer work is O(n squared), plus copy/sort and exact-count arithmetic. Live storage includes the copied array, sorting workspace and count bits. It is not an in-place constant-space library.

Run the [demo](src/main/java/atlas/twopointers/FixedAnchorTriplesDemo.java) after building with Java17:

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.FixedAnchorTriplesDemo
```

The [practice route](problem-sets/fixed-anchor-triples-practice.md) links existing Medium15/16 unchanged and adds three original native solutions with nine progressive hints. Easy [2367 arithmetic triplets](solutions/arithmetic-2367.md) uses strictly increasing target cursors. Medium [923 multiplicity](solutions/multiplicity-923.md) counts occurrence runs modulo its requested constant. Hard [2035 partition](solutions/partition-2035.md) is an explicit meet-in-the-middle transfer: generate subset sums grouped by selected count, pair complementary counts and search closest cross-list sums. It is not classified as a Three Sum problem and does not close later source entries.

Two clean Java17 validations each pass 1462 tests in 193 suites across all 35 modules, using five bounded nonoverlapping selections. Ten new JUnit methods cover exhaustive small triples, full-int data, arbitrary long targets, duplicate runs, input preservation, independent cardinality masks and numeric boundaries. The core standalone checks pass 69200 queries; new native classes pass 30000,30000 and12000 independent queries respectively, plus all eight official examples. These are local results, not online acceptance. All nine new teaching pages have distinct editable Mermaid and static diagrams.

For revision, prove why every triple has one anchor owner, why equal anchors cannot be skipped when counting positions, why exact equality cannot credit an entire arbitrary row, and why the suffix resets for the next anchor. Explain why sorting preserves a total occurrence count but loses original-index offsets. Compare the Easy target cursor promise with the Hard selected-count state before reusing a movement rule.

Only 09.01 through 09.04 have local teaching review. Four Sum and all later source rows remain planned. This batch remains in progress until code review, teaching pixels, source reconciliation, preservation, final audits and regressions, private publication, independent full-history backup, exact-head CI and actual GitHub rendering meet their separate gates. Local checks do not replace remote validation or rendering.


## Two anchors still need an answer contract

The [Four Sum lesson](notes/05-four-sum.md) follows Sorting + Two Fixed Elements + Two Pointers. Existing [Arrays Four Sum](../04-arrays/notes/17-four-sum.md), unique-value 18 and independent-role 454 implementations remain unchanged. This row develops occurrence ownership, exact counts and threshold credits rather than treating a repeated note as new teaching. Five zeros have one unique value answer and five occurrence selections. The new count implementation keeps equal anchor positions.

Start with the [two-anchor boundary pattern](patterns/two-anchor-occurrence-boundaries.md) and its separately compiled [template](templates/TwoAnchorBoundary.java). With two anchors fixed, a strict qualifying sum credits every remaining partner for the current left position. Equality instead needs unequal endpoint-run products or choose(width,2) for an equal suffix. The [owner ledger](worked-examples/two-anchor-owner-ledger.md) traces exact equality, threshold rows and temporal pair frequencies on actual values. The [scan-versus-map comparison](comparisons/two-anchor-scan-versus-pair-prefix.md) separates cubic pointer work from expected quadratic prefix-map work and its quadratic space bound. The [output comparison](comparisons/quadruple-output-and-order.md) distinguishes unique values, occurrence subsets, independent roles and original-order constraints.

[TwoAnchorQuadruples](src/main/java/atlas/twopointers/TwoAnchorQuadruples.java) compares a quartic original-index baseline, a sorted two-anchor equality scan, temporal pair-prefix equality, strict counts and inclusive sum intervals. Complete four-int sums fit long after widening the first operand. Final selection counts use BigInteger. Inclusive intervals subtract <lower from <=upper, never lower-1. Copy/sort workspace and count-bit arithmetic are included in costs. The input stays unchanged. The sorted methods reject null, accept empty and short arrays as zero and reject reversed sum intervals. The prefix method checks the entire possible four-int sum range before complement subtraction.

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.TwoAnchorQuadruplesDemo
```

The [practice route](problem-sets/two-anchor-quadruples-practice.md) has nine progressive hints. Medium 18 directly exercises the source pattern through the existing original guide. Easy [1995 special quadruplets](solutions/special-1995.md) retains suffix-difference frequencies because sorting changes original-order validity. Hard [2552 increasing quadruplets](solutions/increasing-2552.md) retains waiting triple states, then closes them with a later value. It is an explicit order-sensitive contrast, not a Four Sum classification or completion of a later DP source row. Medium 454 remains an independent-role comparison.

Two complete clean Java 17 validations each pass 1471 tests in 195 suites across 35 modules, using five bounded nonoverlapping selections per validation. Nine new JUnit methods cover the new library and two native transfers. Independent core checks pass 713602 original-index four-loop query sets; the standalone template passes 30000. The new 1995 and 2552 native classes pass 30000 and 76224 independent cases respectively, plus all five official examples across the pair. The Hard checks include every permutation of lengths 4..8 and a 4000-element block permutation with exact long result 1000000000000. These are local results, not online verdicts or personal solved claims. Eight original teaching pages have distinct editable Mermaid and static diagrams.

Before continuing, prove one anchor-owner selection, an unequal run product, an equal-suffix choose count and a strict whole-row credit. Explain why prefix pairs are always earlier than third, why output identity changes duplicate handling, and why original-order inequalities forbid sorting. Only 09.01 through 09.05 have local teaching review. Remove Duplicates and later source rows stay planned. Final registration, preservation, regressions, private publication, independent backup, exact-head CI and actual GitHub rendering remain separate gates.


## Retain representatives or reject whole runs

The [Remove Duplicates lesson](notes/06-remove-duplicates.md) gives source 09.06 its own run-selection proof. Keeping one/two copies and keeping only original singleton runs are different contracts. Earlier Arrays duplicate-removal and same-direction implementations remain unchanged. The new [slow-fast run-frontier pattern](patterns/slow-fast-run-frontiers.md) waits for run closure before committing a singleton. It includes a separately compiled [standalone template](templates/SortedRunFrontier.java).

Read the [run ledger](worked-examples/run-retention-ledger.md), then compare [quota, singleton and window state](comparisons/run-quota-versus-singleton-selection.md). Only consumed [write,read) is scratch; unread [read,n) must remain intact. The writer returns a logical prefix length, never a smaller physical array. Repeated suffix shifting is a correct quadratic baseline when the arriving slot is rechecked. The checked linear methods validate sortedness before any write, permit empty input, reject negative allowance and compare full-int payloads without sentinels.

[RunDeduplication](src/main/java/atlas/twopointers/RunDeduplication.java), its [demo](src/main/java/atlas/twopointers/RunDeduplicationDemo.java) and [core tests](src/test/java/atlas/twopointers/RunDeduplicationTest.java) keep implementation and teaching connected. From the root, run Java 17 and Maven.

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.RunDeduplicationDemo
```

The [practice route](problem-sets/run-deduplication-practice.md) reuses direct Easy 26 and Medium 80 solutions unchanged, adds original native [Easy 83](solutions/keep-one-83.md) and [Medium 82](solutions/singletons-82.md) linked-node transfers, and labels existing Hard 76 as a frequency-window contrast. Each native list solution passes 36195 independent frequency/object-identity cases, including 30000 official-domain random lists and long stress extensions. The core passes 36188 frequency-oracle cases plus 200000-element fixtures. These are local checks, not online verdicts. Seven original teaching pages have distinct editable diagrams and static images. Full-project validations, source registration, preservation, publication, backup, exact-head CI and actual GitHub rendering remain separate gates until recorded.

Before moving on, explain why quota can accept early while original-singleton selection must wait. Trace a rejected head run and a retained final singleton. State exactly which output nodes survive by identity, and why read/write compaction is not Floyd or a minimum-window algorithm. The next source row is Move Zeroes and is still unfinished here.


## Restore the whole zero suffix

The [Move Zeroes lesson](notes/07-move-zeroes.md) gives source 09.07 its own full-output contract. Every nonzero occurrence stays in original order, and every remaining slot must be zero. Returning only a valid prefix is not enough. Existing Arrays 04.07, same-direction 09.02 and deduplication 09.06 teaching and implementations remain unchanged.

Read the [write ledger](worked-examples/zero-restoration-write-ledger.md), then compare [zero restoration and stable partition](comparisons/zero-restoration-versus-stable-partition.md). A correct adjacent-shift baseline can take quadratic time. Plain overwrite plus fill makes exactly n array assignments. Guarded zero-gap swaps make two assignments for each displaced nonzero, so they are not always cheaper. On [0,7,7,7,7], these methods make 5 and 8 assignments. Changed-slot writes make 2, exactly the initial/final Hamming distance. This counts assignments, not machine operations or measured runtime.

The [read-write restoration pattern](../patterns/read-write-restoration.md) includes a complete [standalone template](../patterns/templates/ReadWriteRestoration.java). [ZeroRestoration](src/main/java/atlas/twopointers/ZeroRestoration.java), its [demo](src/main/java/atlas/twopointers/ZeroRestorationDemo.java) and [tests](src/test/java/atlas/twopointers/ZeroRestorationTest.java) connect the proof to running Java. Whole-array library methods accept empty and full-int arrays, reject null, mutate only when documented, and keep fresh-copy ownership explicit.

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.ZeroRestorationDemo
```

The [practice route](problem-sets/zero-restoration-practice.md) reuses Easy 283 and Easy 2460 unchanged. Original native [Easy 1089](solutions/duplicate-zero-1089.md) reads backward because one zero emits twice. Original native [Medium 2161](solutions/stable-pivot-scatter-2161.md) uses a permitted fresh output buffer to preserve both ordered groups. Existing Hard 41 is a cyclic-placement contrast, not a compaction exercise. Each transfer has a separate contract, trace and proof.

Two complete clean Java 17 validations pass 1492 tests in 201 suites across all 35 modules. Independent core checks cover 379529 arrays, exact write counters, idempotence and the template. Native 1089 passes 118576 official-domain cases; native 2161 passes 115506. These are local checks, not online judge verdicts. Seven original pages have distinct editable and static diagrams. Source registration, preservation, publication, backup, exact-head CI and actual GitHub rendering remain separate gates until recorded.

Before moving on, state the full tail contract and allowed storage. Explain why unread input is never scratch, why a known zero can be recreated but a rejected record cannot, and why a reverse writer solves expansion rather than forward compaction. Later partition rows remain unfinished.


## Choose mirror destinations before moving endpoints

The [Reverse Array / String lesson](notes/08-reverse-array-string.md) gives source 09.08 its own pattern-selection review. Fixed mirror destinations justify moving both endpoints after a swap. Sorted-pair elimination uses a different inequality proof. Earlier Arrays 04.05, Strings 05.02 and two-pointer 09.01 teaching/code remain unchanged. Later palindrome and other source rows remain separate work.

Read the [opposite-direction placement guide](../patterns/opposite-direction-placement.md), [block and word ledger](worked-examples/reversal-block-and-word-ledger.md), then [placement versus elimination](comparisons/reversal-placement-versus-elimination.md). The new [ReversalSelection](src/main/java/atlas/twopointers/ReversalSelection.java) compares fresh int output with caller-array mutation, clamps alternating selected/skipped blocks without computing an overflowing stride, and separates literal-space word normalization from raw UTF-16 reversal. A Java String wrapper still allocates its working array and output.

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.ReversalSelectionDemo
```

The compiled demo preserves original [9,2,7,4,5] for a copy, then mutates the original to [7,2,9,4,5] for reverse-three/skip-three. It prints bacdfeg for abcdefg,k2 and dcba for generalized huge k. The word buffer returns meaningful prefix blue red with length 8. Its stale suffix is deliberately not returned.

The [practice route](problem-sets/reversal-selection-practice.md) keeps Easy 344 unchanged, adds original native [Easy 541](solutions/block-reversal-541.md) selected blocks and [Medium 151](solutions/word-order-151.md) normalized word order. Nine hints separate ownership, short tails and source-before-compaction safety. Current official statements, Java starters, IDs, difficulties and all examples were checked. Local native tests are not online judge verdicts.

Two complete clean Java 17 validations pass 1503 tests in 203 suites across all 35 modules. Independent core checks pass 158736 block cases, 19849 word cases and 401041 bounded ranges, including random/full-int/arbitrary-UTF-16 and long fixtures. Both new native classes pass 30000 official-domain random cases each and all five official examples. Seven original teaching pages and diagrams, eight Java files and eleven new JUnit methods are reviewed locally. Source registration, preservation audits, publication, backup, exact-head CI and actual GitHub rendering remain separate gates until recorded.

Before continuing, explain why both endpoints move for placement but not automatically for elimination. Count String allocation separately from scalar swap state. State the literal-space word contract and prove the output writer cannot overtake an unread source word.


## Choose retained positions before comparing values

The [Valid Palindrome lesson](notes/09-valid-palindrome.md) starts by defining the logical sequence. Its printable-ASCII contract retains letters and digits, folds ASCII capitals and ignores only excluded punctuation or spaces. This is not permission to delete a retained mismatch. Existing earlier string solutions stay unchanged and are not counted again.

The [filtered-mirror pattern](../patterns/filtered-mirror-frontiers.md) treats physical positions and logical mirror partners separately. At each pass, use the first matching rule: stop if fewer than two positions remain, skip an excluded left endpoint, skip an excluded right endpoint, return a retained mismatch, or retire an equal folded pair. Each skip restarts the pass. The [standalone boolean template](../patterns/templates/FilteredMirrorScan.java) includes validation and helpers. It compiles separately from the Maven sources.

[FilteredMirrors](src/main/java/atlas/twopointers/FilteredMirrors.java) offers a buffered retained-index baseline and a constant-workspace skipping scan. Both return the same first outer unequal pair in original coordinates. For the eleven-position input ` .A,b:C,a! `, retained positions are 2,4,6,8 and the mismatch is 4,6. The [worked ledger](worked-examples/filtered-mirror-and-splice-ledger.md) accounts for the excluded positions as well as the comparisons. No mismatch means success, including empty or all-punctuation inputs. Null and non-printable-ASCII input reject before any answer. The full validation pass makes the checked method Theta(n), even if comparison fails at once. The buffered baseline uses an n-slot array; skipping uses constant working state.

The [contract comparison](comparisons/filtering-edits-and-splice-boundaries.md) separates exact equality, fixed filtering, an edit budget and one cross-source cut. Sorting or counting frequencies loses the input order. Unicode character classification, locale case mapping and grapheme normalization are different policies, not automatic improvements to an ASCII contract. Java char offsets are UTF-16 positions, not user-perceived characters.

[PalindromeSplice](src/main/java/atlas/twopointers/PalindromeSplice.java) tests one same-index cut of equal-length raw UTF-16 strings. Its quadratic baseline compares every virtual join without allocating it. The linear method matches a cross-source outer shell, then certifies one whole remaining middle in either source. It returns a valid orientation and cut, not necessarily the earliest cut. For ulacfd/jizalu, cut 3 forms ula plus alu. Checking both orientations matters. Neither source is mutated. The [separate 1616 explanation](solutions/split-palindrome-1616.md) proves why the middle cannot freely alternate sources.

The [practice route](problem-sets/filtered-mirrors-practice.md) has increasing hints and separate solutions. Existing Easy 125, Easy 680 and Hard 214 are linked at their earlier explanations without changing or recounting them. New Easy [2108](solutions/first-palindrome-2108.md) returns the first exact-palindrome word in array order. New Medium [1616](solutions/split-palindrome-1616.md) transfers the frontier idea to a same-cut composition. The official statements, constraints and Java starters were read. Independent local tests are not an online accepted verdict or a personal solved claim.

Run the actual example from the repository root.

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.FilteredMirrorsDemo
```

The [core tests](src/test/java/atlas/twopointers/FilteredMirrorsTest.java) compare physical mismatch witnesses and reconstruct actual splice outputs. They cover exhaustive small alphabets, every printable pair, invalid suffixes, arbitrary UTF-16 splice units and long inputs. The [adapter tests](src/test/java/atlas/twopointers/FilteredMirrorAdaptersTest.java) check official examples, array order, reference identity, unchanged input and independent joined-string oracles. Ordinary `Solution` classes under `judge/first-2108` and `judge/splice-1616` compile separately. The two complete Java 17 repository validations pass 1513 tests in 205 suites across 35 modules, with no failures, errors or skipped tests. Each validation uses five bounded disjoint reactor selections, not one Maven process.

For revision, explain why passing punctuation is not spending a deletion, why physical mismatch coordinates differ from logical retained positions, and why a fixed predicate must be settled before moving a pointer. Then justify one whole-source middle after a failed cross-source pair. This row adds its own teaching and review only. The next source row 09.10 Container With Most Water remains unfinished despite the earlier container transfer example.


## Retire an endpoint family after recording its bound

The [Container With Most Water lesson](notes/10-container-with-most-water.md) starts with the actual score. Width times the shorter wall is one rectangle. Interior walls do not subtract from it, and its area is not a sum of trapped rainwater. Heights stay in their original positions. Sorting them or choosing the two tallest walls loses the width that the objective needs.

The [endpoint-family pattern](patterns/endpoint-family-dominance.md) explains the safe retirement. Record the widest surviving pair first. If the left wall is no taller, every nearer partner of that wall has less width and no larger usable height. Its pair family is bounded by an already measured candidate. The saved best bounds every excluded pair throughout the scan. The candidate can fall on the next step without breaking that invariant.

[ContainerDominance](src/main/java/atlas/twopointers/ContainerDominance.java) provides quadratic enumeration, one-step shorter-end convergence and dominated-run skipping. Each has a unit-spacing method and a separately labelled ordered-coordinate extension. Run skipping removes boundary walls no higher than the recorded cap. On the standard example, both scans find area 49 between indices 1 and 8, while one-step convergence measures eight pairs and run skipping measures three. The [family ledger](worked-examples/container-family-ledger.md) accounts for the pairs removed by each move.

The [witness and coordinate ledger](worked-examples/container-ties-and-coordinates.md) separates the maximum area from which tied pair is returned. Every method keeps its first measured optimum. All-zero inputs can therefore return different valid witnesses. No method promises all optima or the lexicographically first pair. Empty and singleton library inputs return zero and indices (-1,-1). Null arrays, negative heights, mismatched coordinate lengths and non-increasing coordinates reject. Inputs remain unchanged.

The coordinate extension uses actual physical distance, not index distance. For positions [0,1,100] and heights [10,10,1], the physical maximum is 100 while the unit-spaced maximum is 10. Widen before coordinate subtraction and multiplication. The largest ordered-int width times the largest nonnegative int height is 9223372030412324865, which fits long. This derived extension does not claim that LeetCode 11 accepts physical coordinates or arbitrary long coordinates.

The [objective comparison](comparisons/container-score-contracts.md) keeps stock profit, container area, rainwater and sorted pair sum separate. Each needs its own score and movement certificate. The [practice route](problem-sets/container-dominance-practice.md) uses verified Easy 121, Medium 11 and Hard 42, nine increasing hints and separate earlier original solutions. Those existing solutions remain unchanged and are not counted again. The later rainwater source row is still unfinished.

The complete [standalone template](templates/EndpointFamilyTemplate.java) uses unit-spaced nonnegative int heights and constant working state. It compiles separately from the Maven sources. The complete library implementation is also embedded in the main note and matches the compiled source.

Run the actual example from the repository root.

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.ContainerDominanceDemo
```

The [tests](src/test/java/atlas/twopointers/ContainerDominanceTest.java) check exhaustive small height arrays, independent witnesses, nonuniform coordinates, invalid inputs, ties, exact work counts, full-int geometry and large plateaus. An independent oracle also checks the standalone template. Both complete clean Java 17 repository validations pass 1519 tests in 206 suites across 35 modules, with no failures, errors or skips. Each validation uses five bounded disjoint reactor selections, not one Maven process.

For revision, derive the inequality before moving a pointer. Explain why a taller interior wall cannot rescue the retired short endpoint. Give a counterexample to moving the taller wall. Distinguish saved best from the last candidate. Then show why zero-height ties need a non-strict bound. Only this source row adds new local teaching. The next row, 09.11 Trapping Rain Water, remains unfinished.


## Settle one rainwater column from certified running bounds

The [Trapping Rain Water lesson](notes/11-trapping-rain-water.md) derives the inclusive per-column formula before removing repeated scans. The [certified-column pattern](patterns/certified-rain-columns.md) defines exactly when both endpoint maxima are updated, why the opposite wall is sufficient and why each contribution becomes final. Its separately compiled [standalone template](templates/CertifiedRainColumns.java) returns long for nonnegative int terrain and preserves input.

The [worked ledger](worked-examples/running-rainwater-ledger.md) follows both official rain profiles, including every update, movement and contribution. The [comparison](comparisons/rainwater-boundaries-and-objectives.md) distinguishes a water-depth sum from maximum container area, prefix/suffix arrays, peak split and the earlier layer stack. These are alternative methods, not consecutive stages. The [practice route](problem-sets/running-rainwater-practice.md) has increasing hints for existing Easy 1299, Medium 739 and Hard 42 solutions. Its [transfer explanation](explanations/running-rainwater-transfer.md) separates strict suffix replacement, first-warmer distance and inclusive water bounds. Existing native solutions and earlier Arrays 04.23 material remain unchanged.

[RunningRainWater](src/main/java/atlas/twopointers/RunningRainWater.java) provides a direct rescan baseline, prefix/suffix arrays, inclusive running-bound total, detached depths and an independently derived split-at-global-peak alternative. The [demo](src/main/java/atlas/twopointers/RunningRainWaterDemo.java) prints actual counters and the six-column trace. [Tests](src/test/java/atlas/twopointers/RunningRainWaterTest.java) compare all variants with independent per-column scans, check no mutation, output detachment, symmetry, translation, official cases, full-int totals and large linear walks. Scalar pointer and peak methods take linear time with constant auxiliary state; profile output needs linear returned storage. Empty terrain is allowed locally, null and negative values reject, and totals use long. Counters exclude the common validation scan.

Run `mvn -pl 09-two-pointers-technique -am clean verify`, then `java -cp 09-two-pointers-technique/target/classes atlas.twopointers.RunningRainWaterDemo`. Compile the standalone template separately. Explain the loop's state timing before comparing it with the earlier move-then-update native 42 variant. The two methods are valid under different invariants. Later 09.12 and following source rows remain planned; this checkpoint is not project completion or an online verdict.

Earlier counts and statements about unfinished rows above belong to their named checkpoints. The source-order index and this appendix give the current local state.


## Merge pointers, source row 09.12

The [merge-frontier lesson](notes/12-merge-two-sorted-arrays.md) proves head finality, stable equality and tail draining. The [ownership guide](patterns/merge-pointer-ownership.md) separates fresh output from supplied spare-tail storage and proves the write gap. The [compiled ledger](worked-examples/merge-frontier-ledger.md) traces actual values and work counts. The [comparison](comparisons/merge-frontiers-versus-other-pointers.md) separates full merge, sets, interval expiration and path rendezvous.

[MergeFrontiers](src/main/java/atlas/twopointers/MergeFrontiers.java) includes a correct shifting baseline, checked fresh and backward merge, and tagged identity tests. The independent [standalone template](native/merge-pointers-template/StableMergePointers.java) trusts sorted inputs. The [demo](src/main/java/atlas/twopointers/MergeFrontierDemo.java), [core tests](src/test/java/atlas/twopointers/MergeFrontiersTest.java) and [application tests](src/test/java/atlas/twopointers/MergeFrontierPracticeTest.java) run with Java 17 and JUnit 5.

The [practice route](problem-sets/merge-frontier-practice.md) has increasing hints for Easy 88, Medium 986 and Hard 1537. Earlier [88 teaching](../solutions/merge-sorted-array-backward-88.md) stays unchanged. New separate explanations prove [interval expiration](solutions/interval-overlap-986.md) and [common-value path joins](solutions/rendezvous-score-1537.md), each with exact native Java. Every new page has its own editable Mermaid and PNG/SVG. This local review covers only 09.12. Later source rows remain planned. Actual GitHub rendering and online verdicts are not claimed.


## Magnitude checkpoint

The [sorted-squares lesson](notes/13-sorted-squares.md) explains why the largest remaining square belongs at an endpoint and why the output fills backwards. The [pattern and standalone template](patterns/endpoint-magnitude-order.md), [worked ledger](worked-examples/magnitude-ledger.md), [comparison](comparisons/magnitude-or-count.md) and [practice](problem-sets/magnitude-practice.md) separate emission, elimination and pair counting. Seven later source rows remain planned. This local review covers only 09.13. Actual GitHub rendering and online verdicts are not claimed.

[MagnitudeFrontiers.java](src/main/java/atlas/twopointers/MagnitudeFrontiers.java) contains endpoint squares, split merge, the square-sort baseline and closest-value trimming. [PairDistanceRanks.java](src/main/java/atlas/twopointers/PairDistanceRanks.java) counts sorted pair windows inside answer search. Both preserve input. [Tests](src/test/java/atlas/twopointers/MagnitudeFrontiersTest.java), [pair-rank tests](src/test/java/atlas/twopointers/PairDistanceRanksTest.java) and the [demo](src/main/java/atlas/twopointers/MagnitudeFrontiersDemo.java) cover the separate contracts. Existing Easy 977 native code remains unchanged. New native 658 and 719 classes compile separately and exact adapters run in Maven.

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.MagnitudeFrontiersDemo
```

Two complete clean Java 17 validations each passed 1540 tests in 211 suites across 35 modules, with no failures, errors or skips. Each validation used five bounded clean reactor selections with every module once. These are local results, not online judge verdicts, GitHub rendering or exact-head CI. Auth/push and backup-transfer holds are separate from teaching quality.


## Four regions, one unknown occurrence

The [Dutch National Flag lesson](notes/14-dutch-national-flag.md) separates the three output classes from four working regions. The [range pattern](patterns/range-four-region-classification.md) proves why a low swap may advance mid, while a high swap must inspect its replacement again. Every branch removes one unknown occurrence, even when a physical index is inspected twice. The [worked ledger](worked-examples/flag-unknown-ledger.md) traces the actual selected range, absolute equal bounds and operation counters.

The [contract comparison](comparisons/three-class-order-and-stability.md) separates counting, adjacent insertion, unstable permutation and fresh stable scatter. The [tagged example](worked-examples/flag-tagged-stability.md) makes reversed equal-key records visible. Scalar equal values would hide that failure. An equal interval can be empty. A valid partition does not sort its outer groups.

[ThreeClassRanges](src/main/java/atlas/twopointers/ThreeClassRanges.java) supports copied full-int pivots, checked selected-color domains and same-reference tagged output. Invalid colors are rejected before writes. Prefix and suffix outside the selected range remain unchanged. Its classifications count excludes validation, and its swap-call count includes self swaps. The [standalone template](native/dutch-flag-template/ThreeWayRange.java) compiles separately and trusts a valid range. The [demo](src/main/java/atlas/twopointers/ThreeClassDemo.java), [range tests](src/test/java/atlas/twopointers/ThreeClassRangesTest.java) and [application tests](src/test/java/atlas/twopointers/ThreeClassPracticeTest.java) make these contracts executable.

The [practice route](problem-sets/flag-boundary-practice.md) has increasing hints for Easy 905, Medium 75, Medium 2161 and Hard 41. Existing parity, earlier color and value-home placement explanations remain unchanged. The new independent [75 solution](solutions/colors-75.md) trusts the official three-color domain. The new independent [2161 solution](solutions/stable-pivot-scatter-2161.md) uses fresh stable output because ordinary DNF does not meet its order requirement. Native Java classes compile separately, and their exact adapters are tested locally. No online verdict or personal solved claim is made.

Run from the repository root:

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.ThreeClassDemo
```

Actual output:

```text
before=[99, 2, 0, 2, 1, 1, 0, -99]
bounds=Bounds[equalStart=3, equalEnd=5, classifications=6, swapCalls=4]
after=[99, 0, 0, 1, 1, 2, 2, -99]
recheck=Bounds[equalStart=1, equalEnd=2, classifications=3, swapCalls=2]
recheck array=[0, 1, 2]
stable=[Item[key=1, label=c], Item[key=2, label=a], Item[key=2, label=b]]
unstable=[Item[key=1, label=c], Item[key=2, label=b], Item[key=2, label=a]]
```

Two complete clean Java 17 validations each pass 1548 tests in 213 suites across all 35 modules, with no failures, errors or skips. Each uses five bounded disjoint reactor selections, not one Maven process. Separate native execution checks cover 88573 color arrays, 40000 stable-pivot cases and 40000 full-int selected-range template cases. All nine new Java files were read in full. These are local checks, not exact-head CI or actual GitHub rendering.

For revision, show the imported unknown after a high swap. Explain why the low replacement was already known equal or self. Distinguish a reference permutation from reconstructed scalar counts. Then show why a stable group needs encounter-order output. At the 09.14 checkpoint, only 09.14 added new local teaching. Its examples did not complete 09.15, which has its own reviewed section below.


## What a partition return value proves

The [Partition Array lesson](notes/15-partition-array.md) begins with a returned boundary, not a familiar loop header. A binary predicate returns the first false-group position. A pivot-final method fixes one chosen occurrence at its rank. A Hoare split returns the start of a nonempty right group, without fixing that cell. Those return values need different consumers.

The [selected predicate pattern](patterns/selected-predicate-boundary.md) owns a checked half-open range. Its true branch advances left. Its false branch exchanges with the last unknown and inspects the replacement again. Both retire one unknown occurrence. Stable rotation is a separate baseline: it preserves encounter order but can shift quadratically many cells. The [Hoare proof](patterns/hoare-split-progress.md) uses the first selected occurrence as a copied sentinel. Strict scans and pre-movement stop all-equal input from stalling. Moving an arbitrary pivot to the wrong endpoint would break that proof.

The [worked ledger](worked-examples/partition-contract-ledger.md) runs binary grouping, pivot-final, Hoare and stable rotation on the same original selected range. Its absolute boundaries differ. The [comparison](comparisons/predicate-pivot-or-split.md) connects each certificate to its valid next interval, rather than treating these algorithms as consecutive stages.

[PartitionContracts](src/main/java/atlas/twopointers/PartitionContracts.java) keeps range validation separate from the kernel. Its binary count is exactly the selected length, with one swap call per false occurrence. Its pivot-final method compares every other occurrence once. Hoare requires at least two selected cells and returns a strict interior cut. Iterative selection keeps one side of that cut, with an absolute target rank. Uniform random occurrence sampling gives expected linear work, not a worst-case guarantee. Outside selected cells remain unchanged.

[Core tests](src/test/java/atlas/twopointers/PartitionContractsTest.java) and [application tests](src/test/java/atlas/twopointers/PartitionApplicationsTest.java) compare results with independent sorted or filtered oracles. The [standalone template](native/predicate-template/TwoWayTemplate.java) compiles separately. The [practice route](problem-sets/partition-contract-practice.md) has increasing hints and separate ordinary Java solutions for Easy [905](solutions/parity-binary-905.md), Medium [215](solutions/hoare-select-215.md) and Hard [41](solutions/positive-prefix-mark-41.md). The new 41 solution filters a positive prefix before sign marking, so Integer.MIN_VALUE never reaches magnitude recovery. Filtering alone does not solve the problem, and sign marking does not preserve the final multiset. Earlier three-way selection and home-index placement solutions remain unchanged.

Run from the repository root:

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.PartitionContractsDemo
```

Actual output:

```text
binary=Boundary[index=4, comparisons=6, swapCalls=3]
[91, 3, 1, 0, 4, 4, 4, -91]
pivotFinal=Boundary[index=4, comparisons=5, swapCalls=5]
[91, 1, 0, 3, 4, 4, 4, -91]
hoare=Boundary[index=5, comparisons=8, swapCalls=2]
[91, 4, 1, 3, 0, 4, 4, -91]
stable=StableBoundary[index=4, classifications=6, shiftedCells=5]
[91, 1, 0, 3, 4, 4, 4, -91]
rank3=4
```

Two complete clean Java 17 validations each pass 1558 tests in 215 suites across all 35 modules, with no failures, errors or skips. Each validation uses five bounded disjoint reactor selections. Independent core checks cover 1415689 cases. Three ordinary judge classes and the standalone template each pass 30000 separate local execution cases. All eleven new Java files were read in full. These are local checks, not online acceptance, exact-head CI or actual GitHub rendering.

For revision, give an all-true binary range and explain why its returned end cannot drive Hoare recursion. Then partition equal keys and show why a nonempty Hoare side still shrinks. Explain the uniform sampling assumption for selection, and why the Hard presence problem needs a second invariant after filtering. Only 09.15 adds new local teaching here. Later linked-list and sliding-pointer source rows remain unfinished.


## Follow identities before pointer speeds

The [Linked List Cycle Detection lesson](notes/16-linked-list-cycle-detection.md) starts with one head and a stable next reference per node. Repeated payloads do not prove a cycle. The [identity ledger](worked-examples/identity-cycle-ledger.md) names five distinct objects A through E, gives them the same value and joins E back to C. The tail has two nodes and the loop has three. A separate equal-valued chain terminates normally.

The [collision pattern](patterns/collision-congruence.md) explains both phases. After d rounds, slow has moved d hops and fast has moved 2d. A moved collision inside the loop establishes d modulo lambda equals zero. Reset one reference to head and move both one hop at a time. The head reference cannot meet a cycle reference before the entry. After mu hops both are there. The proof allows slow to have made extra laps. Changing fast to three hops can still produce a collision but break that reset. A concrete two-node cycle shows the failure.

[ReachableCycle](src/main/java/atlas/twopointers/ReachableCycle.java) offers an IdentityHashMap baseline and constant-space Floyd analysis. It returns an original entry reference plus long prefix and period counts, without changing links or payloads. For an acyclic chain, entry is null, period is zero and prefix counts the full length. The record retains a node reference, not a deep immutable snapshot of a list that callers may later change. Stable links during the call are a precondition.

The [comparison](comparisons/one-successor-or-global-visitation.md) separates a head-only result from all-component graph work. [SuccessorCycles](src/main/java/atlas/twopointers/SuccessorCycles.java) first checks every indexed successor, then uses global timestamps. Each node gets stamped at most once. A repeated stamp proves a new cycle only when it belongs to the current walk. An older stamp means a merge into already examined structure. This is O(n) time and storage. Restarting a fresh path search for every root is a quadratic baseline, not a linear extension of Floyd. A branching directed graph needs another invariant.

The [practice route](problem-sets/cycle-identity-practice.md) has nine increasing hints and three separate ordinary Java solutions: Easy [141](solutions/reference-cycle-141.md) returns a boolean, Medium [142](solutions/reference-entry-142.md) returns an exact entry reference, and Hard [2360](solutions/current-walk-cycle-2360.md) finds the longest cycle over every component. The [standalone entry template](native/cycle-entry-template/CycleEntryTemplate.java) compiles separately. Native sources trust their official domains. Checked general APIs state their wider empty/self-loop contracts explicitly.

Run from the repository root:

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.ReachableCycleDemo
```

Actual output:

```text
entry is node 2: true
prefix=2, cycle=3, distinct=5
same payloads, acyclic=true, length=5
all-component longest=3
```

Two complete clean Java 17 validations each pass 1568 tests in 217 suites across all 35 modules, with no failures, errors or skips. Each uses five disjoint bounded reactor selections. Independent core checks pass 1285614 cases, including every partial successor map through six nodes and every starting node. Three native solutions and one standalone template each pass 30000 separate local execution cases. All fourteen new Java files were read in full. These are local checks, not online acceptance, exact-head CI or actual GitHub rendering.

For revision, explain why a fresh identity walk's first repeat is the entry, why the initial equality at head is not a detection result, and why fast.next needs a null guard. Recover the entry when mu is zero. Then explain why a prior walk's timestamp is not a new cycle. Only 09.16 adds new local teaching here. Later middle/intersection and sliding-pointer source rows remain unfinished.


## Anchor the middle before changing links

The [Find Middle of Linked List lesson](notes/17-find-middle-of-linked-list.md) treats middle as position, not numeric median. A stable finite singly linked chain has no indexed access or stored length. Count-then-walk is the direct O(n)-time, O(1)-space baseline. Slow-fast pointers remove the explicit length count from the positional kernel, not an asymptotic factor. A cycle has no null endpoint for the ordinary rule.

The [parity anchor pattern](patterns/parity-anchored-middle.md) chooses the even convention before moving. Upper starts both pointers at head. After r completed rounds, slow is at r and fast at 2r or null. Even length 2m makes fast null with slow at m. Odd length 2m+1 stops fast on the tail with slow at m. Lower starts fast at head.next after handling empty input. Its invariant is fast at 2r+1. Even lengths then return m-1, while odd lengths still return m. These initial configurations are alternatives, not two consecutive phases.

[MidpointQuery](src/main/java/atlas/twopointers/MidpointQuery.java) offers both conventions through a checked counting baseline and speed kernel. It reuses the earlier cycle detector without changing earlier code. Null bias fails, null head returns null, and reachable cycles are rejected. Query methods write no payloads or links. Their result is a borrowed original node. Stable topology during traversal is required. Validation adds a separate linear traversal, so the checked API is not one-pass total. Retained trace steps add O(n) storage; an immutable step list does not make the borrowed result node immutable.

The [worked ledger](worked-examples/middle-parity-ledger.md) uses six distinct nodes that all contain 7. Lower returns identity index 2; upper returns identity index 3. Value-only tests would miss that difference. The [comparison](comparisons/middle-query-splice-or-split.md) separates a read-only query from deleting upper with a predecessor and splitting after lower. On two nodes, the lower cut creates one-node halves. Cutting after upper fails to shrink the left recursive call. On odd lengths, left has ceil(n/2) nodes and right floor(n/2).

The [practice route](problem-sets/middle-position-practice.md) provides nine increasing hints and separate original ordinary Java implementations. Easy [876](solutions/middle-position-876.md) returns upper without mutation. Medium [2095](solutions/middle-splice-2095.md) keeps the predecessor, handles a singleton and detaches the removed node. Medium [148](solutions/middle-split-148.md) uses a lower split and stable iterative merge inside top-down recursion. It takes O(n log n) time and O(log n) stack, not the official O(1)-extra-memory follow-up. One temporary sentinel per merge gives O(n) cumulative allocation, distinct from O(log n) peak reachable auxiliary storage. Hard fixed-k reversal was checked but not forced into this midpoint route.

Run from the repository root:

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.MidpointQueryDemo
```

Actual output:

```text
LOWER index=2 value=7
[Step[round=0, slowIndex=0, fastIndex=1], Step[round=1, slowIndex=1, fastIndex=3], Step[round=2, slowIndex=2, fastIndex=5]]
UPPER index=3 value=7
[Step[round=0, slowIndex=0, fastIndex=0], Step[round=1, slowIndex=1, fastIndex=2], Step[round=2, slowIndex=2, fastIndex=4], Step[round=3, slowIndex=3, fastIndex=-1]]
empty=null
```

Two complete clean Java 17 validations each pass 1578 tests in 219 suites across all 35 modules, with no failures, errors or skips. Each uses five disjoint bounded reactor selections. Independent checks pass 1777224 core cases, including every partial successor map through six nodes and every starting node, plus 15000 seeded chains/maps. Three native solutions and the standalone template each pass 30000 isolated execution cases. All fourteen new Java files were read in full. These are local checks, not personal solve history, online acceptance, exact-head CI or actual GitHub rendering.

For revision, derive both parity outcomes, explain null-check short circuiting, reproduce the two-node and six-node traces, and distinguish query ownership from splice/split mutation. Identify the validation pass and diagnostic storage. Only 09.17 adds new local teaching here. Later intersection and sliding-pointer source rows remain unfinished.


## Match a node, not its payload

The [Find Intersection of Linked Lists lesson](notes/18-find-intersection-of-linked-lists.md) asks for the first shared object. Equal payloads are not enough. Two finite singly linked chains that reach one common node share its entire suffix. Private prefix lengths can differ. There is no sorted-values requirement.

Start with nested identity scans. The [comparison](comparisons/reference-meeting-methods.md) then separates three alternatives: retain first-chain identities in a set, count and align remaining lengths, or switch each cursor to the other original head. Do not run these alternatives as consecutive phases. The [path-cancellation pattern](patterns/path-length-cancellation.md) proves switching by occurrence times. For unequal private lengths a and b and shared suffix length c, this exact null-state loop first meets after a+b+c+1 updates. The extra update is the null-to-other-head jump. Equal prefixes meet earlier, at the shared entry after a updates.

The [worked ledger](worked-examples/null-jump-ledger.md) follows A0,A1,C0,C1 and B0,C0,C1. All nodes hold 7. The two null jumps happen on different updates, and both cursors reach C0 at update six. Seven numeric guard rows include the initial state. These are detached labels, not memory addresses or frozen graph objects.

[SharedSuffix](src/main/java/atlas/twopointers/SharedSuffix.java) provides checked nested, identity-set, alignment and switching queries. Every checked call validates both input chains before answering, even when the heads are already equal. Reachable cycles are rejected without writes. The caller must keep links stable for the entire call. Query results borrow an original node. The [contract explanation](explanations/shared-suffix-contract.md) separates that mutable result from immutable numeric trace records. Tracing retains O(m+n) data and permits at most 256 combined source occurrences. Normal switching uses O(1) auxiliary state and no counters.

The [practice route](problem-sets/shared-reference-practice.md) supplies six increasing hints. Easy [160](solutions/shared-node-160.md) has a new ordinary Java solution and exact compiled adapter. Medium [142](solutions/reference-entry-142.md) is an unchanged cycle-boundary contrast, not another use of this finite-chain loop. Its native source was executed separately again. Paid parent-tree problem 1650 was not used as a verified implementation because its full official statement and starter were not accessible. No unrelated Hard problem fills a difficulty slot.

Run from the repository root:

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.SharedSuffixDemo
```

Actual output:

```text
update=0 A=0 B=4
update=1 A=1 B=2
update=2 A=2 B=3
update=3 A=3 B=-1
update=4 A=-1 B=0
update=5 A=4 B=1
update=6 A=2 B=2
intersectionIsC=true
sameValueDisjoint=true
originalLinks=true
```

Two complete clean Java 17 validations each pass 1586 tests in 221 suites across all 35 modules, with no failures, errors or skips. Each uses five disjoint bounded reactor selections. Independent tail-array identity checks pass 281235 core cases. The new native solution, reused cycle-entry solution and standalone template each pass 30000 isolated cases. All eight new Java files were read in full. These are local checks, not personal solve history, online acceptance, exact-head CI or actual GitHub rendering.

For revision, explain why a newly allocated equal-valued node is wrong, why both inputs must be validated before an equal-head shortcut, and why the two null jumps need not happen together. Compare trusted O(1) early return against checked validation cost. Explain why a cyclic pair may have no unambiguous first shared node. Only 09.18 adds new local teaching here. Later source rows remain unfinished.


## Count a family of valid starts

The [Count Subarrays Under Valid Constraints lesson](notes/19-count-subarrays-under-valid-constraints.md) counts nonempty contiguous ranges by their right endpoint. After repairing the current window, every start from left through right must qualify, and every earlier start must fail. Only then does right-left+1 count the endpoint's answers. A longest-window query would take a maximum instead of adding those contributions.

The [valid-suffix pattern](patterns/valid-suffix-contribution.md) proves two conditions separately: a valid range stays valid under left removal, and an invalid range stays invalid under right extension. Nonnegative upper-bounded sums satisfy both, including zero values. A zero budget can have many answers. Signed sums can break either condition, so the one-boundary formula is not a generic subarray counter. The [comparison](comparisons/suffix-band-and-holes.md) separates a valid suffix, an exact band and scattered or returning starts. Sorting changes contiguity and does not repair the original question.

The [worked ledger](worked-examples/zero-budget-boundaries.md) uses [0,2,0,3] with budget 2. Endpoint contributions are 1,2,3,0, giving six ranges. At the last endpoint, all four inserted positions are removed. The empty retained state has left=right+1 and contributes zero. Exact sum 2 has four ranges, obtained from atMost(2)-atMost(1). The integer set identity and the validity of its chosen linear evaluator are different claims.

[ValidSuffixCount](src/main/java/atlas/twopointers/ValidSuffixCount.java) provides checked sum, exact sum, a quadratic baseline, bounded immutable numeric traces, positive-integer product and positive score queries. It validates the whole input domain before threshold shortcuts and writes no input values. The caller must keep the array stable during the call. The [contract explanation](explanations/valid-suffix-contract.md) proves why the sum and count fit long, why generalized product must guard before multiplying, and why generalized score compares by division. Normal counts use constant extra state. A retained trace uses linear output storage and permits at most 256 values.

The [practice route](problem-sets/valid-suffix-practice.md) has six increasing hints. Medium [713](solutions/positive-product-713.md) and Hard [2302](solutions/positive-score-2302.md) have separate original explanations, ordinary Java sources and exact compiled adapters. Their smaller official bounds justify native arithmetic that would not be safe for arbitrary long thresholds. No unrelated Easy problem is added. Official 930 and 992 contracts were read as related exercises, but they are not newly implemented or separately executed by this checkpoint. The earlier hashing distinct-count implementation stays unchanged.

Run from the repository root with Java 17:

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.ValidSuffixDemo
```

Actual output:

```text
right=0 left=0 sum=0 added=1 total=1
right=1 left=0 sum=2 added=2 total=3
right=2 left=0 sum=2 added=3 total=6
right=3 left=4 sum=0 added=0 total=6
sum exactly 2 = 4
product below 100 = 8
score below 10 = 6
```

Two complete clean Java 17 validations each pass 1,592 tests in 223 suites across all 35 modules, with no failures, errors or skips. Each uses five disjoint bounded reactor selections. Independent BigInteger endpoint enumeration passes 276,866 core cases. Two ordinary native solutions and the standalone sum template each compile separately and pass 30,000 cases. All nine new Java files were read in full, and four complete teaching fences match their compiled sources. These are local checks, not personal solve history, an online accepted verdict, exact-head remote CI or actual GitHub rendering.

For revision, prove both monotonicity conditions, derive the endpoint contribution without listing subarrays, and explain why nested pointer loops are linear. Contrast a zero sum budget with a zero distinct-count budget. Explain why product factors must be positive integers, why a signed exact-sum identity can remain true while this evaluator fails, and which generalized arithmetic operation must be guarded before it happens. Only source row 09.19 adds new local teaching here. Later source rows and the full project remain unfinished.


## Decide what a difference pair identifies

The [Pair Difference Problems lesson](notes/20-pair-difference-problems.md) begins with [1,1,2,2,3,3] at distance 1. There are two distinct value pairs but eight index pairs. At distance zero there are three index pairs. A rank query counts every index pair in a distance multiset, including repeated distances. Those are different outputs, not interchangeable containers around one answer.

The [sorted difference frontier](patterns/sorted-difference-frontier.md) keeps two forward positions with left strictly before right. If the gap is too small, no unresolved lower value can match that upper endpoint, so right advances. If it is too large, no remaining upper endpoint can match that lower value, so its run is retired. Equality counts once for unique values and retires that lower run. The same value can still become a lower endpoint after it was used as an upper endpoint. This differs from the earlier opposite-end sum rule.

The [multiplicity and arithmetic explanation](explanations/difference-multiplicity-and-overflow.md) derives p&#42;q choices for two different matching runs and m&#42;(m-1)/2 for a zero-gap run. It widens before subtraction, accepts the full int spread in long and separates numeric counts from retained output storage. Sorting a copy preserves the input but does not recover original-index direction. The caller keeps input stable during the query; a copy is not an atomic concurrent snapshot.

The [rank explanation](explanations/ranked-pair-distance-boundary.md) counts all pairs with distance at most D. For each right position, valid earlier partners form a suffix. Adding right-left counts them once. Increasing D cannot remove a pair, so first-true binary search finds a requested rank even across jumps. Exact-distance counts are not monotone. The core sorts once before rank search, rather than sorting again at each probe.

[PairDifferences](src/main/java/atlas/twopointers/PairDifferences.java) contains checked unique counts, immutable value pairs, index counts, quadratic baselines, cumulative counts, ranks and a numeric trace limited to 64 values. The [demo](src/main/java/atlas/twopointers/PairDifferenceDemo.java) and [worked ledger](worked-examples/pair-difference-ledger.md) connect actual probes to duplicate retirement. The [comparison](comparisons/difference-output-and-search-contracts.md) contrasts quadratic pairs, prefix hashing, repeated binary searches, sorted scans and answer-space search. Earlier hashing 2006 code and tests remain unchanged.

The [practice route](problem-sets/pair-difference-practice.md) gives six increasing hints. Easy [2006](solutions/count-difference-2006.md) counts index multiplicity under positive k. Medium [532](solutions/unique-difference-532.md) counts unique values and includes zero. Hard [719](solutions/sorted-rank-distance-719.md) ranks pair distances with multiplicity. Each has a complete ordinary native Java class, an exact package/class-only adapter and independent local execution. The separate [count template](native/unique-template/DistinctDifferenceCount.java) compiles alone. These checks are not an online accepted verdict or personal solve history.

Run from the repository root with Java 17:

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.PairDifferenceDemo
```

Actual output:

```text
value pairs=[ValuePair[lower=1, upper=2], ValuePair[lower=2, upper=3]]
index pairs=8
zero-gap index pairs=3
at most one=11
rank four=1
Step[left=0, right=1, lower=1, upper=1, gap=0, comparison=-1, distinctSoFar=0]
Step[left=0, right=2, lower=1, upper=2, gap=1, comparison=0, distinctSoFar=1]
Step[left=2, right=3, lower=2, upper=2, gap=0, comparison=-1, distinctSoFar=1]
Step[left=2, right=4, lower=2, upper=3, gap=1, comparison=0, distinctSoFar=2]
Step[left=4, right=5, lower=3, upper=3, gap=0, comparison=-1, distinctSoFar=2]
```

Two complete clean Java 17 validations each pass 1,599 tests in 225 suites across all 35 modules, with no failures, errors or skips. Each uses five disjoint bounded reactor selections. Independent unsorted pair enumeration checks 79,205 core cases and 270,664 ranks. Three ordinary native classes and the standalone template each pass 30,000 isolated execution cases. All eleven new Java files were read in full. Five full Java teaching fences match their compiled sources. These are local checks, separate from exact-head remote CI and actual GitHub rendering.

For revision, derive each movement inequality before coding. Explain why a singleton has no zero-gap pair, why a value can participate in two different value pairs, and why choose-two differs from a run product. Derive the at-most suffix and rank predicate separately. Explain why sorting cannot preserve directional index semantics and why numeric pointers do not erase defensive-copy space. Only source row 09.20 adds new local teaching here. Other chapters and the full project remain unfinished.
