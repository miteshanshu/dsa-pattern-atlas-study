[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 376. Wiggle Subsequence

## The statement

A sequence wiggles when the differences between successive values strictly alternate in sign, and the first difference may have either sign. A sequence of one value, or of two different values, counts as a wiggle. Return the length of the longest wiggle subsequence.

## Hints

1. Read the differences in order and keep the sign of the last one that was not zero.
2. Count a value whenever the sign changes, because a change of sign is a new turn in the wiggle.
3. Skip equal neighbours, since a zero difference is not a change of direction.

## The solution

```java
package atlas.greedy;

/** LeetCode 376. Wiggle Subsequence. */
public final class Q376 {

    private Q376() {
    }

    /**
     * Returns the length of the longest subsequence whose differences alternate in sign.
     *
     * @param nums the sequence
     * @return the longest wiggle subsequence length
     */
    public static int wiggleMaxLength(int[] nums) {
        if (nums.length < 2) {
            return nums.length;
        }
        int length = 1;
        int direction = 0;
        for (int at = 1; at < nums.length; at++) {
            int step = Integer.compare(nums[at], nums[at - 1]);
            if (step == 0) {
                continue;
            }
            if (direction == 0 || step != direction) {
                length++;
                direction = step;
            }
        }
        return length;
    }

    /** Finds the longest alternating subsequence by trying every earlier element, for small inputs. */
    public static int brute(int[] nums) {
        int size = nums.length;
        if (size < 2) {
            return size;
        }
        int[] up = new int[size];
        int[] down = new int[size];
        int best = 1;
        for (int at = 0; at < size; at++) {
            up[at] = 1;
            down[at] = 1;
            for (int before = 0; before < at; before++) {
                if (nums[at] > nums[before]) {
                    up[at] = Math.max(up[at], down[before] + 1);
                } else if (nums[at] < nums[before]) {
                    down[at] = Math.max(down[at], up[before] + 1);
                }
            }
            best = Math.max(best, Math.max(up[at], down[at]));
        }
        return best;
    }
}
```

## What it costs

One pass over the values and two counters, so the values once and no extra space. The search in the same file tries every earlier value for every value and costs the values squared.

## On the official examples

- 1, 7, 4, 9, 2, 5 alternates at every step, so the whole array is a wiggle of 6.
- The ten-value example has two rising steps in a row near the middle, so one of them is dropped and the answer is 7.
- 1 through 9 has every difference positive, so only one turn is possible and the answer is 2.

## Why counting the turns is enough

Each turn needs one value, and no two turns can share a value, so the number of turns plus one is a bound on any wiggle subsequence. Reading the values in order and keeping one value per turn reaches that bound, because a rising run only needs its highest value and a falling run only its lowest, and dropping the values in between never removes a turn.

That is the row's reading applied to a sequence instead of to neighbours with sweets: the answer comes from the structure of the runs, and the values themselves are only there to tell you where a run ends.

![Diagram: Count the changes of direction and skip the equal steps](../diagrams/cdy-solution-376.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the differences in order] --> B[Count a change of direction]
  B[Count a change of direction] --> C[Ignore the equal steps]
  C[Ignore the equal steps] --> D[The count is the longest wiggle]
```

</details>

## Where to read next

- [Two-Pass Greedy](../../patterns/two-pass-greedy.md)
- [Valid Mountain Array](valid-mountain-array-941.md)
- [The row that teaches the reading](../notes/10-candy-distribution.md)
