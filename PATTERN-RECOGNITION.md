# Pattern recognition starts with a check, not a keyword

A clue narrows the questions I ask. It does not remove the need for a correctness argument. I first write the required output, the constraints, the state and the condition that permits an update.

## Start from the output contract

For Two Sum, returning original indices rules out sorting bare values and returning their new positions. [The worked comparison](problem-sets/two-sum.md) keeps enumeration, hashing and sorted-pointer approaches separate. Equal values at different indices are legal candidates. A pair-existence answer and a count of every index pair require different duplicate handling.

## Ask what can be discarded safely

Sorted pair search permits a useful inequality. If the smallest and largest remaining values sum below the target, the smallest value has no partner in that remaining interval. That proves the left move. On unsorted data, the same move has no such proof. Read [two-pointer elimination](patterns/two-pointers.md), then try to construct a counterexample on unsorted input.

## Contiguity is a clue, not a sliding-window guarantee

A substring or subarray is contiguous. That suggests maintaining a range, but it does not prove that expanding or shrinking changes validity monotonically. For a shortest subarray with sum at least 4, consider `[3,-2,5]`. A positive-only shrinking rule can record length 3 at sum 6, remove 3 to get 3, and stop shrinking. It misses the valid length-one suffix `[5]` because removing the negative -2 would increase the sum again.

For arbitrary signed sums, investigate prefix-state methods or an appropriate ordered/deque method for the exact objective. Do not transfer a longest-exact-sum map recipe into a shortest-at-least-sum problem without checking what state it actually answers. Those later techniques are tracked in the source inventory, not declared finished here.

## Match the traversal to its domain

An array aggregate visits n elements. Unordered index pairs form n(n - 1)/2 candidates. A rectangular grid has R times C cells. [Enumeration](patterns/nested-enumeration.md), [matrix traversal](patterns/matrix-traversal.md) and [coordinate output](patterns/coordinate-patterns.md) share loop syntax, but their work and invariants differ.

## Check whether state is sufficient

A robot position does not determine the next forward move without direction. [Direction simulation](patterns/direction-simulation.md) stores both. Timestamped changes need an event order, including ties, before a simulator can claim a result. [Event processing](patterns/event-processing.md) is safe only when nothing relevant is skipped between those events.

## Check numeric and ownership assumptions

[Numeric conversion](patterns/numeric-conversion.md) preserves values only within the destination range. [Checked arithmetic](patterns/checked-arithmetic.md) reports a violated numeric contract. [Method contracts](patterns/method-contracts.md) state whether input changes and whether failure can leave a partial update.

## A practical selection sequence

1. Write the required result precisely, including indices, duplicates and mutation.
2. Build a correct direct method over the actual candidate space.
3. Find repeated work or a monotonic elimination rule.
4. State the preconditions that make the faster update valid.
5. Produce a small failing input for a tempting but invalid alternative.
6. Compare time, auxiliary space and output storage.
7. Check with examples and tests, then retain the proof in the notes.

## Distinguish the numeric output before selecting the search

For [Prime Number of Set Bits](problem-sets/prime-number-of-set-bits-in-binary-representation.md), the tested value is a population count, not the original integer. Six qualifies despite being composite; two fails despite being prime. The clue prime is insufficient without identifying its actual argument.

For [Factors & Divisors](03-basic-mathematics/notes/06-factors-and-divisors.md), a successful small divisor reveals its partner. A primality test may stop after one witness, but a divisor sum cannot. A sorted list must also account for output and temporary storage. The square 36 exposes duplicate-root handling that a prime example would miss.

For [Number of Common Factors](problem-sets/number-of-common-factors.md), Euclid preserves the entire common-divisor set. The answer is the divisor count of the GCD, not the GCD itself. For [Smallest Even Multiple](problem-sets/smallest-even-multiple.md), the target is an LCM instead, and the fixed second input 2 allows a simpler parity branch.

For [Distinct Prime Factors of Product of Array](problem-sets/distinct-prime-factors-of-product-of-array.md), the requested membership survives without constructing the product. Collect per-entry factors in a set. Repeated bounded queries can justify one SPF table, but a query above its prepared bound is invalid and a huge sparse maximum can make full-range storage unreasonable. [The comparison](comparisons/trial-division-vs-smallest-prime-factor.md) keeps setup and per-query work separate.

## Coverage of this guide

The worked examples cover fundamentals, complexity, mathematics and the first nineteen privately published Arrays source rows through Next Permutation. Published atlas coverage is 58/784 reviewed and 726 unfinished, with successful exact CI through that checkpoint. Sort 0s, 1s and 2s is locally reviewed and registered, bringing local coverage to 59/784 reviewed and 725 unfinished. Its private publication, independent backup and exact new CI are pending. Earlier checkpoint counts and pending states below are historical. The remaining tree, graph, DP, range-query, geometry and advanced-number-theory guides stay in original learning order rather than being represented by shallow keyword tables.

