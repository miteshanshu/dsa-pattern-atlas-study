# Bit flags for independent boolean state

## Central idea

Use one bit per independent flag when the state fits the chosen machine word. A mask selects which bit an operation changes or inspects.

## Why it works

A mask with only bit k set leaves all other positions unchanged under OR. This gives a compact representation with predictable fixed-width operations.

## Recognition clues

A small fixed set of on/off features, membership states or later subset-state encoding.

## Preconditions

Give every bit a documented meaning. For an int, accept only indices 0 through 31 unless a different explicit representation is used.

## Typical problem types

Setting flags, clearing flags, toggling flags and checking whether a feature is present.

## Template implementation

```java
  public static int setFlag(int state, int bit) {
    if (bit < 0 || bit >= 32) throw new IllegalArgumentException("Bit index outside 0..31");
    return state | (1 << bit);
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/NumericPatterns.java). This class provides `NumericPatterns.setFlag`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

Setting bit 3 of binary 0010 produces 1010, decimal 10. Setting it again leaves the same state.

## Step-by-step dry run

Create mask 0001 shifted three positions, giving 1000. OR with 0010 to get 1010.

## Pattern-specific diagram

![Diagram: bit flags](diagrams/bit-flags.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["flag state 0010"] --> C["OR"]
 B["mask 1000"] --> C
 C --> D["new state 1010"]
```

</details>

[Editable source](diagrams/bit-flags.mmd).

## Complexity

O(1) time and auxiliary space for a single int mask. A many-word BitSet operation may depend on the number of words touched.

## Common variants

AND for membership, AND with a complemented mask for clearing, XOR for toggling, long masks for 64 positions and BitSet for larger sets.

## Common mistakes

Using XOR when the intention is idempotent setting, forgetting shift-distance masking, or treating a negative signed mask as automatically invalid.

## Failure conditions

One int cannot represent arbitrarily many flags. A bit does not store a frequency greater than one without a different encoding.

## Alternative patterns

Use a boolean array for clarity or a set for sparse, dynamically named membership.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/number-of-1-bits.md). 

## Related patterns

[Numeric conversion before calculation](numeric-conversion.md) | [Case analysis and guarded branching](case-analysis.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
