# Watch both sides meet at the first qualifying coordinate

[Main guide](../06-searching-algorithms/notes/05-lower-bound.md)

Use `[1,3,3,3,8,12]` and target three. Index zero is false for the question value-at-least-three. Every later index is true. The goal is the transition at one, not an arbitrary matching value.


![Diagram: Watch both sides meet at the first qualifying coordinate](diagrams/lower-bound-boundary-convergence.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values: 1, 3, 3, 3, 8, 12. Target: 3"] --> B["Bounds 0 to 6. Probe index 3: true"]
 B --> C["Bounds 0 to 3. Probe index 1: true"]
 C --> D["Bounds 0 to 1. Probe index 0: false"]
 D --> E["Bounds 1 to 1: return index 1"]
 E --> F["Index 0 fails. Every later selected index passes"]
```

</details>

## Duplicate run

| Unknown elements before probe | Probe and answer | Next unknown elements |
|---|---|---|
| `[0,6)` | index 3 holds 3, true | `[0,3)` |
| `[0,3)` | index 1 holds 3, true | `[0,1)` |
| `[0,1)` | index 0 holds 1, false | `[1,1)` |

In the first row, middle three is a valid answer but may be too late. Keeping it as high retains boundary candidates zero through three. It no longer belongs to the unknown element interval, because it has been classified true. That is consistent: unknown elements and possible boundary coordinates are not the same set.

The second true response classifies index one and every later element as true. The final false response proves index zero fails. Low and high now both equal one. The library trace records exactly these three steps and returns one. Returning at either equal midpoint would skip the proof that earlier positions fail.

## No qualifying element

Use target thirteen. The first midpoint is three, value three, false, so low becomes four. The next interval `[4,6)` probes index five, value twelve, false, so low becomes six. Now low equals high equals six. There were two probes, not three, and neither touched index six. Returning six reports an empty true suffix. Reading `a[6]` afterward would be a caller bug.

For target zero, every element is true. Midpoints three, one and zero move high left until both endpoints equal zero. All-true and all-false are ordinary boundary cases, not exceptional inputs. An initially empty interval `[2,2)` immediately returns two without choosing a midpoint.

## Selected coordinates

Take `[99,-4,2,2,9,-99]`, selected `[1,5)` and target two. The first midpoint is three, value two, true, so high becomes three. Midpoint two is also true, so high becomes two. Midpoint one is false, so low becomes two. The answer is original index two, not selected offset one. The exterior 99 and minus 99 never participate in the selected-order requirement.

Selecting only `[3,5)` changes the result to three. It is the first qualifying position inside that selection even though a duplicate lies outside it. There is no promise about earlier positions outside from. A range ending before every qualifying element returns that range's to, which need not be the array length.

## Virtual endpoint arithmetic

A predicate can stand in for a huge implicit array. Search `[0,Integer.MAX_VALUE)` with `i >= Integer.MAX_VALUE-1`. Distance midpoint arithmetic remains nonnegative and bounded; the result is the last real candidate. With an always-false callback the result is Integer.MAX_VALUE, which is never passed into the callback. The tests exercise both without allocation.

For First Bad Version, versions run one through n and at least one is bad. The generic wrapper searches zero-based i and calls the API with i plus one. The largest probed i is n minus one, so that addition is safe even at maximum n. The ordinary judge solution instead keeps a closed interval `[1,n]`. These are two valid representations, not interchangeable endpoint updates.
