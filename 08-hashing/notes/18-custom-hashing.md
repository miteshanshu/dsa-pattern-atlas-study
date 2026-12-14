# Custom Hashing: preserve the state before hashing

[Hashing](../README.md) | [Repository](../../README.md)

A state can have more than one field. A grid cell needs x and y. A memoized search might need position and remaining budget. I first decide which fields make two states the same. Only then do I choose a representation and a hash.

The source maps this row to Pair/State Encoding and Composite Keys. The separate [encoding guide](../patterns/pair-state-encoding.md) proves when a compact number is exact. The [composite-key guide](../patterns/composite-key-equality.md) explains equality, immutability and variable-length states. Neither means replacing a state with an arbitrary 32-bit hash value.

## Why a custom key exists

A map with a key of only x merges every point in one column. A key of x+y merges different diagonals. A good hash function cannot recover information already discarded by the key representation. This is an identity bug, not a collision-resolution bug.

For a small list, I can scan stored states and compare every field. With n input pairs and u distinct pairs, frequency counting costs O(nu), worst-case O(n squared), with O(u) retained pairs. A HashMap removes repeated full scans under its dispersion assumption. Full equality must still separate colliding keys.

## Prerequisites and contract

Read [HashMap basics](01-hashmap-basics.md), [HashSet basics](02-hashset-basics.md) and [collisions](16-hash-collisions.md). The exact Java packing rule is derived here, including why the cast must precede the shift.

The library's Pair has two ordered signed int fields. (1,2) differs from (2,1). `unordered` intentionally forgets orientation by putting the smaller field first. `pack` accepts all int pairs and returns every bit needed to reconstruct both. Negative long results are valid keys, not errors.

`frequencies` rejects a null outer array and null or non-two-field rows. It returns an unmodifiable map of long counts, with immutable primitive Pair keys. It does not mutate input, promises no iteration order, and uses a boolean to choose ordered versus unordered equality. Empty input returns an empty map.

VectorKey clones its array on entry and again on access. Equality compares all contents; hashing does too. Its length is part of the state. Direction represents an unoriented line direction between two int-coordinate points, not a full line or a directed ray. It rejects zero and differences outside [-4294967295,4294967295]. That bound makes absolute values safe in long before gcd normalization.

## Visual explanation

![Diagram: Custom Hashing: preserve the state before hashing](../diagrams/18-custom-hashing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Define state equality] --> B{Order matters?}
 B -->|yes| C[Keep both ordered fields]
 B -->|no| D[Canonicalize equivalent forms]
 C --> E[Exact immutable key]
 D --> E
 E --> F[Hash chooses bucket]
 F --> G[Full equality selects entry]
```

</details>

[Editable source](../diagrams/18-custom-hashing.mmd).

A hash table may put unequal exact keys in one bucket. That is safe when equality is correct. The [compiled ledger](../worked-examples/custom-state-ledger.md) forces every demo key's hash to zero and still retrieves both values.

## Separate three operations

Representation keeps enough information for the promised state. Canonicalization merges states that the problem defines as equivalent. Hashing compresses an exact key into a bucket selector and can collide.

Packing an ordered pair is representation. Sorting domino ends is canonicalization. Taking a pair record's hashCode is hashing. Only the first two affect which answers count as equal. I never use `hashCode()` as a unique map key when I need exact states.

## Exact two-int packing

Use `((long) first << 32) | (second & 0xffff_ffffL)`. The first cast happens before the shift. Java masks int shift distances to five bits, so `first << 32` would actually shift by zero. A cast afterwards is too late.

The upper 32 bits contain first's original bit pattern. The lower 32 bits contain second's original bit pattern. Masking second prevents its sign extension from overwriting the upper half. The halves are disjoint, so OR does not combine competing bits.

Read the upper half with `(int)(bits >>> 32)` and the lower half with `(int)bits`. Casting recovers each signed bit pattern. Since this inverse recovers every input pair, equal packed values imply both original fields were equal. There are 2^64 int pairs and 2^64 long bit patterns. No function into only 2^32 int values can be injective on that full domain.

A packed long used in HashMap is still hashed again internally. Its internal 32-bit hash may collide. Long equality checks the full 64-bit value, so correctness survives.

## Complete library

```java
package atlas.hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Exact state identity is separate from a table's possibly colliding hash. */
public final class CompositeKeys {
    private CompositeKeys() { }
    public record Pair(int first, int second) { }

    /** Both full signed int fields survive in disjoint halves. */
    public static long pack(int first, int second) {
        return ((long) first << 32) | (second & 0xffff_ffffL);
    }
    public static Pair unpack(long bits) { return new Pair((int) (bits >>> 32), (int) bits); }
    public static Pair unordered(int a, int b) { return new Pair(Math.min(a,b), Math.max(a,b)); }

