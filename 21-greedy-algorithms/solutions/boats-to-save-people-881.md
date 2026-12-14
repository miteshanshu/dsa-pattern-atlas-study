[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 881. Boats to Save People

## The statement

Each boat carries at most two people and at most a given limit in weight. Given the weights of the people, return the fewest boats that carry everybody.

## Hints

1. Sort the weights and look at the heaviest person left.
2. That person must travel in some boat, so the only question is whether anyone can share it.
3. The lightest person left is the easiest to fit beside the heaviest, so try that pair first.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;

/**
 * Counts the fewest boats that carry everyone, pairing the heaviest person with the lightest who still fits.
 *
 * <p>Each boat takes at most two people and at most the limit in weight. Sorting the weights and putting a
 * pointer at each end is the whole reading: the heaviest person left must travel in some boat, and if the
 * lightest person left cannot share it then nobody can, so the heaviest travels alone. When the lightest does
 * fit, sharing costs nothing and saves a boat, so both leave together.</p>
 */
public final class Q881 {

    private Q881() {
    }

    /** The fewest boats that carry every person, two at most to a boat. */
    public static int numRescueBoats(int[] people, int limit) {
        int[] weights = Arrays.copyOf(people, people.length);
        Arrays.sort(weights);
        int light = 0;
        int heavy = weights.length - 1;
        int boats = 0;
        while (light <= heavy) {
            if (weights[light] + weights[heavy] <= limit) {
                light++;
            }
            heavy--;
            boats++;
        }
        return boats;
    }

    /** The fewest boats by trying every pairing of the people, for small rows only. */
    public static int brute(int[] people, int limit) {
        int[] weights = Arrays.copyOf(people, people.length);
        Arrays.sort(weights);
        return load(weights, 0, new boolean[weights.length], limit);
    }

    private static int load(int[] weights, int seated, boolean[] used, int limit) {
        int first = -1;
        for (int i = 0; i < weights.length; i++) {
            if (!used[i]) {
                first = i;
                break;
            }
        }
        if (first < 0) {
            return 0;
        }
        used[first] = true;
        int best = 1 + load(weights, seated + 1, used, limit);
        for (int j = first + 1; j < weights.length; j++) {
            if (!used[j] && weights[first] + weights[j] <= limit) {
                used[j] = true;
                best = Math.min(best, 1 + load(weights, seated + 2, used, limit));
                used[j] = false;
            }
        }
        used[first] = false;
        return best;
    }
}
```

## What it costs

One sort and one pass with a pointer at each end, so the weights once after sorting, and no extra space beyond the sorted copy.

## On the official examples

- 1 and 2 with a limit of 3 fit together, so one boat.
- 3, 2, 2, 1 with a limit of 3 gives three boats: 1 with 2, then 2 alone, then 3 alone.
- 3, 5, 3, 4 with a limit of 5 gives four boats, because 3 and 3 cannot share and neither can 4 with anybody.

## Why the lightest partner

The heaviest person left must travel in some boat. If the lightest person left cannot share that boat, nobody can, because everyone else is at least as heavy. If the lightest can share it, sharing costs no extra boat and leaves the rest of the people no harder to place than if the heaviest had gone alone. That is the row's exchange argument with the pointer at the other end.

![Diagram: the heaviest takes the lightest who fits](../diagrams/asg-solution-881.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the weights"] --> B["Heaviest left must travel"]
 B --> C["Try the lightest beside it"]
 C --> D["Fits: they share a boat"]
 D --> E["No fit: it goes alone"]
 E --> F["Count the boats"]
```

</details>

## Where to read next

- [Sorted pair search](../../patterns/fixed-anchor-pair-search.md)
- [Array Partition](array-partition-561.md)
- [The row that teaches the reading](../notes/11-assign-cookies.md)
