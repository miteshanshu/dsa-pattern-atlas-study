# 354. Russian Doll Envelopes

## The statement

Envelopes given as width and height pairs, and the largest number that can be nested, each one strictly smaller than the next in both directions.

## Hints

1. Sort by width ascending, and by height descending where the widths are equal.
2. A nested chain is then a strictly increasing run of heights.
3. Patience sorting keeps the smallest possible tail for each run length, so one binary search per envelope finds where it goes.

## The solution

```java
    /** The largest number of envelopes that can be nested. */
    public static int maxEnvelopes(int[][] envelopes) {
        int[][] sorted = new int[envelopes.length][];
        for (int i = 0; i < envelopes.length; i++) {
            sorted[i] = new int[] {envelopes[i][0], envelopes[i][1]};
        }
        Arrays.sort(sorted, Comparator.<int[]>comparingInt(a -> a[0]).thenComparingInt(a -> -a[1]));
        int[] tails = new int[sorted.length];
        int size = 0;
        for (int[] envelope : sorted) {
            int low = 0;
            int high = size;
            while (low < high) {
                int mid = (low + high) >>> 1;
                if (tails[mid] < envelope[1]) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }
            tails[low] = envelope[1];
            if (low == size) {
                size++;
            }
        }
        return size;
    }
```

## Why the sort order matters

Widths ascending puts a wider envelope after a narrower one, so a chain can only run forwards. Heights descending inside one width keeps two envelopes of the same width from chaining, because the second one's height is smaller and the run of heights is strictly increasing.

## What it costs

The sort, then one binary search per envelope over the tails, so the envelopes times the logarithm of the envelopes. The tails array holds one height per run length.

## The equal-width case

Three envelopes of 1 by 1 answer 1, not 3, and that is the descending height rule doing its work rather than a special case.

![Diagram: russian doll envelopes](../diagrams/wis-solution-354.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort width up, height down] --> B[Walk the heights]
    B[Walk the heights] --> C[Binary search the tails]
    C[Binary search the tails] --> D[The longest run]
```

</details>
