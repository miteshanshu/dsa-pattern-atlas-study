# Independent flips, deletion and block parity are different problems

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Name the operation first

In the source model, I may change at most k individual zeros to ones and want a longest range. Each range has independent cost equal to its original zero count. That cost never decreases when appending, so an invalid-count window fits.

With exactly k zero-to-one changes inside the chosen range, at-most feasibility is no longer the same result. [1,1] with exactly one required zero change has no eligible zero, while at-most one keeps both values. Exactly k arbitrary toggles is different again because the same bit could be toggled repeatedly. The current API promises neither exact model.

Deleting one element changes length and adjacency. For [1,1,1], an exactly-one-deletion answer is 2, not the at-most-one-flip answer 3. A zero-budget count alone does not account for the mandatory removed element. This is a recognition contrast, not an implemented 1493 solution or completion claim.

## Fixed-width toggles are not a zero budget

Hard 995 allows toggling every bit in a block of fixed width k and asks for minimum operation count to make the whole array ones. Toggling a block can destroy existing ones and overlapping blocks can restore them. Initial zero count is not the operation count.

For [0,1,0] and width 1, two operations work. The source flip-budget problem with budget 1 instead asks for a longest range and returns length 2. Same digits, different quantity. The [995 solution](../solutions/one-flips-parity-995.md) uses a forced left-to-right parity decision and can return -1.

## Choose state from the promise

For a real range and flip positions, use a repaired zero counter plus a historical best witness. For only a longest length, a separately proved lazy scan can preserve nondecreasing width without a valid final window. For visible forbidden positions, store zero indices and jump left beyond the oldest excess zero. For weighted nonnegative repair costs, a running cost may generalize the frontier but requires its own numeric bounds. Signed costs invalidate this retirement proof.

The next source row is character replacement, which asks about a chosen target character and frequency counts. A binary zero counter for a fixed target is useful preparation, not completion of that row. Likewise the fixed-width parity contrast does not complete later difference-array, greedy or bit-manipulation source occurrences.

Both scalar repair and zero-position blocks have O(n) time. Prefix boundary search is O(n log(n+1)). Checked snapshots take O(n) space in every reusable method. The native 1004 queue explicitly adds O(n) positions; do not label it O(1) because another implementation is constant-state.

## Visual reasoning

![Diagram: Independent flips, deletion and block parity are different problems](../diagrams/flips-operation-choices.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
subgraph P["Independent point flips"]
direction TB
A["Cost of a range is its zero count"] --> B["Repaired counter gives a valid longest range"]
end
subgraph Q["Exactly one deletion"]
direction TB
C["An element must be removed"] --> D["Length and adjacency change"]
end
subgraph R["Fixed-width toggles"]
direction TB
E["Overlapping operations change parity"] --> F["Forced leftmost repair, or impossible"]
end
P ~~~ Q
Q ~~~ R
```

</details>

The [editable diagram](../diagrams/flips-operation-choices.mmd) and [SVG export](../diagrams/flips-operation-choices.svg) keep this argument separate from the other guides.
