# Cyclic Replacement

Cyclic replacement realizes a permutation by following the destination of one saved original value. Before replacing a destination, save the value it currently owns. That displaced original becomes the next carried value. The cycle closes when the destination returns to its starting index.

## Recognition and preconditions

Use this when every original position has one known destination and those destinations form a permutation of the same finite positions. Rotation supplies destination (i+s) modulo m. The map must be bijective. An arbitrary graph of index transitions can merge paths or lose values, so merely seeing a cycle is not enough.

The operation changes caller-owned storage. Every int payload remains legal, including both endpoints and duplicates; payloads cannot act as visited sentinels. A constant-workspace implementation must justify how it finds all disjoint cycles without hiding a visited array. Read [Modular Indexing](modular-indexing.md), [safe overwrite handling](in-place-swapping.md) and the [core range contract](../04-arrays/notes/06-array-rotation.md).

## Why the carried value is sufficient

At the start of one cycle, carried holds the original from its starting position. The next index is exactly that original's final destination. Saving displaced before the write preserves the original needed by the next step. The write therefore settles one required position while retaining the next necessary original in a scalar.

No position is revisited before the cycle closes. At closure, the final carried value belongs in the starting slot, completing that route. The extra displaced value read from the start is no longer needed after the closing write. Other cycles are untouched, so their originals remain available for later starts.

![Diagram: cyclic replacement](diagrams/cyclic-replacement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Six slots, right shift 2<br/>Carry original value 0 from index 0"] --> B["Destination 2: save displaced 2<br/>Write carried 0 at index 2"]
 B --> C["Destination 4: save displaced 4<br/>Write carried 2 at index 4"]
 C --> D["Destination 0: write carried 4<br/>First cycle closes after three placements"]
 D --> E["A second cycle starts at index 1<br/>Destinations 3,5,1 settle the other slots"]
 E --> F["All six positions finish exactly once<br/>A carried value prevents overwrite loss"]
```

</details>

[Editable source](diagrams/cyclic-replacement.mmd).


These exact compiled methods use checkedLength and step from the [complete RangeRotations class](../04-arrays/src/main/java/atlas/arrays/RangeRotations.java). They validate the complete range and normalize the signed distance. The extract is not a standalone class.

## Template implementation

```java
  public static void byCycles(int[] values, int from, int to, long distance) {
    int length = checkedLength(values, from, to);
    int shift = step(distance, length);
    if (shift == 0) return;
    int cycles = gcd(length, shift);
    for (int start = 0; start < cycles; start++) {
      int position = start;
      int carried = values[from + start];
      do {
        int destination = (int) (((long) position + shift) % length);
        int displaced = values[from + destination];
        values[from + destination] = carried;
        carried = displaced;
        position = destination;
      } while (position != start);
    }
  }

  private static int gcd(int a, int b) {
    while (b != 0) {
      int remainder = a % b;
      a = b;
      b = remainder;
    }
    return a;
  }
```

## Worked example and all-cycle proof

For [0,1,2,3,4,5] and right shift two, start zero. Carry zero to two, carry displaced two to four, then carry displaced four to zero. The array is now [4,1,0,3,2,5]. This is not the full answer. Start one, carry one to three, three to five and five to one. The final array is [4,5,0,1,2,3]. Each cycle made three placements.

Let g=gcd(m,s). Returning to the starting slot after t steps means m divides t*s. Write m=g*u and s=g*v, with u and v coprime. Then u divides t*v, which requires u to divide t. The least positive return count is u=m/g.

Every route stays in one remainder class modulo g because adding s cannot change that remainder. A route contains m/g positions, exactly the number in that class. Starts zero through g-1 therefore cover all positions without overlap. This proves both the outer loop's completeness and total termination. One route alone works only when g is one.

## Costs and variants

For nonzero normalized shift, the g cycles make g*(m/g)=m destination writes. Euclid's gcd calculation takes logarithmic work and fits within the overall linear bound. Scalar indices, a carried value, a displaced value and the gcd calculation use constant auxiliary space. Zero shift is a constant-work early return. No input-sized visited state is allocated.

The standalone 189 practice uses a total placement counter instead of computing gcd. It advances starting indices until exactly n placements finish. Consecutive starts below g belong to the distinct remainder classes, so the counter reaches n before a duplicate class is begun. It is another termination mechanism for this specific rotation map, not a license to restart arbitrary cycles without tracking progress.

A pull-based hole-filling cycle can also be correct, but its next-source formula has the opposite direction from a pushed destination formula. Do not mix the two update rules. A recursive traversal would add stack storage not present in this iterative implementation.

## Mistakes, alternatives and practice

Overwriting before saving loses an original. Stopping after the first return leaves other gcd classes unfinished. Stopping based on repeated payload values fails when different positions contain equal values. Marking visits with a special int destroys a legal payload contract. Advancing by an unchecked int addition can overflow before the remainder is taken.

[Reversal Algorithm](reversal-algorithm.md) offers a simpler contiguous-block proof with constant workspace. A fresh [Modular Indexing](modular-indexing.md) result avoids overwrite lifetime entirely but needs result slots. [Rotate Array](../problem-sets/rotate-array.md), Medium 189, supplies the actual mutation practice. [Sorted rotation recognition](../problem-sets/check-if-array-is-sorted-and-rotated.md), Easy 1752, does not need to construct cycles at all.

Why are duplicate values harmless? The route is about indices, not payload equality. Why start exactly g routes? Each is one distinct residue class. Why save displaced before writing? That slot still owns the next unplaced original. Why do two nested loops still give linear work? They partition m positions rather than each independently visiting all m.

[Comparison](../comparisons/rotation-mapping-vs-reversal-vs-cycles.md) | [Source note](../04-arrays/notes/06-array-rotation.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Root](../README.md)
