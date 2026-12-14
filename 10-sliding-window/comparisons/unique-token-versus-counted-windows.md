# Membership, last positions and frequencies answer different questions

[Chapter](../README.md) | [Repository](../../README.md)

## Shared geometry, different remembered facts

All these scans keep a contiguous original range and move boundaries forward. That shared shape is not a correctness proof. The state must represent the actual predicate, and the answer must be observed at the right stage of repair.

### No repeated token

Keep an exact live set.

Expire through the old copy.

Record after the range is unique again.

### No repeated token

Keep latest historical positions.

Take the maximum of old left and previous plus one.

Record after the jump.

### Equal positions within distance K

Keep the latest equal position.

Check the current distance.

Check before replacing the earlier equal index.

### At most K distinct

Keep positive frequencies.

Remove until the number of keys fits.

Record after the range is valid again.

### Exactly K distinct count

Keep two frequency windows.

Compare earliest starts for K and K-1.

Add the boundary difference after both repairs.

### Required multiset cover

Keep required/live counts and a missing total.

Retire starts while the range is still sufficient.

Record before removal loses sufficiency.

## Set versus map

A set uses O(L) live keys for largest unique window L; a historical map uses O(D) keys for all distinct consumed tokens. Both give expected O(n) scans under hashing assumptions. The map may avoid explicit removals, but there is no universal wall-clock or memory win. For [9, 4, 6] plus 4, the set removes twice, while the map jumps past index 1. Both choose the same earliest boundary 2.

The set cannot tell where a duplicate lives without expiring a prefix. The map can jump because it stores a position, but a stale key is not a live duplicate. Neither representation should be used with the other's interpretation.

## Counts need occurrence information

In [1, 2, 1], removing the first 1 leaves another 1. A frequency map decrements two to one and keeps the key. A set deletion would incorrectly claim 1 is absent. Exactly K distinct does not mean every token is unique, and it does not mean at most K total positions.

For Hard 992, two windows end at the same right. The earliest at-most-K start is leftK; the earliest at-most-(K-1) start is leftFewer. Exactly-K starts are [leftK, leftFewer), so their number is leftFewer-leftK. This is a boundary-set difference, not subtraction of token values. The [separate solution](../solutions/unique-exact-992.md) proves it.

## Distance and scalar text are independent decisions

Easy 219 needs the nearest prior equal position, because it gives the smallest positive distance to the current position. A global set loses that distance. An expiry-bounded membership window also works, but the provided solution uses last positions deliberately. Its map can grow with all historical distinct values even though the distance limit is small.

UTF-16 units versus scalar values changes the token sequence before any of these states apply. Java HashMap<Character, Integer> still uses char units. A scalar projection adds decoding, original boundary mapping and linear storage. Visible grapheme equality and normalization are separate contracts.

## Choose and reject

Use uniqueness state only when repeated values are forbidden. Use counts when repeats are allowed but the number of distinct keys is bounded. Use required multiplicities for a minimum cover. Use prefixes or other proofs for signed-sum questions; removing a negative contribution can increase a sum, so the uniqueness argument does not transfer. A subsequence changes geometry and cannot be solved by merely moving this left boundary.

Read [the exact mapped guide](../../patterns/hashset-hashmap-variable-window.md), [the contract](../patterns/unique-token-contract.md) and [practice](../problem-sets/unique-substring-practice.md). The later at-most-K, exactly-K and cover source rows remain unfinished even though these distinctions are discussed here.


## Visual explanation

![Diagram: Membership, last positions and frequencies answer different questions](../diagrams/unique-token-versus-counted.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[No duplicates] --- B[Live membership or last positions]
 B --- C[Allowed repeats and bounded distinct keys]
 C --- D[Positive frequencies]
 D --- E[Required multiset cover]
 E --- F[Missing-multiplicity state]
 F --- G[Equal values within distance]
 G --- H[Nearest equal position]
```

</details>

[Editable diagram source](../diagrams/unique-token-versus-counted.mmd).
