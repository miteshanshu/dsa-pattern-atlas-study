# Modular Indexing

Modular indexing turns an unbounded logical position into one legal position on a finite ring. For a right rotation of length m, original position i belongs at (i+s) modulo m. The important step is deciding whether an expression describes a source or a destination. The same plus sign can appear in a left-rotation source lookup and a right-rotation destination lookup.

## Recognition and required conditions

Look for cyclic positions, periodic movement or a boundary that wraps back to zero. First state the physical range and the meaning of a positive distance. A modulo operation alone does not preserve values and does not make an arbitrary expression safe. The modulus must be positive whenever the expression runs, and any arithmetic before the remainder must also fit its type.

Here a complete half-open range is validated. The core accepts every int payload and a signed long right distance. For an empty range it returns an empty fresh result before a loop can divide by zero. Signed normalization uses Math.floorMod with a positive long length. It returns a residue from zero through length-1 without negating the distance. Read [method contracts](method-contracts.md) and [the complete source note](../04-arrays/notes/06-array-rotation.md).

## Why the rotation map is a permutation

Suppose two legal original indices map to the same residue. Their difference must be a multiple of m. Since both lie in [0,m), the difference has magnitude less than m and must be zero. Thus no two originals collide. There are m originals and m destinations, so every destination receives exactly one original.

That proof is specific to addition by a fixed shift. Multiplication by two modulo six, for example, maps both zero and three to zero. It is not a permutation. A cyclic replacement algorithm cannot be applied to every modular expression without proving uniqueness and complete coverage first.

![Diagram: modular indexing](diagrams/modular-indexing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Five positions, right shift 2<br/>Original indices 0,1,2,3,4"] --> B["Destination indices 2,3,4,0,1<br/>Each occurs exactly once"]
 B --> C["Fresh result reads unchanged input<br/>Old values 1,2,3,4,5 become 4,5,1,2,3"]
 C --> D["Signed distance -3 normalizes to 2<br/>Normalize before indexing<br/>Handle empty before any division"]
 D --> E["A view offset is a different API<br/>It does not mutate the original object"]
```

</details>

[Editable source](diagrams/modular-indexing.mmd).


This exact compiled method uses the class's checkedLength and step helpers. They validate the whole range and perform signed normalization. The [complete class](../04-arrays/src/main/java/atlas/arrays/RangeRotations.java) contains them. This is a method extract, not a standalone judge submission.

## Template implementation

```java
  public static int[] copiedRange(int[] values, int from, int to, long distance) {
    int length = checkedLength(values, from, to);
    int[] result = new int[length];
    int shift = step(distance, length);
    for (int old = 0; old < length; old++) {
      int destination = (int) (((long) old + shift) % length);
      result[destination] = values[from + old];
    }
    return result;
  }
```

## Trace the positions, then the values

For five original slots and right shift two, original indices zero, one, two, three and four go to two, three, four, zero and one. Reading values [1,2,3,4,5] from untouched input fills result as [4,5,1,2,3]. In the range API, those result positions are local. Reading uses from+old, but writing uses destination in the new shorter array. Adding from to the new output index would use the wrong coordinate system.

Before each iteration, every earlier original slot is already placed correctly in result and all input slots still hold their originals. Destination uniqueness prevents a later write from undoing an earlier placement. The original index increases until it reaches m. This proves the complete mapping and termination without an overwrite dependency.

## Numeric and storage analysis

The code casts old to long before adding shift. Casting the result of an overflowing int addition would be too late. from+old is separately safe because validated endpoints guarantee it is at most to-1. These are different additions with different bounds.

Normalization uses fixed-width arithmetic. A fresh range copy takes Theta(m+1) time including allocation and exactly m retained output slots, with constant scalar auxiliary state. A zero shift still needs an independent result. In contrast, a zero-shift mutator may do constant work. Returning a view with an offset avoids copying only by changing independence, lifetime and mutation semantics.

## Variants, mistakes and failure conditions

A destination formula pushes an original forward; a source formula asks where a requested result position reads from. Derive one from the other rather than replacing an index name mechanically. Official 189 requests right movement, while official 1752 describes its note with a positive left source lookup. That difference does not affect whether some sorted rotation exists, but it absolutely affects a requested rotated result.

Java remainder can be negative for a negative dividend. Adding the modulus once is insufficient for arbitrary negative longs, and absolute value fails on Long.MIN_VALUE. Empty input must be handled before division. `% m` cannot repair a prior arithmetic overflow. A fresh array must be copied back when the API instead promises to mutate the caller's original object.

A modular map does not prove sortedness, preserve an overwritten source, or remove the need for cycle decomposition. Use [Reversal Algorithm](reversal-algorithm.md) when adjacent blocks can be exchanged through mirror operations. Use [Cyclic Replacement](cyclic-replacement.md) when the permutation must be realized in place through destinations. The [comparison](../comparisons/rotation-mapping-vs-reversal-vs-cycles.md) keeps those conditions separate.

## Practice and revision

[Rotate Array](../problem-sets/rotate-array.md) compares buffer copyback with two constant-workspace alternatives. [Check if Array Is Sorted and Rotated](../problem-sets/check-if-array-is-sorted-and-rotated.md) uses circular adjacency without building a rotated array.

What makes the mapped output legal? A positive modulus and safe pre-remainder arithmetic. What makes it a permutation? Injectivity over exactly m legal indices. Why is returned storage not constant? The new result has m payload slots. Why does the source/destination distinction matter? A plus offset can describe opposite physical directions depending on which side is being indexed.

[Source note](../04-arrays/notes/06-array-rotation.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Root](../README.md)
