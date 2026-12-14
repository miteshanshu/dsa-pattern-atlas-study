# Solution: Number of Sub-arrays With Odd Sum (1524)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1524: given an array of integers `arr`, return the number of subarrays with an odd sum. Since the answer can be very large, return it modulo 10^9 + 7. Official limits: `1 <= arr.length <= 10^5` and `1 <= arr[i] <= 100`. Examples: `[1,3,5]` answers 4, `[2,4,6]` answers 0 and `[1,2,3,4,5,6,7]` answers 16.

![Diagram: Solution: Number of Sub-arrays With Odd Sum (1524)](../diagrams/subarray-sum-solution-1524.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Even counter starts at 1"] --> B
 B["Odd prefix adds the even count"] --> C
 C["Even prefix adds the odd count"] --> D
 D["Return the count modulo 10^9 + 7"]
```

</details>

[Editable diagram](../diagrams/subarray-sum-solution-1524.mmd).

## Approach

A subarray has an odd sum exactly when its two prefix sums have different parity. So the map of this lesson shrinks to two counters: how many even prefixes and how many odd prefixes have been seen. The empty prefix is even, so the even counter starts at 1. Walk the array, keep the parity of the running prefix, add the counter of the other parity to the count, then raise the counter of the current parity. The count can pass the `int` range on 100000 values, so the walk keeps a `long` and takes the modulus once at the end.

## Native code

```java
/** Standalone solution: only the parity of each prefix matters, so count the even and odd prefixes seen so far. */
public final class OddSumSubarrays {
    public int numOfSubarrays(int[] arr) {
        long even = 1, odd = 0, count = 0;
        int parity = 0;
        for (int v : arr) {
            parity ^= v & 1;
            if (parity == 1) {
                count += even;
                odd++;
            } else {
                count += odd;
                even++;
            }
        }
        return (int) (count % 1_000_000_007L);
    }
}
```

## Complexity

Time O(n). Space O(1): two counters instead of a map. The count of subarrays is at most `100000 * 100001 / 2`, which is about 5 billion, so it needs a `long` before the modulus.

## What was tested

The native class returns 4, 0 and 16 on the three official examples. In `SubarraySumPracticeTest` it matches the main class and a direct check that adds every window again, on 3000 random arrays of length 1 to 14 with values from 1 to 100, and 100000 ones give the closed-form count that the test computes itself. A separate harness compares the native class with its own direct check on 30000 random cases (seed 1026) and printed `ok 30000 seed 1026`. The saved official data has no Java method template, so the method names are my own choice and the classes were not run against an online judge.

## Mistakes to avoid

Starting the even counter at 0, which loses every subarray that begins at the first value. Counting the parity of single values instead of the parity of prefix sums. Taking the modulus inside the loop into an `int`, which hides the real count when debugging; the walk keeps a `long`. Answering with the count of odd values, which misses the odd subarrays that span several values, like `1 3 5`.

## A dry run on 1 3 5

Official example 1 answers 4. The even counter starts at 1 and the odd counter at 0.

- Value 1: the prefix parity is odd, so add the even counter 1 and raise the odd counter. Even 1, odd 1, total 1.
- Value 3: the parity is even, so add the odd counter 1 and raise the even counter. Even 2, odd 1, total 2.
- Value 5: the parity is odd, so add the even counter 2 and raise the odd counter. Even 2, odd 2, total 4.

The four odd subarrays are `1`, `1 3 5`, `3 5` and `5`. On `2 4 6` every prefix is even, so nothing is added and the answer is 0.

## Why two counters are enough

The sum of a subarray is the difference of two prefix sums, and a difference is odd exactly when the two ends have different parity. So the number of odd subarrays that end at a position is the number of earlier prefixes with the other parity, and the only state the walk needs is the two counts. This is the map of the lesson with two keys.
