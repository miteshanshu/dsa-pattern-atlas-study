# The range reading: growing the covered stretch

![Diagram: the covered stretch growing over ranges](../diagrams/icv-clips.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The covered stretch starts at zero] --> B[Consider ranges that start inside it]
    B[Consider ranges that start inside it] --> C[Keep the one that ends furthest]
    C[Keep the one that ends furthest] --> D[The stretch grows to that end]
    D[The stretch grows to that end] --> E[Count one more range]
    E[Count one more range] --> F[Nothing extends it means a gap]
```

</details>

## The rule

Sort the ranges by start. The covered stretch begins at zero, and while it has not reached the target, read every range that starts inside the stretch and keep the one that ends furthest; the stretch grows to that end and the count rises by one. If no range extends the stretch, the target cannot be covered.

```java
    /** Fewest ranges whose union covers [0, target], or -1 when a gap stops the stretch. */
    public static int minClips(int[][] ranges, int target) {
        if (target <= 0) {
            return 0;
        }
        if (ranges == null || ranges.length == 0) {
            return -1;
        }
        int[][] sorted = new int[ranges.length][];
        for (int i = 0; i < ranges.length; i++) {
            sorted[i] = new int[] {Math.max(0, ranges[i][0]), Math.min(ranges[i][1], target)};
        }
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[0]));
        int covered = 0;
        int count = 0;
        int at = 0;
        while (covered < target) {
            int best = covered;
            while (at < sorted.length && sorted[at][0] <= covered) {
                if (sorted[at][1] > best) {
                    best = sorted[at][1];
                }
                at++;
            }
            if (best <= covered) {
                return -1;
            }
            covered = best;
            count++;
        }
        return count;
    }
```

## Why the furthest end is the right pick

Any range that starts inside the stretch covers the stretch's end, so taking the one that ends furthest leaves the most room and can never need more ranges than a shorter pick: whatever a shorter range could reach next, the longest one already covers. That exchange is what makes the greedy choice exact.

## Why a gap is final

Once no range starts inside the stretch, every remaining range starts after it, and no set of them can cover the position at the stretch's end. The reading reports minus one there rather than continuing.

## Why the ends are clipped

A range that reaches past the target covers it, and a range that starts before zero covers from zero. Clipping both ends keeps the count of ranges the same and stops a range from claiming coverage it does not have.

## Where to read next

- [The array reading](icv-jumps.md)
- [The four questions side by side](../comparisons/icv-forms.md)
- [Greedy Range Expansion](../../patterns/greedy-range-expansion.md)
