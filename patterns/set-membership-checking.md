# Membership Checking

[HashSet note](../08-hashing/notes/02-hashset-basics.md) | [Uniqueness tracking](set-uniqueness-tracking.md) | [Repository](../README.md)

## Build once when many queries reuse the same collection

This pattern fits repeated yes-or-no questions about values in a relatively stable collection. Each query asks whether an equal element is stored. The query order and the stored collection's iteration order are unrelated. A repeated query should get another answer, not disappear because the queries themselves were deduplicated.

For a single query against a short list, a linear scan can be simpler and avoid index storage. For many queries, rebuilding the same scan each time repeats work. A hash set stores a reusable membership index. It keeps keys, not just their hashes, so collisions can be resolved with equality.

![Diagram: set-membership-checking](../08-hashing/diagrams/set-membership-checking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Build from Aa and BB<br/>Keep original equal keys"] --> B["Query BB: true"]
 B --> C["Query Z: false<br/>Do not insert Z"]
 C --> D["Query BB again: true"]
 D --> E["Return one answer per query<br/>true, false, true"]
```

</details>

## The invariant has a build phase and a read phase

During construction, the set contains exactly the equality classes from the source prefix already consumed. After the full build, it contains exactly the source collection's distinct elements. During the query phase, no operation mutates the set. Query j returns true exactly when its value equals one of those stored elements. Appending every answer preserves query order and repetitions.

This distinction catches a common error. Calling add(query) and inspecting the result changes the index. A missing query would become present for the next call. `contains` is the read-only operation required here. A query about an absent key should not change size or future answers.

## Template implementation

```java
    public static <E> List<Boolean> membership(List<? extends E> values, List<? extends E> queries) {
        Objects.requireNonNull(values, "values");
        Objects.requireNonNull(queries, "queries");
        ChainedSet<E> index = new ChainedSet<>();
        for (E value : values) index.add(value);
        List<Boolean> result = new ArrayList<>();
        for (E query : queries) result.add(index.contains(query));
        return frozen(result);
    }
```

The exact method is part of the compiled SetMembership class, using the unchanged chained-map mechanics through its set wrapper. The [main note](../08-hashing/notes/02-hashset-basics.md) supplies the full class. Null source/query lists are rejected before processing. Null elements are valid. The returned Boolean list structure is unmodifiable and contains one answer for every query.

## Trace repeated and absent queries

Build from Aa, BB. Both are present even though their hashes collide. Ask BB, Z, BB. The results are true, false, true. Z is still absent afterward. If I built a set of the queries first, I would lose one BB answer and could no longer align results with the caller's original query positions.

For n source values, q queries and d distinct source elements, the linear baseline can take O(nq) equality work. The hash index uses expected amortized O(n+q) table work under well-dispersed hashes and bounded hash/equality costs. It uses O(C+d) index storage and O(q) returned answers. An individual growth insertion can take O(C+d); a colliding lookup can inspect d keys. The original table's maximum bucket count and lack of shrinking also matter.

## Choose a representation that matches the domain

A small verified integer universe can use a Boolean array or bitset. Construction then pays for that universe, not merely the number of values present. A huge sparse universe makes that allocation wasteful or impossible. A sorted array supports binary search but building it may change order or require a copy, and each query is logarithmic. A balanced search tree supports ordered operations with a different cost and comparison contract. A map is appropriate when the answer needs a count, index or payload instead of a Boolean.

An approximate membership filter can have false positives. That is not exact set membership. Checking only a hash value makes the same conceptual error when collisions are possible. For exact answers, preserve enough information to test the original equality relation.

Keys must remain stable throughout build and queries. A read-only reference to a set does not freeze mutable element fields. This sequential template is not safe shared concurrent state. It does not promise freshness if the real source collection changes after the index was built; rebuild or update the index under an explicit policy.

Use the [practice route](../08-hashing/problem-sets/hashset-basics-practice.md) to compare bounded direct addressing, membership of predecessor/successor values and a problem whose space bound rules out a hash index. The important selection question is what the answer must retain. Presence discards multiplicity, occurrence position and payload.
