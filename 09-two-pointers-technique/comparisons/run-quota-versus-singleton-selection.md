# Run quota, singleton selection and window state

The phrase remove duplicates hides two separate decisions. A quota decides how many members of each group may remain. Singleton selection rejects the whole group when its original size exceeds one. Both produce stable subsequences, but their decisions become final at different times.

![Diagram: Run quota, singleton selection and window state](../diagrams/run-quota-versus-singleton-selection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart LR
 A["Choose by output contract"]
 A --> B["Quota c: retained output"]
 A --> C["Singletons: run length"]
 A --> D["Window: range counts"]
```

</details>

[Editable source](../diagrams/run-quota-versus-singleton-selection.mmd).

## Shared storage, different evidence

For sorted [1,1,2,3,3], a quota of 1 gives [1,2,3]. Singleton selection gives [2]. Both can use O(n) time and O(1) auxiliary state while returning a logical prefix. Quota can accept its first permitted member immediately because no later duplicate revokes that choice. Singleton selection must wait until the run ends because a second member invalidates the whole run.

The quota test uses retained output. The singleton test uses original run length. Neither needs a set on sorted input. A set on unsorted data can keep one first occurrence, but it cannot by itself decide which values occurred exactly once. That requires frequency knowledge. Sorting first is another choice only if changing order and its cost are acceptable. This checked library does not silently sort.

## What fast and slow mean here

In array compaction, read discovers input and write marks the committed prefix. They may both advance, or only read advances. In [83](../solutions/keep-one-83.md), a retained node scans ahead over equal successors and reconnects to the next run. In [82](../solutions/singletons-82.md), previous is the retained predecessor while read closes each run. An entire repeated head run can disappear, so a dummy predecessor is useful.

Floyd has different evidence. Its pointers follow the same next function at different rates to establish a cycle or its entry. Sorting and output prefix ownership are irrelevant there. Calling a read/write loop Floyd because it has two pointers loses the proof.

## Why Minimum Window Substring is a contrast

[Hard 76](https://leetcode.com/problems/minimum-window-substring/) needs the shortest contiguous substring covering every target occurrence. For s="a", t="aa", no answer exists. Keeping one of each character would destroy the target multiplicity requirement. The window must retain counts, expand right until coverage is met, then shrink left while valid. It returns a substring, not a compacted prefix, and its left boundary can invalidate a candidate.

Use the existing [complete window solution](../solutions/window-76.md) unchanged. It practises frequency deficits and range validity. It is not a Hard deduplication task and not evidence that compaction can solve every forward-pointer problem.

## Complexity and choice

Repeated shifting is O(n squared) worst-case and O(1) auxiliary space. Buffering accepted run values is O(n) time and O(n) storage. Checked in-place quota and singleton scans are O(n) time and O(1) auxiliary state. Sortedness validation is a full linear pass before writes. Native linked-run solutions visit each node once with O(1) extra state; their judge input is already sorted and acyclic. A bounded-alphabet window also uses linear scanning, but has frequency state and a different correctness condition.

Choose by the question, not by matching two moving variables. Ask whether output is a subsequence or an interval, whether repeated groups keep representatives or vanish, whether original ordering is guaranteed, and whether the destination may alias the source. The [ledger](../worked-examples/run-retention-ledger.md) shows the actual commits and the [practice route](../problem-sets/run-deduplication-practice.md) supplies verified contracts.

## Interview checks

Can singleton selection emit at the first member? Not without a later undo or delayed decision. Can quota use input [read-c]? Not as its general retained-output rule because rejected input must not consume quota. Does an adjacent-run filter establish global uniqueness on unsorted input? No, separated equal values remain separate runs. Does similar O(n) time mean two methods are interchangeable? No. Their outputs, preconditions and state evidence differ.

[Chapter](../README.md) | [Repository](../../README.md)
