# A length-only scan does not promise a valid final window

[Sliding Window](../README.md) | [Repository root](../../README.md)

## A different state is allowed

The repaired scan shrinks while invalid and can return a real range. lazyLength instead advances left at most once after each appended bit. Its conceptual width never decreases. On a valid append the width grows by one. On an invalid append the one left movement keeps the previous width. The current interval may still exceed the zero budget afterward.

For [1,1,0,0] and k=0, width grows to 2 on the initial ones. Each later zero causes one left movement. Final left is 2 and n-left is 2, but [2,4) consists of zeros and is invalid. The correct valid witness is [0,2). Returning [left,n) from this lazy method would be a real bug even though returning its length is correct.

## Why the length is still optimal

Whenever the width grows, the post-append zero count is affordable. That exact interval is a feasible witness for the new record width. A growth of one is the only way a larger width appears, so every recorded width has some feasible witness, though not necessarily the current final interval. The returned width cannot exceed the optimum.

For the other direction, suppose the returned width L is smaller than an optimal range [s,e). Width never decreases, so it is at most L throughout the scan. Just before reading index s, left cannot be greater than s. It cannot first cross from s to s+1 while reading an index before e, either. Such a move would require a prefix of the affordable optimal range to be invalid, which is impossible because zeros have nonnegative cost. After reading e-1, left is therefore at most s. The width is at least e-s, contradicting L < e-s. So the returned width cannot be smaller than the optimum.

The exact current zero count is still updated on each append and the one removed value. It is validity, not the count's accuracy, that may be absent. This must not be confused with keeping a stale historical maximum of ones or a frequency maximum from a different character-replacement problem.

## Choose the interface honestly

Use sliding or plan when range coordinates, flip positions, a trace of valid windows or earliest-start ties matter. Use lazyLength only for a number. Both scans are O(n) after checked copying; neither physically edits the array. A diagnostic cap in the repaired scan is unrelated to the lazy one-move rule.

In an interview I would not replace while with if and reuse the same proof. I would either keep repair, which is easier to audit, or explicitly explain the nondecreasing-width invariant and why current coordinates are not a witness. The [comparison](../comparisons/flips-budget-versus-deletion-and-parity.md) separates this optimization from changing the allowed operation.

## Visual reasoning

![Diagram: A length-only scan does not promise a valid final window](../diagrams/flips-lazy-length.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
A["Input 1,1,0,0 with budget 0"] --> B["First two values establish feasible width 2"]
B --> C["Each zero shifts left once; width stays 2"]
C --> D["Final conceptual range [2,4) is invalid"]
D --> E["Return length 2 only"]
B --> F["Actual witness remains [0,2)"]
E ~~~ F
```

</details>

The [editable diagram](../diagrams/flips-lazy-length.mmd) and [SVG export](../diagrams/flips-lazy-length.svg) keep this argument separate from the other guides.
