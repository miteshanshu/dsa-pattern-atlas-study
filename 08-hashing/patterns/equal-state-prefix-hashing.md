# Prefix hashing starts with an exact cancellable state

[Hashing](../README.md) | [Repository](../../README.md)

The name prefix hashing can hide two different things. Here it means storing exact prefix states in a hash table. It does not mean trusting a polynomial fingerprint as an equality certificate. The hash table can have collisions without changing answers because equality still checks keys.


![Diagram: exact boundary-state reasoning](../diagrams/equal-state-prefix-hashing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Define a range property"] --> B["Express it using two prefix boundaries"]
 B --> C["Prove both directions of equivalence"]
 C --> D["Choose exact immutable state"]
 D --> E["Then choose frequency or earliest position"]
```

</details>

[Editable source](../diagrams/equal-state-prefix-hashing.mmd).


## Recognition and preconditions

Look for contiguous ranges, a neutral aggregate, equal category counts or a fixed parity condition. Write a boundary equation first. For sums, range 0 means P(j)-P(i)=0. For equal ternary counts, both count 1-count 0 and count 2-count 0 must repeat. Prove necessity and sufficiency. The input order must stay fixed. Frequency storage works when the output counts all matching left boundaries.

## Template implementation

[Exact independently compiled template and oracle harness](../native/equal-prefix-templates/Templates.java). Both methods each pass 10000 direct range-oracle queries.

This complete template uses the same recurrence as the separately compiled [core class](../src/main/java/atlas/hashing/EqualPrefixStates.java). Empty input is allowed and contributes no ranges. Null is rejected. `long` retains exact int-array sums and answer counts.

```java
public static long countZeroSum(int[] values) {
    java.util.Objects.requireNonNull(values, "values");
    java.util.Map<Long, Long> frequency = new java.util.HashMap<>();
    frequency.put(0L, 1L);
    long state = 0, answer = 0;
    for (int value : values) {
        state += value;
        long earlier = frequency.getOrDefault(state, 0L);
        answer += earlier;
        frequency.put(state, earlier + 1);
    }
    return answer;
}
```

## Worked example and proof

For [1,-1,0], boundaries have states 0,1,0,0. After reading 1, there is no earlier 1. After -1, the earlier 0 at boundary 0 contributes [0,2). After 0, earlier 0 boundaries 0 and 2 contribute [0,3) and [2,3). Answer 3. Each pair has one right boundary, so streaming counts once. The map invariant is that only strictly earlier boundaries are stored before the query.

Expected time is O(n) and auxiliary entries O(n), assuming HashMap dispersion. A comparison-ordered map gives O(n log(n+1)) worst-case time. The baseline extends every left endpoint in O(n squared) time and O(1) space. For tiny arrays it avoids table setup. Fixed small state spaces can use arrays after proving the range and offset. For arbitrary int sums, a direct-address array is not practical.

## Variants, failures and related patterns

Target-sum lookup uses state-target, XOR lookup uses state xor target, and parity palindrome queries use a finite set of neighboring masks. These are relations, not permission to blindly require equality. Earliest-index storage finds the longest span; a set finds existence. Prefix minimum is non-invertible. Lossy integer packing, int overflow, mutable keys and insert-before-query break correctness. [Composite keys](../notes/18-custom-hashing.md) explains exact pair equality. [Frequency mapping](earlier-state-frequency.md) explains multiplicity. [Practice](../problem-sets/equal-state-practice.md) covers 1221/525/1542 with separate solutions.
