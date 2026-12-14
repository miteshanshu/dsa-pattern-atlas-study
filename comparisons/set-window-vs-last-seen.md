# Set repair or last-seen jump

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## The shared objective

Both methods find a longest contiguous all-distinct range. Both keep a forward-only left boundary and scan right once. Their results match under the same UTF-16 equality and earliest-tie contract. Their state means different things.

![Diagram: set window vs last seen](../05-strings/diagrams/set-window-vs-last-seen.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Need distinct contiguous range] --> B{Need exact live membership?}
 B -->|Yes| C[Set and repeated removal]
 B -->|No| D{Know latest positions?}
 D -->|Yes| E[Map and forward jump]
 D -->|No| C
 C --> F[Each value enters and leaves once]
 E --> G[Historical keys stay in map]
```

</details>

[Editable source](../05-strings/diagrams/set-window-vs-last-seen.mmd).

## What remains in memory

The [set method](../patterns/distinct-window-set.md) contains exactly the current range's membership. Repair removes expired units one by one. The [map method](../patterns/last-seen-window-jump.md) contains latest positions from the whole prefix. Repair jumps left and leaves old keys in the map. A historical key is harmless only because its saved index is compared against left.

For `abcabc`, the set method removes an old a before adding the new a, then repeats for b and c. The map changes the same left boundary to 1, then 2, then 3. Both keep earliest best `abc`. The map avoids explicit removal; it does not avoid the need to prove that every skipped start is invalid.

## Choose by the state you need

If another part of the algorithm needs exact live membership, the set representation is direct. If latest positions are useful and only the repaired boundary is needed, the map jump is compact. Both use expected O(n) total time under hashing assumptions and O(min(n,U)) worst-case auxiliary storage. The set can hold fewer entries than the historical map on a particular input, but neither has a smaller asymptotic worst-case bound here.

A set has a nested loop, yet every position leaves once. The map has a single visible loop, yet hashing and retained keys still cost memory. Counting loops in the source is not a complexity proof. Both return O(1)-size offsets. Copying the selected text adds output storage to either method.

## Concrete failure cases

Using one removal instead of a while fails when the repeated unit is not the leftmost one, as in `abcb`. Assigning map left without max fails on `abba`. Forgetting set removal leaves stale presence. Iterating either hash structure cannot reconstruct input order. Resetting everything after a repeat loses overlap, as in `dvdf`.

A frequency map is different from a last-position map. At-most-k-distinct ranges need counts that drop to zero on expiry. A minimum-cover window may need several copies of one character. Neither variant should be implemented by blindly copying the distinct-window template.

For Java Unicode, choose the unit before the data structure. HashSet<Character> and HashMap<Character,Integer> both compare UTF-16 units. Using Integer code points changes tokenization, lengths and offsets; it does not automatically handle user-perceived grapheme clusters.

## Practice decision

For [Longest Substring Without Repeating Characters](../problem-sets/longest-distinct-substring.md), either method fits. Explain the invariant of one before reaching for the other. The [worked trace](../worked-examples/unique-window-abba.md) shows why retaining an old left constraint matters. [The main note](../05-strings/notes/10-longest-substring-without-repeating-characters.md) includes the independent candidate-range baseline and implementation links.
