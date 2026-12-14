# Collision practice, implementation and applications

[Hashing](../README.md) | [Main lesson](../notes/16-hash-collisions.md)

The ladder starts with a direct collision implementation. The Medium and Hard exercises then use hashing inside a larger invariant. They are not evidence that every hash-based problem is solved by choosing chaining versus probing. Exact official statements, difficulties and Java starters were read; local tests do not claim personal solves or online verdicts.

![Diagram: collision practice](../diagrams/collision-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["705 Easy<br/>Build chained membership"] ~~~ B["380 Medium<br/>Index map plus dense random slots"]
 B ~~~ C["432 Hard<br/>Key index plus ordered count buckets"]
```

</details>

[Editable source](../diagrams/collision-practice.mmd).

## Easy, 705 Design HashSet

[Statement](https://leetcode.com/problems/design-hashset/) | [Separate solution](../solutions/collision-set-705.md)

No built-in hash table is allowed. The fixed bounded key universe permits direct addressing as a baseline. Implement separate chaining to practice collision ownership, equality, duplicate add and unlinking. Explain the fixed 1024 bucket cost rather than promising unconditional constant time.

## Medium, 380 Insert Delete GetRandom O(1)

[Statement](https://leetcode.com/problems/insert-delete-getrandom-o1/) | [Separate solution](../solutions/collision-random-380.md)

The key index supports membership and location. A dense array and swap-delete make uniform index sampling possible. Prove both the map/array bijection and uniformity. Expected hash operations plus amortized append do not become a worst-case constant-time guarantee.

## Hard, 432 All O`one Data Structure

[Statement](https://leetcode.com/problems/all-oone-data-structure/) | [Separate solution](../solutions/collision-count-432.md)

A map points to key records, while a sorted count-bucket ring exploits updates of exactly 1. Each bucket has an explicit intrusive key list for constant-time unlink and representative access. Prove bucket order, nonemptiness and map/list agreement. Accept any valid tied extreme key.

## Progressive hints

Try each task before opening its hints.

<details>
<summary>Hint 705, separate identity</summary>

Several unequal keys may share a bucket. A bucket is not one boolean membership answer.

</details>

<details>
<summary>Hint 705, search before add</summary>

Traverse the selected chain by equality. Add only after proving absence.

</details>

<details>
<summary>Hint 705, preserve ownership</summary>

For removal, reconnect the bucket head or previous.next. Trace head, middle, tail and missing cases.

</details>

<details>
<summary>Hint 380, choose the random domain</summary>

Uniform random array indices give uniform values only when every live value occupies exactly one dense slot.

</details>

<details>
<summary>Hint 380, avoid shifts</summary>

Move the last value into the removed slot, then update that moved value in the index map.

</details>

<details>
<summary>Hint 380, handle the tail</summary>

When the removed item was already last, there is no hole to fill. Do not reinsert its map entry.

</details>

<details>
<summary>Hint 432, use the update distance</summary>

Every count changes by exactly 1. The target bucket is adjacent or must be inserted adjacent.

</details>

<details>
<summary>Hint 432, keep representatives explicit</summary>

A nonempty bucket owns a key list. Known-key unlink and first-key access should each take constant pointer work.

</details>

<details>
<summary>Hint 432, delete empty buckets</summary>

Choose the target before removing the source. Preserve ordered nonempty buckets and restore the sentinel-only ring when all keys disappear.

</details>

## Before calling the pattern understood

Trace an all-colliding chain, a wrapped probing cluster with a deleted home, a duplicate beyond that tombstone, a resize and a same-size cleanup. Distinguish hash equality from key equality. State live versus used occupancy and expected versus amortized versus worst-case bounds.

For 380, remove the first, middle, last and only value, then refill. For 432, merge into an existing neighbor, create a missing neighbor, remove the last key from a bucket, empty the whole structure and refill. Test tied extrema by count, not by one spelling.

The core and ordinary native classes have independent local oracle checks. A random frequency smoke test does not prove uniformity. Later Rolling Hash, Custom Hashing and Equal Prefix States stay separate unfinished source rows. Use the [ledger](../worked-examples/collision-slot-ledger.md), [chain pattern](../patterns/collision-chain-ownership.md), [probe pattern](../patterns/collision-probe-reachability.md) and [cost comparison](../comparisons/collision-costs-and-assumptions.md) for revision.
