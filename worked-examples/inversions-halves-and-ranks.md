# One inversion count through halves and ranks

[Count Inversions](../04-arrays/notes/32-count-inversions.md) | [Root](../README.md)

## The contract

Input [3,1,2,1]. Count pairs of original indices i < j with input[i] > input[j]. The exact pairs are (0,1), (0,2), (0,3) and (2,3). The two ones are equal and do not form a pair. The total is four. We keep this explicit list only for the small trace, not as the optimized algorithm's output.

## Merge trace

The original index ranges are [0,2) and [2,4). The first has [3,1]; consuming right 1 adds one and sorts it to [1,3]. The second has [2,1]; consuming its right 1 adds one and sorts it to [1,2]. These internal counts refer to disjoint original positional groups.

At the final merge, left=0, mid=2, right=2 in the working array [1,3,1,2]. Equal front values cause a left take, so left becomes 1 and no count is added. Right 1 is then smaller than left 3. Add mid-left = 1 and advance right. Right 2 is also smaller than 3, so add another one. Append the remaining left value. Cross count is two and the sorted work range is [1,1,2,3]. Add internal one plus internal one plus cross two to get four.

The sorted working positions are not original positions. That is safe because the split fixed which original half each item belonged to. We never infer a new original index relation from the final sorted order.

## Compressed ranks

Sort a coordinate copy to [1,1,2,3], then compact to unique prefix [1,2,3]. Assign ranks 0,1,2. A tree over these ranks stores frequencies, not the numeric values themselves. The unused tail of the coordinate array is ignored by lowerBound's distinct bound.

Before reading the last 1, the suffix is empty. Query through rank -1 visits no cells and returns zero. Record rank 0. Before reading 2, the suffix is [1]. Query through rank 0 returns one. Record rank 1. Before reading the earlier 1, the suffix is [2,1]. Query through rank -1 is still empty and returns zero. Record a second rank-0 event. Before reading 3, the suffix is [1,2,1]. Query through rank 1 returns three. Record rank 2.

## Frequency diagram

![Diagram: inversion-frequency-states](../04-arrays/diagrams/inversion-frequency-states.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Suffix empty<br/>frequency 1:0, 2:0, 3:0"] --> B["Read last 1; contribution 0<br/>frequency 1:1, 2:0, 3:0"]
 B --> C["Read 2; contribution 1<br/>frequency 1:1, 2:1, 3:0"]
 C --> D["Read earlier 1; contribution 0<br/>frequency 1:2, 2:1, 3:0"]
 D --> E["Read 3; contribution 3<br/>frequency 1:2, 2:1, 3:1"]
 E --> F["Counts by original index 3, 0, 1, 0<br/>Sum 4"]
```

</details>

[Editable source](../04-arrays/diagrams/inversion-frequency-states.mmd).

## The actual Fenwick blocks

For three ranks, tree cell 0 covers rank 0, cell 1 covers ranks 0 and 1, and cell 2 covers rank 2. After recording the first 1, the tree is [1,1,0]. After recording 2 it is [1,2,0]. After recording the next 1 it is [2,3,0]. After recording 3 it is [2,3,1]. These are not the raw frequencies [2,1,1]. Reading tree[1] as only rank-1 frequency would be wrong.

Querying prefix rank 1 reads cell 1 once and then moves to -1. A larger example can visit several disjoint blocks. The raw frequency story and the block-array story represent the same state at different levels; do not mix their cell meanings.

## Checks and counterexamples

Input [1,1] returns [0,0], total zero. An inclusive rank query would incorrectly give the first 1 a contribution of one. Input [MAX_VALUE,MIN_VALUE] has one inversion without any arithmetic on the payloads. Subtracting them to compare would overflow. A decreasing array of length 100000 has 4999950000 inversions, beyond int, even though each per-index answer fits int.

Both optimized methods are tested against a separate nested-loop oracle on exhaustive small arrays and seeded random arrays. See [practice](../problem-sets/inversion-counts-and-right-smaller.md) for judge-shaped outputs. Local test results do not establish online acceptance.
