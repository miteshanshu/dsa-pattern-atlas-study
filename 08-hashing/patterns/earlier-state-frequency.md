# Frequency mapping counts eligible earlier boundaries

[Hashing](../README.md) | [Repository](../../README.md)

A frequency map is the right history only when every matching earlier boundary gives one answer. It keeps multiplicity but not the individual positions. I should not use it for a longest-distance question and expect a length to appear.


![Diagram: exact boundary-state reasoning](../diagrams/earlier-state-frequency.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before boundary j
frequency counts boundaries before j"] --> B["Find frequency of current exact state"]
 B --> C["Add that many distinct left boundaries"]
 C --> D["Increment current frequency once"]
 D --> E["Invariant holds for boundary j plus 1"]
```

</details>

[Editable source](../diagrams/earlier-state-frequency.mmd).


## Recognition and preconditions

The range predicate must be equivalent to matching exact endpoint states, or a stated lookup relation. Count only nonempty ranges. Maintain chronological order and query before insertion. All state keys must stay immutable. Seed the empty boundary once. If the same state appeared f times earlier, add f and then store f+1.

## Template implementation

[Exact independently compiled template and oracle harness](../native/equal-prefix-templates/Templates.java). Both methods each pass 10000 direct range-oracle queries.

This method counts equal pairs in a supplied stream of boundary states. The caller supplies all boundaries, including the initial identity. Unlike the raw-value method, it starts with an empty map because the empty-prefix boundary is already present as the first input state. Seeding here as well would double-count it.

```java
public static long countEqualBoundaryPairs(long[] states) {
    java.util.Objects.requireNonNull(states, "states");
    java.util.Map<Long, Long> seen = new java.util.HashMap<>();
    long answer = 0;
    for (long state : states) {
        long earlier = seen.getOrDefault(state, 0L);
        answer += earlier;
        seen.put(state, earlier + 1);
    }
    return answer;
}
```

## Dry run and correctness

For states [0,2,0,0,2,0], earlier multiplicities are 0,0,1,2,1,3. Their sum is 7. The first 0 creates no pair because there is no earlier boundary. Every later match makes a pair with each earlier occurrence. No pair is lost and no unordered pair is counted twice because the later occurrence is processed once. Offline, a group of size f contributes f (f -1)/2. Sorting all exact states and scanning equal runs is another O(n log n) comparison-based route, but is not the implemented ordered-map method. A TreeMap streams groups without sorting an array.

Expected HashMap time is O(m) for m boundary states, with O(m) entries in the worst case. Ordered mapping is O(m log (m+1)). Fixed-width keys and values make arithmetic per operation constant. A long answer is required. Do not compute f*(f -1) in int before assigning to long.

## Variants and failure conditions

A set answers existence, an earliest-index map maximises a length, and a frequency map counts overlaps. Querying after incrementing counts self-pairs. Forgetting the initial boundary in a raw-value loop misses ranges starting at 0. Supplying boundary states and also seeding an identity duplicates it. Reusing a map across unrelated calls leaks history. Hash collisions must be settled by equality, not treated as matching states.

The [ledger](../worked-examples/equal-state-ledger.md) traces real counts. The [choice comparison](../comparisons/count-longest-and-cuts.md) separates goals. The [practice route](../problem-sets/equal-state-practice.md) uses 1221 as a contrast,525 for earliest positions and 1542 for mask-neighborhood queries. The [prefix-state pattern](equal-state-prefix-hashing.md) owns the cancellation proof.