Learning roadmap | Source inventory | [Root](README.md)


## Dense prime queries and remainder-only state

A complete bounded prime range suggests shared sieve elimination, not another independent divisor search per value. Compare the actual maximum, query count and memory before choosing [prime precomputation](patterns/prime-precomputation.md). One isolated large input can still favour trial division. A boolean prime flag is not a factor list.

A decimal string with up to 100000 digits cannot be carried in long. If the question asks only whether each prefix is divisible by m, retain its remainder and update with ten times the previous remainder plus the digit. The [divisibility-array explanation](problem-sets/find-the-divisibility-array-of-a-string.md) proves that reduction and the long intermediate bound. Do not apply it when a later step needs the exact prefix, its quotient or ordinary magnitude ordering. Signed inputs additionally need a deliberate [canonical representative](patterns/canonical-residue-normalisation.md); nonnegative decimal prefixes already have one.


## Large exponents and independent choices

A huge repeated exponent suggests [binary exponentiation](patterns/binary-exponentiation.md) when an identity and a valid regrouping rule exist. Check the output first. An exact modular class and an approximate floating power need different multiplication, zero and negative-exponent policies. One stored recursive half is enough; two identical calls duplicate work rather than solve two different pieces.

In [Count Good Numbers](problem-sets/count-good-numbers.md), independent even/odd index choices turn a length up to 10^15 into two powers. Leading zeroes are part of the official string contract. If a new condition linked neighbouring choices, the same fixed product would not follow. If every valid string must be returned, a count is not a substitute for producing that output.


## A value or a bit pattern?

A requested base conversion first needs a representation contract. In [Base 7](problem-sets/base-7.md), a negative input remains a negative mathematical value and has a minus sign. In [32-bit hexadecimal](problem-sets/convert-a-number-to-hexadecimal.md), negative inputs instead retain exactly 32 bits and have an unsigned digit string. The same positive examples can pass under both policies, so negative tests are necessary.

For signed formatting, [repeated division](patterns/repeated-division.md) consumes low positions and retains remainders for reversal. For parsing, [base conversion](patterns/base-conversion.md) evaluates a positional prefix left to right with range checks before multiplication/subtraction. A character scan may be better when an arbitrarily long numeral need not be materialised as a primitive value. Do not infer prefix syntax from letters that may themselves be valid digits in the caller's explicit base.


## Count identity before choosing a formula

For five distinct people and two roles, captain/deputy assignments distinguish AB from BA, giving P(5,2)=20. A two-person committee does not distinguish them, giving C(5,2)=10. [The comparison](comparisons/permutations-vs-combinations.md) keeps this change of question explicit. [Factorials](patterns/factorial-counting.md) count full arrangements; a falling product counts partial ordered choices; [combinations](patterns/combination-counting.md) count unordered selections. The word ways alone selects none of them.

In [Unique Paths](problem-sets/unique-paths.md), a down/right path is uniquely determined by its down-move positions. That bijection needs an unobstructed rectangle and exactly those move rules. For a two-by-two grid with the top-right cell blocked, the unrestricted coefficient gives two but only down-then-right survives. An obstacle changes the candidate family.

