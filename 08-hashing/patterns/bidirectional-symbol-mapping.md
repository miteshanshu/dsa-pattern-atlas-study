# Bidirectional symbol mapping

[Hashing](../README.md) | [Repository root](../../README.md)

## One owner in each direction

Use this pattern when positions are fixed but symbol names may change. A repeated source must keep one target, and a target cannot be shared by different sources. The second condition is easy to miss when a HashMap API makes forward lookup convenient.

![Diagram: Bidirectional symbol mapping](../diagrams/bidirectional-symbol-mapping.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Read aligned pair a,b"] --> B["Check forward a<br/>different target means reject"]
 B -->|"absent or same"| C["Check reverse b<br/>different source means reject"]
 C -->|"absent or same"| D["Record a:b and b:a<br/>continue to next position"]
```

</details>

[Editable source](../diagrams/bidirectional-symbol-mapping.mmd).

The precondition is an equal number of aligned symbols. Their equality relation must be stable. Here symbols are int values, so equality is numerical and has no mutable-key concern. The source and target alphabets may overlap or differ completely. A self-pair is valid. We need a bijection only between symbols actually present.

## Prefix invariant and proof

Before index i, forward and reverse are inverses explaining every earlier aligned pair. Inspect both old associations before extending either. If forward[a] exists and is not b, an earlier occurrence of a demands a different target. If reverse[b] exists and is not a, an earlier source already owns b. Either contradiction makes the full input impossible.

When neither conflict exists, inserting the pair preserves functional consistency in both directions. Later repetitions find the same pair. Empty maps initialize the invariant, and finishing the input proves a position-preserving bijection. This proof explains why no backtracking is needed.

## Implementation and trace

Use mapping in [IsomorphicTokens](../src/main/java/atlas/hashing/IsomorphicTokens.java). The [main note](../notes/14-check-isomorphic-strings.md) includes the exact full compiled class. The map stores no null values, so get returning null means no association. Compare returned Integers after unboxing to primitives. The immutable successful witness is a copied forward map; its iteration order is not part of the result.

For source [12,5,12] and target [0,-8,0], store 12:0 and 0:12, then 5:-8 and -8:5. The third pair passes both checks. If the last target changes to -8, the forward check for 12 fails. If the source instead becomes [12,5] and target [0,0], the reverse check for 0 fails at the second pair.

## Template implementation

This method is taken unchanged from the compiled library. The full class and imports are in the main note.

```java
public static Optional<Map<Integer, Integer>> mapping(int[] source, int[] target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        if (source.length != target.length) return Optional.empty();
        Map<Integer, Integer> forward = new HashMap<>();
        Map<Integer, Integer> reverse = new HashMap<>();
        for (int i = 0; i < source.length; i++) {
            int a = source[i], b = target[i];
            Integer priorTarget = forward.get(a), priorSource = reverse.get(b);
            if (priorTarget != null && priorTarget.intValue() != b) return Optional.empty();
            if (priorSource != null && priorSource.intValue() != a) return Optional.empty();
            forward.put(a, b);
            reverse.put(b, a);
        }
        return Optional.of(Map.copyOf(forward));
    }
```

## Costs, variants and failure conditions

Expected O(n) time follows from a constant number of expected constant-time map operations at each position. The two maps retain O(d) associations. A returned immutable witness adds O(d) copied storage. These bounds assume suitable hash dispersion; they are not an unconditional worst-case lookup guarantee.

A forward map plus a used-target set can also work: when a source is new, reject if its desired target is already used. For an existing source, check its saved target. That version has the same expected asymptotic bounds but does not directly expose the reverse witness. The previous-occurrence method stores position state instead; do not interpret those values as target symbols.

The pattern is wrong for a transformation allowing two original symbols to merge, or for a frequency multiset that may reorder positions. It is also not a full graph-isomorphism algorithm. Identify the exact preserved structure before choosing the map.

## Practice and revision

Try [205](../solutions/isomorphic-205.md) and then [890](../solutions/pattern-890.md), which resets state for each candidate. The [hard contrast](../solutions/concatenation-30.md) requires counts rather than a bijection. Explain the difference between an empty successful witness and no witness. For an interview, prove both necessity and sufficiency instead of saying two maps are safer.
