# Why one pass is enough

## The rule

Sort on the left end, carry the open piece, and absorb every interval that starts before the carried end. Absorbing is safe because the union of two intervals that share a point is one interval, so joining them cannot cost a later choice anything. Closing is safe because the list is sorted: if the next start is past the carried end, every later interval starts at least as far right, so none of them can reach back and bridge the gap.

That is the whole argument, and it is why the scan is not a search. Nothing is ever undone, and no interval is ever compared with anything but the open piece.

## The closed boundary

The row uses closed intervals, so the test is `interval[0] <= current[1]` and two intervals that meet at one point are one piece. Intervals 1 to 2 and 2 to 3 join at 2; intervals 1 to 2 and 3 to 4 do not join, because 3 is past 2.

The half-open reading used by the two practice problems flips that boundary: a booking that starts exactly when another ends is accepted, because the two half-open stretches share no point.

## The carried end only grows

The open piece never shrinks, because absorbing takes the larger of the two ends. That is what makes a nested interval free: 1 to 10 absorbs 2 to 3 without changing, and the scan keeps going. It also means the scan needs one carried value and no stack.

```java
            } else if (interval[0] <= current[1]) {
                current[1] = Math.max(current[1], interval[1]);
            } else {
```

## What the argument does not cover

The argument is about joining, not about choosing. It says nothing about how many intervals fit without sharing a point, because that question throws intervals away rather than joining them, and it needs the right end instead.

## What the row checks

The scan is compared with a repair reading that joins any two intervals sharing a point until none are left, on every triple drawn from a small pool and on two hundred random collections. The harness repeats both on three hundred collections and checks that the union covers exactly the same points as the input.

![Diagram: the scan](../diagrams/mrg-scan.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the left end] --> B[Next start past the end]
    B --> C[No later interval can bridge]
    C --> D[Close the piece]
    D --> E[Start the next one]
```

</details>
