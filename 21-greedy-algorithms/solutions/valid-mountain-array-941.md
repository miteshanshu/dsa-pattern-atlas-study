[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 941. Valid Mountain Array

## The statement

An array is a mountain when it has at least three values, rises strictly to one peak, and then falls strictly to its end. Return whether the array is a mountain.

## Hints

1. Climb from the first value while the next value is strictly higher.
2. The climb must stop somewhere inside the array, so a peak at either end means there is no mountain.
3. Descend from the peak while the next value is strictly lower, and the descent has to reach the last index.

## The solution

```java
package atlas.greedy;

/** LeetCode 941. Valid Mountain Array. */
public final class Q941 {

    private Q941() {
    }

    /**
     * Returns whether the array rises strictly to one peak and then falls strictly to its end.
     *
     * @param arr the array to test
     * @return true when the array is a mountain
     */
    public static boolean validMountainArray(int[] arr) {
        int at = 0;
        while (at + 1 < arr.length && arr[at] < arr[at + 1]) {
            at++;
        }
        if (at == 0 || at == arr.length - 1) {
            return false;
        }
        while (at + 1 < arr.length && arr[at] > arr[at + 1]) {
            at++;
        }
        return at == arr.length - 1;
    }

    /** Tries every peak and checks both slopes in full, for small inputs. */
    public static boolean brute(int[] arr) {
        if (arr.length < 3) {
            return false;
        }
        for (int peak = 1; peak < arr.length - 1; peak++) {
            boolean mountain = true;
            for (int at = 0; at < peak && mountain; at++) {
                mountain = arr[at] < arr[at + 1];
            }
            for (int at = peak; at < arr.length - 1 && mountain; at++) {
                mountain = arr[at] > arr[at + 1];
            }
            if (mountain) {
                return true;
            }
        }
        return false;
    }
}
```

## What it costs

One pass from each side of the peak, so the values once, and no extra space. The two loops meet at the peak rather than overlapping.

## On the official examples

- 2, 1 is too short and falls only, so false.
- 3, 5, 5 climbs and then repeats its peak, and the strict descent never starts, so false.
- 0, 3, 2, 1 climbs to 3 and falls to the end, so true.

## Why both slopes are needed

The rule mentions each value's two neighbours, and a climb alone only checks the left one. That is the row's argument in its smallest form: an array that rises to its last value satisfies every left-hand comparison and is still not a mountain, because the right-hand side never falls. The climb and the descent are the two passes, and the peak is where they meet.

![Diagram: Climb, check the peak is inside, descend](../diagrams/cdy-solution-941.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Climb while the next value is higher] --> B[The peak cannot be an end]
  B[The peak cannot be an end] --> C[Descend to the end]
  C[Descend to the end] --> D[Both slopes have to exist]
```

</details>

## Where to read next

- [Two-Pass Greedy](../../patterns/two-pass-greedy.md)
- [Wiggle Subsequence](wiggle-subsequence-376.md)
- [The row that teaches the reading](../notes/10-candy-distribution.md)
