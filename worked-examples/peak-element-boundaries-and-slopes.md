# Follow the boundaries, not the largest value

[Lesson](../06-searching-algorithms/notes/11-find-peak-element.md) · [Pattern](../patterns/binary-search-on-adjacent-comparisons.md) · [Repository](../README.md)

## Discard a larger peak safely

![Diagram: Follow the boundaries, not the largest value](diagrams/peak-element-boundaries-and-slopes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["[0,5]: missing outer neighbours"] --> B["Rise at 2 to 3: keep [3,5]"]
 B --> C["Left certificate: a[2] less than a[3]"]
 C --> D["Fall at 4 to 5: keep [3,4]"]
 D --> E["Right certificate: a[4] greater than a[5]"]
 E --> F["Rise at 3 to 4: keep [4,4]"]
 F --> G["Index4 beats both original neighbours"]
```

</details>

Input `[1,9,1,2,3,2]` has peaks at 1 and 4. The direct scan returns 1. The adjacent-comparison search returns 4. The returned indices differ because the contract permits either answer.

At `low=0,high=5`, midpoint 2 compares 1 and 2. The edge rises, so keep `[3,5]`. The new left boundary is certified by `a[2]=1 < a[3]=2`. The right boundary is still the end of the array.

At `low=3,high=5`, midpoint 4 compares 3 and 2. The edge falls, so keep `[3,4]`. The left boundary remains 1<2, while the new right boundary is `a[4]=3 > a[5]=2`.

At `low=3,high=4`, midpoint 3 compares 2 and 3. Keep `[4,4]`. The new left fact is `a[3]=2 < a[4]=3`. The right fact is still 3>2. Index 4 therefore beats both original neighbours.

## Official 162 multi-peak example

For `[1,2,1,3,5,6,4]`, begin with `[0,6]`. Midpoint 3 compares 3<5 and keeps `[4,6]`. Midpoint 5 compares 6>4 and keeps `[4,5]`. Midpoint 4 compares 5<6 and keeps `[5,5]`. Return 5. Index 1 would also satisfy the official problem, but this deterministic loop chooses 5.

## An endpoint is a real answer

For `[5,4,3,2]`, the intervals are `[0,3]`, `[0,1]`, `[0,0]`. Index 0 only needs to exceed index 1. A singleton containing `Integer.MIN_VALUE` is also a peak because it has no real neighbours. There is no comparison with a fabricated minimum sentinel.

For increasing `[2,4,6,8]`, each rising midpoint keeps the right side and the answer is 3. For two values, midpoint equals the left bound, while `mid+1` is the right bound. Either branch finishes immediately.

## When a plateau changes the answer space

On `[1,2,2,1]`, the unchecked loop first compares the two 2 s and takes its else branch. It eventually returns 1. That index ties its right neighbour and is not a strict peak. The checked method rejects the input, while the generic linear strict scan returns `-1`.

This is not an off-by-one issue to patch after the fact. Strict peaks are not guaranteed on arbitrary plateau inputs. Choosing a weak-peak definition would make the 2 s acceptable, but changes the question.

## Read the executable trace

Run the [demo](../06-searching-algorithms/src/main/java/atlas/searching/PeakElementDemo.java). Its first two outputs are 1 and 5 for the official multi-peak array, from the first-peak scan and any-peak search. The immutable trace records old bounds, midpoint values and new bounds. It does not store the input array.

Each trace step must shorten the interval, preserve both outside-boundary inequalities and retain at least one strict peak according to an independent neighbour scan. These are the properties checked by the tests, not an assumption that both algorithms return the same index.
