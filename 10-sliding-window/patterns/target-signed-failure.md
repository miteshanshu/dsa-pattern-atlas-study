# A negative value breaks the sum frontier

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The missing suffix

On [1,-3, 4] with target 4, the plain nonnegative window sees sums 1,-2, 2. It never becomes sufficient, so its left boundary never moves. It returns no answer even though the last [4] is a valid one-item answer. Dropping the negative prefix would help, but the sufficient-only shrink loop has no reason to do it.

Another failure reaches a valid range but stops shrinking too soon. [84,-37, 32, 40, 95] reaches 167 only after all five values, with sum 214. Removing 84 leaves 130, so the loop stops. Removing -37 as well would raise the sum to 167 and reveal the shorter [32, 40, 95]. With nonnegative input, removing another value could never repair insufficiency. That exact implication is now false.

## Preserve useful starts, not one left pointer

For signed input define prefix sums. A range [i, j) is sufficient when prefix[j]-prefix[i]>=target. Prefix totals no longer stay sorted, so the [per-start lower bound](target-prefix-lower-bound.md) also loses its search order.

A monotonic deque keeps candidate start indices with strictly increasing prefix totals. At an end j, first remove sufficient starts from the front after recording their lengths. Each has now found an end, and any later end would be longer. Then remove starts from the back whose prefix is at least prefix[j]. The new start j is later and has no larger prefix, so it gives every future end an equal-or-larger sum with a shorter length. Finally append j for future ends.

The front operation retires a start after success. The back operation removes a dominated start before success. They are different proofs. When the front is insufficient, every remaining prefix is larger, so all remaining starts are insufficient for this end. This is why front-only testing works.

## Cost, order and scope

Each index is appended once and removed at most once. A single end may pop many indices, but all pops total O(n). The prefix array and deque require O(n) storage. Long prefixes are needed under official 862 bounds. Process earlier starts before appending the current end so an empty pair cannot enter a nonempty answer.

The [862 solution](../solutions/target-signed-shortest-862.md) implements and tests this signed contrast. It does not make ordinary sliding windows work on negatives and does not complete later deque source occurrences. If all values are nonnegative, the simpler direct window is the mapped technique and has a smaller inner-state requirement. The checked library deliberately rejects negative values instead of silently switching algorithms.

## Visual explanation

![Diagram: A negative value breaks the sum frontier](../diagrams/target-signed-failure.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Signed values can lower an extended sum"] --> B
 B["Removing a negative can repair an insufficient range"] --> C
 C["One left frontier is no longer safe"] --> D
 D["Prefix deque retires sufficient starts at front"] --> E
 E["Later smaller prefix dominates older at back"] --> F
 F["Keep this signed contrast separate from mapped nonnegative window"]
```

</details>

[Diagram source](../diagrams/target-signed-failure.mmd) | [Sliding Window](../README.md)
