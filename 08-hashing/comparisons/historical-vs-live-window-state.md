# Historical positions versus live frequencies

[Hashing](../README.md) | [Repository root](../../README.md)

## Same boundary goal, different stored facts

Both methods find the earliest valid start for every right endpoint. Their maps answer different questions. Latest positions ask where the incoming token last appeared in the processed prefix. Live counts ask how many copies currently belong to the selected range. Exchanging one method's update rule with the other's state meaning is a correctness bug.

![Diagram: Historical positions versus live frequencies](../diagrams/historical-vs-live-window-state.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 subgraph L["Latest positions after abba"]
 a["a at 3, b at 2<br/>left boundary 2"]
 end
 subgraph F["Live frequencies after abba"]
 b["b count 1, a count 1<br/>range indices 2 through 3"]
 end
 subgraph X["After more unique input"]
 c["History may retain expired keys<br/>live map must remove zero keys"]
 end
 L ~~~ F
 F ~~~ X
```

</details>

[Editable source](../diagrams/historical-vs-live-window-state.mmd).

- Latest positions map each token to its latest processed position. Expired tokens may remain. Repair jumps past an in-window previous copy. State grows with different tokens in the prefix.
- Live frequencies map each token to its positive live count. Expired copies must leave and zero keys must be removed. Repair expires positions until valid. State grows with different tokens in the current range.
- Latest positions suit a direct repeat boundary. Live frequencies extend more naturally to distinct-token or multiplicity budgets.

After ` abca`, latest history is a:3, b:1, c:2 and left 1. Both maps currently have 3 keys. Now append ` d`, then another ` d`:left becomes 5 and live content is only ` d`. Latest history still has a, b, c, d. Its size 4 is not the live distinct count 1. The live frequency map must now contain only d:1. This trace makes the storage distinction visible even when ` abba` happens to leave the same keys in both maps.

## Choosing an implementation

I choose latest positions for direct uniqueness repair and constant work per incoming item. I choose live frequencies when another part of the question needs actual current counts. A set also works for strict uniqueness if I repeatedly remove expired tokens; it cannot directly retain multiplicities for an at-most-k-distinct window. A fresh set per start is simpler to reason about but repeats overlap work.

Expected O(n) time for both optimised methods assumes normal hash-operation costs. Live expiry is amortized, not one removal per arrival. Prefix history retains O(d_prefix) keys, while live counts retain O(d_live). Both have O(min(n, U)) worst-case bounds. A fixed UTF-16 table trades domain-sized memory for direct indexing. Integer values cannot index that table safely, and decoded points require a larger domain. Ordered maps give O(n log(d+1)) time and do not make contiguity depend on sorted order: the original positions still determine the window.

Sorting the input is not another equivalent optimisation because it changes which positions are adjacent. A subsequence DP solves a different selection rule. Arbitrary signed sums may need prefix states. Minimum-covering substrings use deficits and a shortest-valid objective. Compare the [repair proof](../patterns/live-frequency-repair.md), [jump proof](../patterns/latest-occurrence-boundary.md), [offset contract](decoded-window-boundaries.md) and [three practice objectives](../problem-sets/unique-range-practice.md).

For revision, choose the invariant before choosing a container. Explain why zero removal is required in one map and irrelevant in the other. Then trace ` abcadd` and check that the live range is only the final d, despite four historical keys.