In [Pascal's Triangle](problem-sets/pascals-triangle.md), the output contains many related coefficients. Reusing adjacent earlier counts avoids independently rebuilding each one. A fast formula for one coefficient is not automatically the best method for a whole family of outputs. The [shared permutation guide](patterns/permutation-enumeration.md) also separates one count from explicitly returning all arrangements.


## Direction follows the information needed next

For [Find Pivot Index](problem-sets/find-pivot-index.md), the current comparison needs both strict sides. Prepare total once, derive the right sum from total and left, and test candidates forward to settle the leftmost answer. A reverse first-match return fails on `[0,0]`. Two passes remain linear; a visible candidate loop does not erase the preparatory work.

For [greatest-on-the-right replacement](problem-sets/replace-elements-with-greatest-element-on-right-side.md), the required suffixes overlap. A reverse scan exposes a retained suffix maximum before the current output is needed. Emit it before including the current original value, and save that value before overwriting. A summary seeded with minus one fails on generalized `[-5,-7]`; the official positive domain and a full-int course domain require different seed reasoning. [The comparison](comparisons/forward-vs-reverse-traversal.md) connects the output, direction and ownership choices without calling every reverse pass an array reversal.

## Separate movement from ownership

An ordered block insertion moves a suffix, but that does not decide whether it writes the old object or a new result. [Element Shifting](patterns/element-shifting.md) gives the index-offset and safe-direction proof. [In-place Modification](patterns/in-place-modification.md) gives the ownership, active range and alias contract. [The comparison](comparisons/shifting-vs-in-place-modification.md) shows why these are separate axes rather than competing algorithms.

For fixed-length [zero expansion](problem-sets/duplicate-zeros.md), backwards virtual coordinates preserve unread originals while discarding conceptual positions outside capacity. For a [sorted unique prefix](problem-sets/remove-duplicates-from-sorted-array.md), read/write compaction retains one run representative and does not judge trailing slots. The checked method validates sorting before writing. Neither mutation alone nor loop direction alone proves the result or a constant-workspace claim.

## Ask what the prefix must remember

If the output needs only global bounds, [Single-Pass Tracking](patterns/single-pass-tracking.md) retains the smallest/largest consumed values. If first original indices matter, strict ties preserve those indices too. Seed from real input after a nonempty check; zero fails for the maximum of an all-negative array. The [source note](04-arrays/notes/03-maximum-and-minimum-element.md) keeps that contract explicit.

Separate min/max scans are already linear. Fusing them removes a pass, not a Big O factor or the two comparisons per later value used in the actual code. In [Average Salary](problem-sets/average-salary-excluding-the-minimum-and-maximum-salary.md), a total joins the two bounds; the duplicate-accepting course rule excludes one occurrence of each extreme, while the official statement promises unique salaries.

[Strict Interior Count](problem-sets/count-elements-with-strictly-smaller-and-greater-elements.md) is different. Repeated smaller/greater witness searches have quadratic worst-case cost. Global bounds replace those queries. A second pass can count the strict predicate; one-pass finalization instead needs both boundary multiplicities. New extrema reset their counts, and equal final bounds require zero before subtracting overlapping groups.

Do not turn a final scalar result into a claim of immediate per-position output. An initial five becomes interior in [5,1,9] but stays extreme in [5,5,5]. Do not turn two values into proof of an ordered pair either. The [comparison](comparisons/fused-tracking-vs-repeated-queries.md) ties the output, sufficient state, pass count and failure cases together. The separate second-rank treatment below preserves its own mapped label and duplicate policies. Later source rows remain independently unfinished.


## Decide what a rank counts

A final minimum/maximum pair cannot distinguish `[0,4,9]` from `[0,7,9]`, but their second distinct values differ. [Multiple Variable Tracking](patterns/multiple-variable-tracking.md) keeps the extra rank state for [Second Largest / Smallest](04-arrays/notes/04-second-largest-smallest.md). It overlaps Single-Pass Tracking rather than competing with it. A new extreme demotes an old one, so write order matters.

Before handling equality, decide whether a rank counts distinct values or sorted occurrences. `[9,9,4]` has distinct second largest four but positional second largest nine. `[7,7]` has no second distinct value and does have two occurrences. A real MIN_VALUE answer cannot also stand for missing state.

[Third Maximum Number](problem-sets/third-maximum-number.md) needs three distinct ranks and returns maximum if third is absent. Its separate-scan baseline is already linear. [Maximum Product of Two Elements](problem-sets/maximum-product-of-two-elements-in-an-array.md) needs two different positions, so equal fives may both contribute. Its all-pairs baseline really is quadratic.

The official positive product domain makes the two largest occurrences sufficient. In the labelled full-signed course extension, `[-10,-9,5,6]` needs the smallest pair instead. Widen before subtraction and multiplication, and check an int return when the extension can exceed it. The [comparison](comparisons/bounds-vs-ranked-state.md) separates output meaning, sufficient state, pass count and domain assumptions. The separately reviewed reversal treatment below changes the output contract; later source rows remain unfinished.


## Two boundaries need a reason to move

For [Reverse an Array](04-arrays/notes/05-reverse-an-array.md), output index i has a known original mirror partner. [Two Pointers](patterns/two-pointers-boundaries.md) chooses those positions and proves that both are settled by one swap. [In-place Swapping](patterns/in-place-swapping.md) saves the payload that the first write would otherwise destroy. The two techniques cooperate rather than compete.

Unsorted `[4,1,3]` reverses correctly to `[3,1,4]`. A sorted-only target-four search on that same original discards three after seeing four plus three, missing one plus three. The loop shape does not supply the missing ordering proof. The [comparison](comparisons/mirror-placement-vs-endpoint-elimination.md) separates placement from candidate elimination.

Before calling reversal constant-space, name the object contract. A fresh range result allocates k slots. A mutator reuses caller storage and changes what aliases observe. [Reverse String](problem-sets/reverse-string.md) requires the latter with constant workspace; a buffer/copyback baseline violates that space rule despite correct examples. [Reverse Prefix](problem-sets/reverse-prefix-of-word.md) instead starts with immutable String content, finds the first matching boundary and counts the character/result copies. Choosing the last matching d in abcdefd changes dcbaefd into the incorrect dfedcba. The separately reviewed [Array Rotation](04-arrays/notes/06-array-rotation.md) requires its own destination/block/cycle proofs and reviewed source gate.


## Wraparound positions do not select the output contract

For a requested right rotation, old index i belongs at (i+s) modulo n. [Modular Indexing](patterns/modular-indexing.md) proves that destination map is a permutation before using a fresh result. [Reversal Algorithm](patterns/reversal-algorithm.md) instead exchanges A|B into B|A through three proved mirror operations. [Cyclic Replacement](patterns/cyclic-replacement.md) follows the destination of a saved original and protects the displaced value before writing. The [comparison](comparisons/rotation-mapping-vs-reversal-vs-cycles.md) separates independent output from caller-visible mutation.

For six positions and right shift two, the route 0,2,4 covers only half the input. The route 1,3,5 must also finish. Multiplication by two modulo six is not even a permutation because zero and three collide at destination zero. Neither a modulo sign nor one closed route proves full coverage.

[Sorted-rotation recognition](problem-sets/check-if-array-is-sorted-and-rotated.md) asks a different question. In 2,1,3,4, ignoring the final-to-first edge sees only one drop, but the wrap four-to-two is a second and makes the answer false. Equal values do not count as drops. [Rotate Array](problem-sets/rotate-array.md) instead needs one exact right result written into the original caller array. A local reference rebind, a view offset or a boolean witness cannot substitute for those writes. These reviewed rotation guides do not complete later cyclic-sort or matrix-rotation rows.


## A stable kept prefix is not the whole output

For [Move Zeroes](04-arrays/notes/07-move-zeroes.md), a reader visits each original value and a writer records only nonzeros. [Read-Write Pointers](patterns/read-write-pointers.md) proves write<=read, so output writes cannot destroy future input. Keeping original encounter order gives stability without requiring numeric sorting. The exact [Two Pointers](patterns/two-pointers-boundaries.md) label now includes this context separately from mirror placement and sorted elimination.

Ask whether every final slot matters. Temporary [1,3,12,3,12] has a correct retained prefix of length 3, but is wrong for full Move Zeroes until the suffix is zero. A prefix-only filter can leave that tail unspecified. A zero-gap swap needs a stronger invariant and no fill, but can do more slot writes. On [0,1,1], two swaps take four writes while guarded overwrite changes only two slots. This is a write metric, not universal minimum operations.

[Apply Operations](problem-sets/apply-operations-to-an-array.md) adds an order constraint. [2,0,2] must not compact early and become a mergeable pair. Fuse output construction only after proving the current item is finalized and write cannot touch the next unread neighbor. The [comparison](comparisons/stable-compaction-vs-permutation.md) distinguishes original-index operations, kept-subsequence output, zero suffixes and prescribed permutation destinations. These examples do not review later duplicate-removal or arbitrary stable-record partition rows.


## Repeats require a precise retained summary

[Remove Duplicates](04-arrays/notes/08-remove-duplicates.md) starts with the output rather than the phrase two pointers. Sorted one-copy compaction needs one last retained representative because equal values form a run. [Slow-Fast Pointers](patterns/slow-fast-pointers.md) means a reader that always advances and an output frontier that advances only when keeping an item, not a fixed speed or Floyd cycle proof.

On arbitrary [1,2,1], the last representative is insufficient. A retained-prefix scan has constant state but quadratic worst work; [HashSet membership](patterns/hash-set-membership.md) supplies expected linear scanning under the hash model with extra entries. Input scanning chooses stable output order, never HashSet iteration. Sorting [4,2,4] first changes encounter output from [4,2] to [2,4].

For [at most two sorted copies](problem-sets/remove-duplicates-from-sorted-array-ii.md), use retained write-2 history or a run count. Original read-2 can refer to an overwritten position. For [unique intersection](problem-sets/intersection-of-two-arrays.md), consume first-input membership while scanning the second. Both missing and already-emitted membership safely skip. The [comparison](comparisons/sorted-runs-vs-membership.md) keeps logical prefix, owned output, multiplicity, sortedness, conditional hash costs and construction storage separate. Later Hashing and Two Pointers source occurrences remain independently unfinished.


## A missing value needs an expected universe

[Missing Numbers](04-arrays/notes/09-missing-numbers.md) is not a request to guess an absent integer from arbitrary input. With n distinct values from 0..n, one candidate is absent. [XOR](patterns/xor-cancellation.md) pairs expected and received contributions. [Mathematical Sum](patterns/mathematical-sum.md) removes received contributions from the exact expected total. Both preserve caller input, but neither proves uniqueness. Invalid [0,0] has length two and both residues are three. An in-range answer would not certify valid multiplicities either.

With repeats from 1..n and all gaps wanted, one residue loses membership information. Boolean presence records individual candidates without mutation. [Cyclic Sort](patterns/cyclic-sort.md) can instead store each present value at its home when input is writable. Equal residents must advance, not swap forever. The zero-based single-gap variant must skip legal sentinel n before indexing. Range validation precedes writes; its duplicate collision guard is narrower than full validation and can throw after earlier swaps.

Use the [comparison](comparisons/missing-domain-checksums-vs-placement.md) to choose from the universe, multiplicities, output and mutation permission. Copying before placement adds linear storage. Fully checking distinctness also costs linear storage in this implementation. Returned missing lists have real output costs even when the official auxiliary-space follow-up excludes them. These counterexamples alone do not complete Duplicate Numbers; its separately reviewed note supplies its own proof.


## A repeat is not automatically an index cycle

[Duplicate Numbers](04-arrays/notes/10-duplicate-numbers.md) starts by separating a boolean from a repeated scalar or a list. Arbitrary signed values suggest processed membership, not direct indexing. A [frequency array](patterns/frequency-array.md) is useful only after checking a small dense domain; input length alone does not bound the value range or initialization cost.

The [conditional Floyd guide](patterns/floyd-index-successor.md) uses length n+1 and values 1..n to make every successor legal. Zero has no incoming edge, so its walk has a positive tail. The reachable entry then has distinct tail and cycle predecessors, proving the entry is a repeated value. The first collision need not be that value: on [1,3,4,2,2] it is four, while the entry is two. Reset to the same origin and move both once to find the entry.

[0,1] defeats the naive inference: a zero-start self-loop exists but no input value repeats. A set can handle that ordinary distinct array; the constrained Floyd helper rejects it. Under the official unique-repeated-value promise, the reachable entry is the sole answer. The helper does not claim to validate uniqueness with constant memory. The [worked comparison](comparisons/duplicate-membership-vs-cycle-entry.md) keeps answer correctness, runtime, storage and input ownership separate. Majority Element and later source rows are not completed by mentioning them here.


## A candidate is not a frequency certificate

[Majority Element](04-arrays/notes/11-majority-element.md) starts with a strict threshold. On [1,1,2,3,4], one is the mode but no value exceeds half. [Boyer-Moore voting](patterns/boyer-moore-voting.md) can finish with candidate four. Unequal-pair cancellation preserves a real majority but does not promise that one exists. Recount the survivor in the original input unless the problem explicitly supplies existence.

[Frequency Counting](patterns/frequency-counting.md) keeps exact prefix counts at O(d) distinct-key storage. The majority check uses original n/2, not prefix length. On [1,1,2,2,2], the first two ones are not enough; the final two reaches three copies and qualifies. A set loses those multiplicities. A direct-address array needs a checked small dense domain, which the original row does not supply.

For more than n/3, [two live candidates](patterns/misra-gries-two-candidates.md) are necessary: [1,2] has two answers. Cancel only three distinct values. Match both live candidates before filling a vacancy, keep original n/3 and verify with fresh counts. [1,2,3] has no answer and [1,1,2,2,3,3] has only exact thirds, which do not qualify. Neither one nor two residual balances solve arbitrary mode output. The [comparison](comparisons/majority-frequency-vs-voting.md) also names replay limits for one-shot streams. These guides do not complete later Hashing, Greedy or other source occurrences.


## A contiguous maximum needs an eligible history

[Maximum Subarray Sum](04-arrays/notes/12-maximum-subarray-sum.md) keeps original order. On [5,4,-1,7,8], dropping -1 would skip a position; the legal winner keeps it and sums to 23. [Kadane](patterns/kadane.md) compares a fresh singleton with the strongest previous ending range. Best ending here and best anywhere are different states. Restarting a zero sum can lose the earlier-start tie even when the returned sum stays correct.

[Prefix Sum](patterns/prefix-sum.md) rewrites [a,b) as P[b]-P[a]. Only a strictly earlier boundary is eligible. On [-7], updating the minimum first subtracts the current prefix from itself and invents an empty zero answer. On [4,-9,7,-1,7], keeping prefix -5 at boundary 2 gives sum 13 at end 5. Equal minima retain their earlier boundary. Stored prefix queries and a complete maximum search have separate costs; an all-pairs search remains quadratic.

A signed sum has no automatic expand/shrink validity condition, so contiguity alone does not justify a sliding window. For [circular maximum sums](problem-sets/maximum-sum-circular-subarray.md), use each physical position at most once and guard against removing the whole array as a minimum complement. On [-3,-2,-3], zero is empty and -2 is the legal answer. The [comparison](comparisons/kadane-vs-prefix-minimum.md) also separates exact-target, fixed-length and maximum-product questions, which need different summaries and later source reviews.


## An exact count needs all matching earlier prefixes

On [1,-1,0] with target zero, the [exact-target count](04-arrays/notes/13-subarray-sum-equals-k.md) is three. The prefix boundaries are 0,1,0,0. At the last boundary, two earlier zero prefixes represent two different starts. A set would retain only one key and lose one answer. An earliest-position map answers a different question about length. A prefix minimum answers a different question about the greatest sum. Start by naming the requested output, then keep the smallest summary that still preserves it.

[Prefix Sum + HashMap](patterns/prefix-sum-frequency-map.md) queries P[right]-k before recording P[right]. At k=0, reversing that order creates an empty range. Seed P[0]=0 once so a range may start at index zero. On [3,-2] with target one, a nonnegative window rule would throw away the valid start after reading three. Signed inputs do not provide its monotonicity. The [comparison](comparisons/prefix-minimum-vs-prefix-frequency.md) connects these choices without treating every prefix problem as one template.

The [binary practice](problem-sets/binary-subarrays-with-sum.md) retains the same prefix identity but permits dense indexing because every prefix is in 0..n. Its at-most difference is a separate proof. Five zeros contain fifteen nonempty target-zero ranges, so one equality per ending boundary is not enough. Neither binary extension completes the separate longest-range row or licenses a window on arbitrary signed values.


## Longest still needs a validity predicate

For [0,1,0], an exact sum-one range has length three, equal zero/one counts permit length two, a zero-flip budget permits length one and a one-flip budget permits length two. The [worked example](worked-examples/recognise-longest-range-contract.md) changes the contract, not the input. The word longest names the objective but does not define validity.

For signed exact sums, [earliest prefixes](patterns/earliest-prefix-boundary.md) retain the greatest distance to any future matching end. For nonnegative exact sums, a [conditional window](patterns/monotone-valid-window.md) can discard an overshot start permanently, but must retain zeros on equality. On [3,-2], target one, the signed repair breaks that discard proof. Equal binary counts become repeated transformed balance; an at-most-zero budget instead restores a monotone inequality. The [comparison](comparisons/longest-window-vs-earliest-prefix.md) keeps these reasons separate. This locally reviewed checkpoint does not finish later dedicated window, hashing or prefix-sum rows.


## A pair is not a range

For [Pair Sum](04-arrays/notes/15-pair-sum.md), choose two distinct positions and name the index convention. [Earlier-value lookup](patterns/earlier-value-complement.md) stores an earlier individual element and its original position, not a prefix aggregate. On sorted input, the [existing two-pointer guide](patterns/two-pointers.md) proves an endpoint impossible with every remaining partner. On unsorted [1,9,2,6], target eight, a blind inward walk drops the six while its valid partner two remains. The [worked example](worked-examples/pair-sum-order-and-identity.md) derives the failure, and the [comparison](comparisons/pair-two-pointers-vs-hashmap.md) accounts for identity, space and sorting preparation.

[1,2,3,4], target five, also shows why a first map hit (1,2) differs from lexicographic nested order (0,3). Both are valid for any-pair output. This locally reviewed source row reuses the existing Two Sum practice unchanged; neither reuse nor a new guide completes later dedicated Hashing, Two Pointers or Three Sum rows.


## Three selected positions, not a contiguous interval

[Three Sum](04-arrays/notes/16-three-sum.md) starts by fixing the earliest sorted position. Two remaining values form a pair search in its suffix. Ordering makes strict endpoint discards safe. The [dedicated guide](patterns/fixed-anchor-pair-search.md) derives that proof and its template. Equal-valued positions remain available; do not turn the array into a set first. For [0,0,0,0], value-only output contains one triple while index enumeration contains four. Unique-value duplicate skips cannot be copied into an all-index-combinations solution. For closest output, record the inspected boundary before discarding; equality may return immediately, but one improvement may not. Only 04.16 adds local reviewed coverage, now 55/784. Its private publication and exact CI remain separate gates. Later Four Sum remains unfinished.


## Four selected positions: ask which output first

[Four Sum](04-arrays/notes/17-four-sum.md) chooses two anchors and reduces the suffix to an ordered pair frontier. The [guide](patterns/two-anchors-pair-frontier.md) proves why left or right can be discarded and why the second-anchor duplicate rule resets for each first anchor. Four equal values may be necessary. Sorting values does not preserve original positions. For any original-index witness, a query-before-insert pair map gives temporal disjointness. For four independent arrays, pair frequencies count multiplicity instead. A single stored pair per sum cannot enumerate every value answer. Only 04.17 adds local reviewed coverage, now 56/784 reviewed and 728 unfinished. Private publication, backup and exact CI remain pending; later rows stay unfinished.


## All factors except this position

If each output keeps every other input position, split its factors into exclusive left and right summaries. [Prefix Product + Suffix Product](patterns/exclusive-product-sweeps.md) avoids repeated multiplication and does not need division, sortedness or positive signs. [Product Except Self](04-arrays/notes/18-product-except-self.md) compares exact arithmetic, checked bounded-int products and the modular matrix transfer. For zeros or a composite modulus, division is not a safe replacement. Input updates and streamed last-k queries add different conditions. Only original 04.18 adds local reviewed coverage, now 57/784 reviewed, 727 unfinished. Later 11.05 remains unfinished.


## Immediate next arrangement of the same items

If order is lexicographic and the result must be the immediate next permutation, preserve the longest possible prefix. [Pivot Finding](patterns/rightmost-pivot-finding.md) locates the rightmost ascent before a maximal non-increasing suffix. [Reverse Suffix](patterns/reverse-nonincreasing-suffix.md) makes the remainder minimum after the least strict increase. [Next Permutation](04-arrays/notes/19-next-permutation.md) proves why the rightmost equal successor copy matters. This is not next greater element at each position, random shuffling or direct kth-permutation ranking. Decide wrap versus absence before selecting the adapter. Only original 04.19 adds local reviewed coverage, now 58/784 reviewed and 726 unfinished. Later source occurrences remain unfinished.


## Three ordered categories, not general sorting

If every item belongs to exactly one of three ordered classes and within-group order is free, [Dutch National Flag](patterns/dutch-national-flag-regions.md) keeps known low/middle/high regions around an unknown region. [Three Pointers](patterns/three-pointers-classification.md) derives movement from those regions: a high swap imports unknown data, so scan stays. [The color note](04-arrays/notes/20-sort-0s-1s-and-2s.md) separates scalar count/rewrite, promised classification, checked validation and stable tagged output. A pivot partition does not sort its outer groups. Binary parity needs a simpler prefix boundary. Three indices in Three Sum or a window do not establish this invariant. Only original 04.20 adds local reviewed coverage, not later pattern occurrences.


## Two sorted streams, then output ownership

Two sorted input runs suggest [ordered co-traversal](patterns/two-pointer-ordered-merge.md), not automatically opposite-end pair search. Fresh output takes the smaller head. When the first array owns a spare tail, [Reverse Merge](patterns/reverse-merge-spare-tail.md) takes the larger tail without destroying unread input. Equal-key stability follows output direction. [Compare the contracts](comparisons/forward-merge-vs-backward-merge.md). If equal ids must be combined, consume both and emit one sum. Ordinary multiset merge keeps both occurrences. [The source note](04-arrays/notes/21-merge-sorted-arrays.md) covers only 04.21; no later occurrence gains coverage.


## Prices do not choose the trading contract

Before [Stock Buy & Sell](04-arrays/notes/22-stock-buy-and-sell.md), count allowed trades and check fees, cooldown and share limits. One earlier buy uses [minimum tracking](patterns/minimum-price-tracking.md). Unlimited fee-free trades permit [positive daily rises](patterns/stock-positive-rises-greedy.md). Coupled choices use [state DP](patterns/stock-cash-hold-state-dp.md). The [cooldown trace](worked-examples/stock-cooldown-ready-sold.md) splits ready from sold-today. Do not sort away chronological order or turn one transaction into unlimited trading. Only source row 04.22 is locally reviewed; later Greedy and DP occurrences gain no coverage from these guides.


## Boundary evidence chooses the rainwater method

For [Trapping Rain Water](04-arrays/notes/23-trapping-rain-water.md), first establish fixed positions, unit widths and nonnegative heights. [Prefix/suffix maxima](patterns/prefix-suffix-maximum.md) give an independent cap per column. [Processed-max two pointers](patterns/rainwater-two-pointers.md) settle the smaller certified side without saving all caps. A [monotonic stack](patterns/monotonic-stack-basins.md) delays a basin until a right wall closes a new horizontal layer. This is not the endpoint-pair area objective of Container With Most Water. A first-warmer stack returns future distances and uses a different pop meaning. The [comparison](comparisons/rainwater-columns-vs-layers.md) names the output and memory needs before selecting a method. Only 04.23 is locally reviewed; later source rows gain no coverage.


## One endpoint caps every remaining container partner

For [Container With Most Water](04-arrays/notes/24-container-with-most-water.md), name the output before choosing the loop. It is maximum pair area, not summed trapped volume. [Opposite-Direction Two Pointers](patterns/opposite-endpoint-container.md) measures the widest remaining pair, then removes a shorter endpoint because every closer partner has no larger cap and smaller width. Nonnegative heights matter; sorted heights are not required and sorting changes positions. Equal endpoints can both move after measurement, but this preserves one best area rather than every tied witness. The [comparison](comparisons/container-vs-trapped-rain-water.md) separates endpoint-family deletion from per-column finalization. Only 04.24 adds local reviewed coverage; later source occurrences gain no coverage.


## A negative multiplier can make the old minimum useful

For [Maximum Product Subarray](04-arrays/notes/25-maximum-product-subarray.md), the states are products of nonempty contiguous ranges ending at one position. [Running maximum and minimum](patterns/running-product-extrema.md) retains both because negative multiplication reverses their order. Compare the current value alone with both old-state extensions before assigning either state. Keep a separate global best. Zero is a value candidate, not an empty identity. An earliest-start witness needs a special zero rule even when the value recurrence does not. The [comparison](comparisons/product-extrema-vs-sum-and-prefix.md) explains why maximum-sum Kadane needs different state and why integer prefix/suffix scanning does not extend unchanged to fractions. Only 04.25 adds local reviewed coverage; later source rows gain no coverage.


## A grid order needs its own coordinate contract

For [Matrix Traversal](04-arrays/notes/26-matrix-traversal.md), first decide what makes one position legal and which position comes next. [Nested grid scans](patterns/nested-grid-scans.md) fix one coordinate while changing the other. A column scan needs a position in every visited row. [Boundary Simulation](patterns/shrinking-grid-boundaries.md) works when completed outside strips leave one unvisited rectangle. Obstacles can break that condition. A visited table is a useful direct baseline, not an exponential search. The [comparison](comparisons/grid-scans-vs-boundary-simulation.md) separates visit order from retained state and returned output. Only 04.26 adds local reviewed coverage; later source rows gain no coverage.


## A spiral picture does not choose its state

For [Spiral Matrix](04-arrays/notes/27-spiral-matrix.md), check the start, direction, whether movement may leave the grid and what output contains. A full outside side that retires leaves a rectangular remainder, so [four bounds](patterns/four-boundary-traversal.md) can replace a visited table. Reading values and writing a fresh layout share that coordinate order but differ in ownership. An interior-start walk that continues outside needs expanding leg lengths instead. [The comparison](comparisons/shrinking-vs-expanding-spirals.md) separates these models and their costs. Only 04.27 adds new locally reviewed coverage. Atlas is locally 66/784 reviewed, 718 unfinished. Private publication and exact-head CI remain separate gates.


## Derive the destination before choosing swaps

For [Matrix Rotation](04-arrays/notes/28-matrix-rotation.md), source (r,c) must move to (c,n-1-r). [Transpose and reverse](patterns/transpose-and-reverse.md) composes two reflections. [Four-cell layers](patterns/layer-by-layer-rotation.md) chooses one representative from each disjoint cycle. Both proofs require a square and independent writable rows. A fresh rectangular copy and a read-only orientation decision have different ownership contracts. A library view can share backing data instead. Only 04.28 is newly registered locally. Later source rows remain unfinished.


## Ask which unseen cells one comparison can exclude

For [Search in Matrix](04-arrays/notes/29-search-in-matrix.md), first distinguish a total reading order from order along two axes. [Virtual binary search](patterns/virtual-row-major-binary-search.md) needs row-boundary order as well as sorted rows. [Staircase elimination](patterns/staircase-rectangle-elimination.md) needs sorted rows and columns, and can keep overlapping row ranges. Sorted rows alone permit independent row searches. With no order, scan. A logarithmic expression is not a correctness proof, and shape validation is not free. Only 04.29 is newly reviewed and registered locally. Private publication, backup and exact-head CI remain separate gates.


## Ask whether the rectangle coordinates are given

For [2D Subarray Problems](04-arrays/notes/30-2d-subarray-problems.md), distinguish answering a supplied region from searching all regions. Many static sum queries suggest [2D Prefix Sum](patterns/2d-prefix-sum.md). Target counting suggests [Row Compression](patterns/row-compression.md) plus earlier prefix frequencies when signed values are allowed. A maximum-sum objective needs a different inner solver. A set cannot preserve multiplicity, and signed sum windows need a monotonicity argument they do not have here. Only 04.30 is newly reviewed and registered locally. Private publication, backup and exact-head CI remain separate gates.
