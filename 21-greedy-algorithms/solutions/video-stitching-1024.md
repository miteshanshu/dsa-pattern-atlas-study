[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 1024. Video Stitching

## The statement

An event lasts a given number of seconds and is recorded in clips, each with a start and an end. Clips may be cut into pieces freely and may overlap. Return the fewest clips whose pieces cover the whole event, or minus one when no selection can.

## Hints

1. What matters is how far the covered stretch reaches, not which clips were used.
2. Sort the clips by their start, and at each step extend the covered end with every clip that starts at or before it.
3. If no clip extends the end, the event cannot be covered, and the answer is minus one.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;

/** LeetCode 1024. Video Stitching. */
public final class Q1024 {

    private Q1024() {
    }

    /**
     * Returns the fewest clips whose segments cover the whole event, or minus one when they cannot.
     *
     * @param clips the start and the end of every clip
     * @param time the length of the event to cover
     * @return the fewest clips, or minus one
     */
    public static int videoStitching(int[][] clips, int time) {
        int[][] byStart = clips.clone();
        Arrays.sort(byStart, (one, other) -> Integer.compare(one[0], other[0]));
        int covered = 0;
        int used = 0;
        int at = 0;
        while (covered < time) {
            int furthest = covered;
            while (at < byStart.length && byStart[at][0] <= covered) {
                if (byStart[at][1] > furthest) {
                    furthest = byStart[at][1];
                }
                at++;
            }
            if (furthest == covered) {
                return -1;
            }
            covered = furthest;
            used++;
        }
        return used;
    }

    /** Tries every subset of the clips, for small inputs. */
    public static int brute(int[][] clips, int time) {
        int best = -1;
        for (int mask = 0; mask < (1 << clips.length); mask++) {
            boolean covers = true;
            for (int second = 0; second < time && covers; second++) {
                boolean here = false;
                for (int i = 0; i < clips.length; i++) {
                    if ((mask & (1 << i)) != 0 && clips[i][0] <= second && second < clips[i][1]) {
                        here = true;
                        break;
                    }
                }
                covers = here;
            }
            if (covers) {
                int used = Integer.bitCount(mask);
                if (best == -1 || used < best) {
                    best = used;
                }
            }
        }
        return best;
    }
}
```

## What it costs

A sort of the clips and one pass over them, so the clips times the logarithm of the clips, and every clip is read once. The search in the same file tries every subset of the clips and costs two to the power of the clips.

## On the official examples

- The six clips over ten seconds take three: one clip covers the start, one covers the end, and the long clip in the middle joins them.
- Two clips that cover one to two seconds cannot cover five seconds, and the answer is minus one.
- Two clips that meet end to start over four seconds take two.

## Why it is the same expansion

The covered stretch is a range of seconds, exactly as a level is a range of indexes. Extending it with every clip that starts at or before its end is the same move as raising the reach with every index inside the level, and counting one clip per extension is the same count as counting one jump per level.

The difference is the failure case. An array of jump lengths always offers something from an index inside the reach, so a jump game can only fail by running out of reach; clips can leave a gap that no clip spans, and then the covered end does not move at all. That is the case the reading reports as minus one.

![Diagram: Extend the covered end and count the clips](../diagrams/rng-solution-1024.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the clips by start] --> B[Extend the covered end]
  B[Extend the covered end] --> C[Count the clips used]
  C[Count the clips used] --> D[Stop when the end is covered]
```

</details>

## Where to read next

- [Greedy Range Expansion](../../patterns/greedy-range-expansion.md)
- [Jump Game II](jump-game-ii-45.md)
- [The row that teaches the reading](../notes/08-jump-game-ii.md)
