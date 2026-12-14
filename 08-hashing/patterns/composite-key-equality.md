# Composite keys: equality must stay stable

[Hashing](../README.md) | [Repository](../../README.md)

A composite key groups the fields that define one lookup state. A record with two primitive components is a clear choice for an exact ordered pair. I do not need to guess a unique hash formula. I need full equality and a compatible hash.

## Recognition and requirements

Use a composite key when multiple fields affect which answer may be reused: row and column, index and budget, or an anchor-relative direction. First identify the complete state. Equality must be reflexive, symmetric, transitive, consistent while unchanged, and false against null. Equal keys need equal hash codes. Unequal keys are allowed to share a hash.

![Diagram: Composite keys: equality must stay stable](../diagrams/composite-key-equality.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Mutable input state] --> B[Copy needed fields]
 B --> C[Immutable exact key]
 C --> D[Insert using stable hash]
 A --> E[Input changes later]
 E --> F[Build a new snapshot]
 F --> G[Separate key for new state]
```

</details>

[Editable source](../diagrams/composite-key-equality.mmd).

A new immutable snapshot represents a changed state. It is not a mutation of an existing table key. The [main library](../notes/18-custom-hashing.md) gives complete runnable Pair, Direction and VectorKey implementations.

## Primitive records

Pair(first, second) generates equality over both int components. A fresh Pair(3,8) retrieves the entry stored with a different Pair(3,8) instance. Pair(8,3) differs. Java 17 does not specify one permanent numeric hash formula for records, so do not teach that every record hash equals Objects.hash or a particular 31-based expression.

The hash is a routing hint, not identity. A deliberately constant hash is compatible with equality and remains correct, though slow. The tests insert 500 unequal constant-hash records and retrieve them through newly created equal keys. This checks collision correctness without claiming good performance.

## Variable-length state needs content equality

An int array is mutable and its inherited equals compares reference identity. A plain `record State(int[] values)` is only shallowly immutable: its array reference cannot change, but its elements can. Generated equality still uses that array's equals. Two equal-looking arrays are different keys.

VectorKey copies its input, implements Arrays.equals and Arrays.hashCode, and returns a copy from its getter. A caller changing the original array or returned array cannot change its stored content. Both content equality and content hashing are necessary. Replacing only one breaks the contract.

For a key of k values, construction and returned copies cost O(k) time/storage. Hashing is O(k) each time in this implementation because it does not cache the hash. Equality is O(k) worst case, with early exit allowed. Fixed-width Pair costs O(1). This difference matters when a memoized state holds an entire board or count vector.

## Canonicalization is part of the contract

Unordered pairs sort their two fields. Rational directions divide both components by their gcd and fix one sign. Canonicalization must merge exactly the intended equivalence classes. It must neither leave two equivalent forms separate nor merge distinct meanings.

Direction(dy, dx) turns (2,4),(-3,-6) and (1,2) into the same unoriented slope. Vertical directions become (1,0); horizontal directions become (0,1). Zero difference has no direction and throws. The implementation restricts raw magnitudes to 4294967295, the maximum difference of two ints, before Math.abs. Arbitrary Long.MIN_VALUE would not be safe to negate; it is rejected.

This direction is local to an anchor in [149](../solutions/line-149.md). Two parallel lines have equal direction but are not one line. To represent full lines globally, add a proved canonical intercept or normalized equation with overflow-safe arithmetic. That is a different state design, not a field to silently omit.

## Mutable-key failure

If a key's hash-relevant content changes after insertion, the entry remains where the old hash placed it. A later lookup computes the new hash and may search another bucket. Even if one example still happens to work because buckets coincide, the design has no valid stable-key guarantee.

Making a field final only freezes its reference. An unmodifiable wrapper can still expose changes to an underlying mutable list unless it is copied. Keep the snapshot's content immutable or use a new key for each state. Do not mutate HashMap internals to repair a bad key design.

## Template implementation, copied contents

This excerpt is copied exactly from the tested `CompositeKeys` library. The [full class](../notes/18-custom-hashing.md) includes the surrounding declarations and imports.

```java
public static final class VectorKey {
        private final int[] values;
        public VectorKey(int[] values) { this.values = Objects.requireNonNull(values,"values").clone(); }
        public int[] values() { return values.clone(); }
        @Override public boolean equals(Object other) {
            return other instanceof VectorKey k && Arrays.equals(values,k.values);
        }
        @Override public int hashCode() { return Arrays.hashCode(values); }
    }
```

## Costs, variants and choice

For n fixed-width pair insertions with u unique keys, expected time is O(n) under suitable hash dispersion, retained storage O(u). HashMap does not promise every adversarial distribution has constant-time lookup. Avoid claiming tree bins make every possible custom-key workload logarithmic.

An exact packed long is useful for two int fields. Records are clearer for more fields or different types. A copied content key handles variable length. A fingerprint may reject unequal large states quickly but must keep exact comparison if false matches are unacceptable. Read [representation choices](../comparisons/records-packing-fingerprints.md).

## Practice and interview checks

Use [1128](../solutions/domino-1128.md) to define unordered equality, [874](../solutions/robot-874.md) to retain coordinate order and [149](../solutions/line-149.md) to normalize equivalent ratios. The [practice route](../problem-sets/custom-key-practice.md) gives progressive hints.

Which fields change future behavior? Does an array component compare by content? Can a caller mutate the key through an alias? Is every equality field included in hashing? Why is a constant hash correct but slow? Why is one slope not a complete line? These questions come before choosing a clever multiplier.
