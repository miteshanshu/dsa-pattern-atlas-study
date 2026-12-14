# Unknown length changes the boundary, not binary search

[Lesson](../06-searching-algorithms/notes/12-search-in-infinite-sorted-array.md) · [Repository](../README.md)

![Diagram: Unknown length changes the boundary, not binary search](diagrams/unknown-size-bracketing-versus-known-length.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
A["Known n? Use ordinary binary bounds"] --> B["Hidden n with indexed reads? Discover bracket"]
 B --> C["Need first duplicate? Use lower bound"]
 C --> D["Only sequential access? Count prefix traversal"]
 D --> E["Full validation or copy? Count O(n) setup"]
 E --> F["Choose from access contract, not algorithm name"]
```

</details>

Known-length binary search begins with a valid whole-array interval. Its worst-case comparisons depend on n even for a target near the front. Exponential bracketing first discovers a target-dependent interval and can use O(log(p+2)) reads when the insertion position p is small. It may do extra reads when p is near the end. It is a different access strategy, not a universal speed claim.

Linear scanning needs p+1 reads and no bracket logic. For a few nearby values, it may be simpler. For a distant answer under random access, doubling reduces probes. For a sequential stream, both may still consume the same prefix because skipped indices are not free to reach.

A tagged END reader preserves the full int value domain. A sentinel reader is simpler only under a disjoint valid domain. The premium 702 problem is a reference for that narrower interface, not proof that every hidden source can return a magic maximum integer safely.

Lower bound returns the first qualifying position and can represent absence through an insertion point. Exact search adds presence and equality. Returning any equal probe would be sufficient for some unique-value problems, but fails the generic first-duplicate contract. Search Insert Position 35 supplies a known-length exercise for the same boundary operation.

Full order validation and copying cost O(n) even if the subsequent search uses logarithmic probes. A remote indexed read may dominate arithmetic, while a linked-list indexed access can itself be linear. Count the actual reader operations and their costs before choosing the interface.
