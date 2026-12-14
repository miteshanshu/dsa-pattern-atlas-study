# The gap can mean scratch, a candidate window or relative distance

[Two pointers chapter](../README.md) | [Repository](../../README.md)

## Shared travel is not a shared state

Same-direction cursors advance their traversal progress. Array positions may increase monotonically; successor IDs need not increase and may cycle. That is the shared shape. It says little about which values can be overwritten, whether a candidate is valid or why a repeated node proves a cycle. I choose from the state and movement proof, not from the pointer names.

### Read-write compaction

The prefix before write is final output. The inspected gap before read is reusable space. The unread suffix must stay unchanged. A retained value commits one output cell. This fits stable removal and nonexpanding encodings. It is O(n) time with O(1) auxiliary space when each item and emitted unit costs constant work. It does not maintain a current subarray answer and does not preserve discarded values.

### Slow-fast orbit

Both cursors repeatedly follow one successor. The distance difference modulo a cycle length explains meeting. There is no output prefix and no scratch gap. Prevalidated orbit detection uses O(r) time and O(1) space; validating an n-entry table first costs O(n). This fits repeated-state detection in a deterministic orbit, not arbitrary graph exploration.

### Forward sliding window

[left, right] is a current contiguous candidate. Counts or aggregates represent its interior. Expansion and contraction must update those counts. In [Minimum Window 76](../solutions/window-76.md), adding cannot remove required occurrences. While all multiplicities are covered, remove left only after recording the candidate. At the first missing required occurrence, stop shrinking. This is different from longest-valid-window loops that shrink while invalid. Both boundaries move at most n times; with fixed-alphabet counts, time is O(n+m), not because nested loops are automatically cheap.

### Merge readers and opposite ends

Two independent readers can select the smaller current sorted value into a separate output. Their indices do not bound one scratch gap. Opposite ends instead retire candidates or settle destinations. Neither sortedness nor space guarantees transfer just because another two-pointer method had them. See the previous [convergence note](../notes/01-opposite-direction-two-pointers.md).

## Failure examples and costs

Filtering[7, 4, 7, 5] can overwrite slot 0 after reading slot 1. A window cannot discard slot 0 merely because right advanced: its required count may still matter. Floyd may revisit the same ID many times before meeting, while a stable array reader never revisits an original input cell. Expanding x to xx in[x, a] can destroy unread a even with a write index that started behind read. Subarray sums with arbitrary negative values do not support the usual positive-sum shrink rule.

Hash counting can help unsorted global deduplication, but uses storage and a different output rule. A visited set makes cycle detection simpler and can recover the path, but retains IDs. A fresh output buffer handles expansion safely, at O(output length) space. These are legitimate choices when their tradeoffs fit the task.

## Decision and revision

Ask whether the state is a finalized prefix, a live candidate, one successor orbit or two independent inputs. Then state a preservation invariant and a decreasing or bounded movement measure. Finally count validation, per-step updates and output allocation. The [practice route](../problem-sets/forward-practice.md) deliberately crosses these states so the label cannot replace the proof.

For an interview, explain why compaction's write<=read proof says nothing about 76 validity. Why does Floyd need identity? Why is a two-loop O(n) proof about total boundary movement? What extra condition makes forward expansion safe? Give one task where an allocated baseline is preferable because input must remain unchanged.

## Visual contract

![Diagram: forward-state-contracts](../diagrams/forward-state-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph A[Alternative: compaction]
 A1[Final output prefix] --> A2[Safe consumed-cell writes]
 end
 subgraph B[Alternative: orbit]
 B1[One deterministic successor] --> B2[Relative speed modulo cycle]
 end
 subgraph C[Alternative: window]
 C1[Live contiguous candidate] --> C2[Counts justify boundary moves]
 end
 subgraph D[Alternative: merge]
 D1[Two independent sorted inputs] --> D2[Choose next output value]
 end
 A2 ~~~ B1
 B2 ~~~ C1
 C2 ~~~ D1
```

</details>

[Editable diagram file](../diagrams/forward-state-contracts.mmd)
