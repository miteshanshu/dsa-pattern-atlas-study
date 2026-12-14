# Run deduplication practice with honest transfer boundaries

I start with the official output rule, not the problem difficulty. The direct array problems keep a logical prefix. The linked-list transfers change next links. The Hard contrast keeps a contiguous interval with required multiplicities. These are verified problem references, not personal solved claims or online verdicts.

![Diagram: Run deduplication practice with honest transfer boundaries](../diagrams/run-deduplication-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart LR
 A["Direct sorted-array practice"] --> B["26 keep one; 80 keep two"]
 C["Linked-node transfer"] --> D["83 keep one; 82 singletons"]
 E["Hard76 contrast"] --> F["Minimum interval; counts, not compaction"]
```

</details>

[Editable source](../diagrams/run-deduplication-practice.mmd).

## Easy 26, Remove Duplicates from Sorted Array

[Official problem](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) guarantees nondecreasing input, length 1..30000 and values -100..100. Return the count of unique values and put them in the first k slots. The remaining suffix is ignored. The [existing native solution](../../problem-sets/remove-duplicates-from-sorted-array.md) remains unchanged. The new whole-array library extends this judge domain to empty input and checked rejection; that is a library choice, not an official constraint.

<details><summary>Hint 1, name the result</summary>

The array does not shrink. Which prefix is judged and what does the returned k mean?

</details>

<details><summary>Hint 2, use sorted groups</summary>

Every equal value belongs to one run. The last retained value tells whether this original item begins a new output value.

</details>

<details><summary>Hint 3, protect unread input</summary>

Save the current item, compare with the retained prefix and write no later than read. A rejection advances only read.

</details>

## Medium 80, Remove Duplicates from Sorted Array II

[Official problem](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/) permits at most two occurrences of each sorted value. It requires an in-place prefix and O(1) extra memory, length 1..30000 and values -10000..10000. Reuse the [earlier Arrays lesson and tested practice](../../04-arrays/notes/08-remove-duplicates.md) unchanged. Quota 2 retains a repeated value twice; it does not discard the whole repeated run.

<details><summary>Hint 1, count accepted copies</summary>

Rejected original occurrences must not use another output allowance slot.

</details>

<details><summary>Hint 2, compare with output</summary>

Once two items have been retained, look two retained positions behind the next output slot.

</details>

<details><summary>Hint 3, guard before indexing</summary>

Accept when write<2 or current differs from nums [write -2]. Short-circuit the first condition before accessing the array.

</details>

## Easy 83, Remove Duplicates from Sorted List

[Official problem](https://leetcode.com/problems/remove-duplicates-from-sorted-list/) returns one node per sorted value. It permits 0..300 nodes, values -100..100, and guarantees sorted order. The [new original solution](../solutions/keep-one-83.md) keeps the first node of each run and reconnects it to the next run. Tests check retained object identity and exact links.

<details><summary>Hint 1, keep the representative</summary>

For named objects A1(1), A2(1), B(2), which node can represent the first run without allocating a replacement?

</details>

<details><summary>Hint 2, discover the next group</summary>

Scan successors until their value differs from the retained node's value or null is reached.

</details>

<details><summary>Hint 3, reconnect once per run</summary>

Point the retained node at that next group, then move the retained cursor there. The result head need not change.

</details>

## Medium 82, Remove Duplicates from Sorted List II

[Official problem](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/) removes every node whose value was repeated in the original sorted list. It has 0..300 nodes and values -100..100. The [new original solution](../solutions/singletons-82.md) waits for each run to close. A dummy predecessor handles a repeated run at the original head.

<details><summary>Hint 1, compare output contracts</summary>

For [1,1,2,3,3],83 returns [1,2,3], but 82 returns [2]. Keeping one representative is wrong here.

</details>

<details><summary>Hint 2, remember the retained predecessor</summary>

When a run is rejected, the last retained predecessor must bypass the entire run. It must not advance into a removed node.

</details>

<details><summary>Hint 3, decide by node identity</summary>

Save start, advance read to the last equal node and save after=read.next. start==read identifies a singleton. Otherwise previous.next=after. Continue from after.

</details>

## Hard 76, Minimum Window Substring, a deliberate contrast

[Official problem](https://leetcode.com/problems/minimum-window-substring/) asks for the shortest substring containing every occurrence of the target. Both strings have length 1..100000 and contain English uppercase/lowercase letters. Reuse the [existing complete solution](../solutions/window-76.md) unchanged. It is not a duplicate-removal problem. An answer must remain contiguous, and repeated target characters still count.

<details><summary>Hint 1, reject compaction</summary>

On s="a", t="aa", keeping one of each target letter does not establish coverage.

</details>

<details><summary>Hint 2, retain deficits</summary>

Track how many required character occurrences are still missing as the right boundary expands.

</details>

<details><summary>Hint 3, shrink only while valid</summary>

Record a valid candidate before removing left. Keep shrinking only while all target multiplicities are covered.

</details>

## Local evidence

The core passes 36188 independent frequency-oracle cases, including every nondecreasing five-value array through length 12 and 30000 seeded random arrays with full-int cases. Each new native linked-list solution passes 36195 frequency/identity cases, including 30000 official-domain random lists, both of its official examples, empty input and 200000-node stress extensions beyond the official limit. Retained nodes, values, order, exact successor links and null termination are checked. Ten new JUnit methods repeat core/native checks and readable edge fixtures. Full-project validations are reported separately after they run.

Before coding, state whether repeated groups keep representatives or disappear, whether k is a count, whether caller storage may change, and why the next pointer or index movement is safe. The [comparison](../comparisons/run-quota-versus-singleton-selection.md) separates output compaction from window and Floyd state.

[Chapter](../README.md) | [Repository](../../README.md)