    public static Map<Pair,Long> frequencies(int[][] pairs, boolean ignoreOrder) {
        Objects.requireNonNull(pairs, "pairs");
        Map<Pair,Long> result = new HashMap<>();
        for (int[] p : pairs) {
            if (p == null || p.length != 2) throw new IllegalArgumentException("two fields required");
            Pair key = ignoreOrder ? unordered(p[0],p[1]) : new Pair(p[0],p[1]);
            result.merge(key, 1L, Long::sum);
        }
        return Map.copyOf(result);
    }
    /** A copied variable-length state, unlike an array component in a plain record. */
    public static final class VectorKey {
        private final int[] values;
        public VectorKey(int[] values) { this.values = Objects.requireNonNull(values,"values").clone(); }
        public int[] values() { return values.clone(); }
        @Override public boolean equals(Object other) {
            return other instanceof VectorKey k && Arrays.equals(values,k.values);
        }
        @Override public int hashCode() { return Arrays.hashCode(values); }
    }
    /** An unoriented line direction between int-coordinate points, not a full line. */
    public record Direction(long dy, long dx) {
        public Direction {
            long limit = 0xffff_ffffL;
            if (dy < -limit || dy > limit || dx < -limit || dx > limit || (dy == 0 && dx == 0))
                throw new IllegalArgumentException("nonzero int-coordinate difference required");
            long g = gcd(Math.abs(dy),Math.abs(dx)); dy /= g; dx /= g;
            if (dx < 0 || (dx == 0 && dy < 0)) { dy = -dy; dx = -dx; }
        }
    }
    public static Direction direction(int x1, int y1, int x2, int y2) {
        return new Direction((long)y2-y1,(long)x2-x1);
    }
    private static long gcd(long a, long b) {
        while (b != 0) { long next = a % b; a = b; b = next; }
        return a;
    }
}
```

The [demo](../src/main/java/atlas/hashing/CompositeKeysDemo.java) exercises the exact methods. Run `mvn -pl 08-hashing -am clean verify`, then `java -cp 08-hashing/target/classes atlas.hashing.CompositeKeysDemo` with Java 17. Native practice classes are separate from this API and have exact package/class adapters for local JUnit.

## Normalize only the equality the problem wants

For dominoes, (2,7) and (7,2) are equivalent, so use (min, max). For a grid coordinate they are different, so do not sort them. For a line direction, reduce (dy, dx) by gcd and make dx positive, or dy positive when dx is zero. Opposite directions then share one key. Parallel lines need separate anchors; one normalized direction alone is not a whole line identifier.

A plain record containing an int array does not become a content key. Its generated component comparison uses the array's reference equality. Copying that array without changing equality still gives distinct identities. VectorKey must supply both content equality and content hashing, and keep mutable arrays from escaping.

## Costs that depend on the key

Pair equality, packing, unpacking and primitive record hashing take O(1) fixed-width operations. Frequencies takes expected O(n) time under adequate dispersion and O(u) retained entries, with an additional O(u) immutable result copy. It is not a worst-case constant-time guarantee for every hash distribution.

A length-k vector takes O(k) time and storage to copy. Its uncached hashCode takes O(k) each call. Equality is O(k) worst case and may stop early on a difference. Returning its values costs O(k). Do not call a map operation O(1) while hiding a variable-length key scan.

Direction normalization uses Euclid's gcd, O(log D) remainder steps for magnitude bound D, plus constant storage. D is at most 4294967295 here. This implementation does not accept arbitrary long differences and does not compute a squared distance.

## Mistakes and failure conditions

`31*x+y` is not an exact pair encoding. (1,32) and (2,1) both produce 63. Concatenating decimal fields without a delimiter merges (1,23) and (12,3). A delimiter only works if the field encoding cannot contain it or is escaped unambiguously. A base encoding needs a proved digit domain and overflow bound.

Changing a field used by equality after insertion can strand a map entry in the bucket selected by its previous hash. A final reference to a mutable list is still mutable content. Recompute a new immutable key for a new state rather than mutating the old one.

Normalizing away order is wrong for directed edges. Normalizing line directions is wrong for directed rays. Floating slopes can round distinct ratios together and need awkward vertical handling. A huge arbitrary coordinate cross product can overflow long even when each coordinate fits int; the test oracle uses BigInteger to avoid making the same mistake.

## Practice and revision

The [practice route](../problem-sets/custom-key-practice.md) links Easy 1128 unordered domino pairs, Medium 874 exact obstacle cells and Hard 149 canonical directions. Each has three hints and its own original solution. Official frontend numbers, domains, difficulties and Java starters were checked on 2026-11-26. Local tests do not prove online acceptance.

Before choosing a key, say which fields affect future behavior, whether order matters, whether two different spellings are equivalent, and how equality will remain stable. Explain why a collision is safe in HashMap but destructive when the hash itself is the only saved state. Prove an inverse for a claimed exact encoding. Distinguish a direction from a line. Compare [key choices](../comparisons/records-packing-fingerprints.md) before optimizing storage.
