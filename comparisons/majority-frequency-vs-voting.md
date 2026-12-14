# Exact Frequencies vs Majority Candidates

Both approaches inspect values and keep summary state. Their summaries answer different questions. Exact frequency counting knows how many times each stored value occurred. Voting knows which values could still cross a particular strict threshold after conceptual cancellation. Confusing those meanings is the main source of incorrect shortcuts.

## Start with the requested answer

For strict majority, at most one value occurs more than half the input. One candidate can be enough, provided it is verified when existence is not promised. For more than n/3, at most two values qualify and two candidates are needed. For a complete histogram or a mode with arbitrary small frequency, those candidate bounds do not preserve enough information.

On `[1,1,2,3,4]`, exact counts say one appears twice and each other value once. One is the unique mode, but no strict majority exists. One-candidate voting can finish with four. That is a valid possible-majority summary because neither four nor any other value is a majority. It is not a valid mode answer.

## Repeated rescanning

The simplest method proposes each input value and counts it with another complete scan. It uses constant auxiliary storage and makes correctness easy to inspect. Worst-case work is O(n squared). A majority encountered first permits one complete scan, but that best case does not remove the quadratic worst case.

For an n/3 result, scan candidates and add qualifying values only once. There are at most two outputs, so checking whether a candidate is already in the result costs bounded work. A no-answer or late-answer input can still trigger quadratic rescanning. This is a reference baseline, not a large-input recommendation.

## Exact map counts

A HashMap records exact prefix multiplicities under arbitrary signed int keys. A strict-majority method may return when a count exceeds original n/2. A method selecting several n/3 values can build the complete table and select final qualifying entries.

Expected time is O(n) under suitable hash dispersion, and auxiliary storage is O(d) distinct-key entries plus capacity. Iteration over entries depends on capacity plus size; the implementations use a default-growing map and account for that storage. Sorting at most two selected outputs is bounded work, not sorting every key.

The map is the clearer choice when exact counts are themselves useful or the threshold is not one of the fixed bounded-candidate cases taught here. Its limitation is memory. It can retain many distinct keys even when the answer is absent. A set saves counts by discarding required information, so it is not a valid replacement.

## One candidate and pair cancellation

Boyer-Moore removes unequal pairs conceptually. The processed input becomes removed unequal pairs plus residual copies of one candidate. A real strict majority survives every removal. Thus any original majority must be the final live candidate.

The candidate need not qualify. `[1,2,3]` leaves a possible three, but three has one copy out of three. Verification rejects it. For replayable input, candidate generation and recount together take O(n) time and O(1) auxiliary words. A guaranteed-majority problem can omit the verification in a minimal specialized implementation, but our general helper does not rely on that promise.

Balance is not original frequency. On `[2,2,1,1,1,2,2]`, final balance is one while two occurs four times. Reading balance as count would reject a genuine majority. A final zero balance is different: the full input consists of unequal pairs, which already excludes a strict majority.

## Two candidates and triple cancellation

For a strict n/3 threshold, remove triples of three distinct values and keep at most two live candidates. Each real qualifier survives. Match both live candidates before filling a vacancy so the two live values remain distinct. Only then can a decrement event be justified as removing three distinct items.

Recount both survivors with fresh counters and the original n/3 threshold. Return each qualifying value once. This takes O(n) time and O(1) auxiliary words, with at most two returned values. It does not solve arbitrary top-two-frequency output or arbitrary-k heavy hitters at constant update cost.

## Domain and ownership

All compared helpers accept arbitrary int values and leave the input unchanged. Null is rejected. Empty input returns no strict majority or a fresh empty n/3 result, labelled helper extensions where official exercises require nonempty input. Signed extrema are ordinary values. Neither zero nor minus one is a safe missing sentinel.

A direct-address frequency array requires an explicit small dense domain. Its O(D) initialization and space can exceed the cost of traversing n positions. Sorting can also expose frequency runs, but sorting the caller's array changes ownership. Sorting a copy preserves ownership and adds copy storage. Neither is silently substituted for the documented read-only voting/map methods.

## Choosing by the actual constraint

If the request is a complete histogram, use exact counts. If it asks for one strict majority and allows O(d) memory, exact counting is direct. If it asks for one strict majority with constant extra storage, choose pair cancellation and verify unless existence is guaranteed. If it asks for every value above n/3 with constant extra storage, use two candidates, distinct triples and verification.

If the input is a one-shot stream, ask whether it can be replayed and whether majority existence is promised. An unverified candidate summary is not a complete absence detector. Storing all original values to enable verification changes the memory model. Do not hide that cost behind the streaming label.

When the integer domain is small and known, compare dense frequency counters with a sparse map. When it is sparse or spans arbitrary signed values, do not allocate between the smallest and largest sample values without checked width and a practical bound.

## A counterexample-driven check

Use `[1,1,2,2]` to distinguish strict greater-than from greater-or-equal. Use `[1,2,3]` to distinguish survivor from verified answer. Use `[1,1,2,3,4]` to distinguish majority from mode. Use `[1,2]` to prove that one candidate is insufficient for n/3. Use `[1,1,2,2,3,3]` to reject exact thirds.

Then inspect the data structures. What does one counter mean? Are candidate slots live or stale? Are values distinct before cancellation? Which original copies are included in verification? Is the denominator the original length? Does a changed output list affect another invocation or the input? These questions settle correctness more reliably than recognizing a familiar method name.

![Diagram: majority selection](diagrams/majority-selection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Name the requested frequency output"] --> B["Every exact count or arbitrary mode: keep exact frequencies"]
 B --> C["Only strict n / 2: one possible candidate"]
 C --> D["Only strict n / 3: at most two possible candidates"]
 D --> E["Candidate method needs original verification unless existence suffices"]
 E --> F["One-shot input: replay and storage contract matter"]
```

</details>

[Editable diagram source](diagrams/majority-selection.mmd).

## Related teaching and practices

[Boyer-Moore voting](../patterns/boyer-moore-voting.md), [Frequency Counting](../patterns/frequency-counting.md) and [Two-Candidate Cancellation](../patterns/misra-gries-two-candidates.md) have separate tested templates, proofs and diagrams. [Majority Element](../04-arrays/notes/11-majority-element.md) links the two original source mappings. The Easy [169 practice](../problem-sets/majority-element.md) guarantees a majority. The Medium [229 practice](../problem-sets/majority-element-ii.md) does not guarantee a qualifying value.

[Recognition guide](../PATTERN-RECOGNITION.md) | [Arrays](../04-arrays/README.md) | [Repository root](../README.md)

## Sources

- https://www.cs.utexas.edu/~misra/Notes.dir/HeavyHitters.pdf
- https://www.cs.rug.nl/~wim/pub/whh348.pdf
- https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashMap.html
- https://leetcode.com/problems/majority-element/description/
- https://leetcode.com/problems/majority-element-ii/description/
