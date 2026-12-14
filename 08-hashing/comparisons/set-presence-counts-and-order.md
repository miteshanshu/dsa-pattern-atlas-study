# Presence, counts and order are different information

[HashSet note](../notes/02-hashset-basics.md) | [Hashing chapter](../README.md) | [Repository](../../README.md)

## Choose the answer before the representation

A plain set answers whether an equality class is present. A map can attach a count, index or payload. An encounter-ordered list records a sequence and can retain repeated values. These are different contracts. Calling every one of them "deduplication" hides what the caller needs back.

![Diagram: set-presence-counts-and-order](../diagrams/set-presence-counts-and-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Independent information needs"]
 space
 B["Set: Boolean presence<br/>One representative per equal key"]
 space
 C["Map: counts or payload<br/>Retain what the query needs"]
 space
 D["Output list: arrival sequence<br/>Do not infer bucket order"]
```

</details>

If the input is BB, Aa, BB, a set represents two equality classes. A frequency map represents BB with count two and Aa with count one. The first-occurrence sequence is BB, Aa. The original input positions are still different information. No traversal of an unordered set reconstructs those positions.

## A Boolean is enough only for a Boolean question

For membership queries, one marker per distinct key is enough. Repeated source values do not change the answer. The compiled ChainedSet wraps the unchanged earlier map with Boolean.TRUE and exposes add/remove/contains results. Its cardinality counts distinct equal keys, not calls to add.

For a sliding window containing two equal values, deleting one outgoing occurrence must leave membership true. A set alone cannot tell whether another copy remains. A count map can decrement from two to one and erase only at zero. This is why a set is not an automatic substitute for frequency counting. Later frequency rows still need their own teaching.

For first-occurrence output, the compiled method appends a value only when add returns true. The input traversal supplies the order. A LinkedHashSet has a different library ordering contract, while a TreeSet orders by comparison. Neither should be silently substituted when equality, memory or comparison requirements differ.

## Storage alternatives and their costs

A list baseline scans stored representatives with equality. With d distinct values, one query may inspect d. Building from n distinct arrivals can take quadratic equality work. It is simple and can suit a tiny workload.

A chained hash set narrows the search to one bucket but still checks original keys. With well-dispersed hashes and bounded hash/equality cost, ordinary work is expected constant and insertion is amortized across growth. A colliding chain can still be linear. Construction and snapshots depend on capacity as well as live size. Our original wrapper inherits the earlier map's explicit maximum bucket count and no-shrink policy.

A sorted array uses binary search after sorting. If the caller's input order matters, sorting needs a separate copy or a documented mutation. New insertions may shift values. A tree supports ordered queries with its own comparison contract and logarithmic height when balanced. Those are useful requirements, not weaknesses to hide.

A direct-address Boolean array has no collisions for a verified bounded integer universe. For keys from zero through U, it allocates U+1 cells and pays initialization proportional to that universe. This can be excellent for 705's million-key bound and unreasonable for arbitrary signed integers or huge sparse IDs. A bitset reduces constants but does not remove dependence on the universe.

## Equality and observations remain shared responsibilities

Null policy varies by implementation. The original wrapper permits one null; Java HashSet does too. Do not generalize that to every Set factory or sorted set. A detached unmodifiable snapshot freezes the collection's structure, not the fields of element objects. Mutating a stored equality/hash field can invalidate lookup even when the reference itself remains in an old snapshot.

The [practice route](../problem-sets/hashset-basics-practice.md) makes the selection concrete. 705 permits bounded direct addressing. 128 uses membership to identify only run starts. 41 requires constant auxiliary space, so a hash-set baseline is rejected by the contract even when its answer is mathematically correct. There is no single storage choice that satisfies every one of these tasks.
