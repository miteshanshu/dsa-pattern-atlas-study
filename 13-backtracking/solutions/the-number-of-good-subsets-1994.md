# 1994 The Number of Good Subsets

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

Given an array of values from 1 to 30, count the subsets whose product is a product of one or more distinct primes, modulo 1000000007. Two subsets are different when the chosen indices are different. The array has 1 to 100000 values.

Example 1: 1, 2, 3 and 4 gives 6.
Example 2: 4, 2, 3 and 15 gives 5.

![Diagram: 1994 The Number of Good Subsets](../diagrams/generate-all-subsets-solution-1994.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count each value"] --> B
 B["Ten bits, one per prime"] --> C
 C["Skip values with a repeated prime"] --> D
 D["Add a value to the masks"] --> E
 E["Each 1 may be added or not"] --> F
 F["Total modulo 1000000007"]
```

</details>

## Hints

<details>
<summary>Hint 1</summary>

A product of distinct primes means that no prime may appear twice in the chosen values, and that at least one prime must appear.

</details>

<details>
<summary>Hint 2</summary>

There are only ten primes up to 30, so the primes of a chosen set can be held in ten bits.

</details>

<details>
<summary>Hint 3</summary>

A value with a repeated prime factor, such as 4 or 9, can never be in a good subset, and neither can 8, 12, 16, 18, 20, 24, 25, 27 or 28.

</details>

<details>
<summary>Hint 4</summary>

A value of 1 adds no prime, so each 1 may be added to any good subset or left out, which multiplies the count by 2 for every 1.

</details>

<details>
<summary>Hint 5</summary>

The empty subset and a subset of only 1s have no prime at all, so they are not good.

</details>

<details>
<summary>Hint 6</summary>

The subsets can be counted by masks: a mask holds the primes already used, and a value with the mask m may be added only when the two masks share no bit.

</details>

<details>
<summary>Hint 7</summary>

Each value has a count of how many times it appears, and the choices of the indices of that value are exactly that many.

</details>

<details>
<summary>Hint 8</summary>

The masks must be updated in descending order so that a value is used at most once per subset.

</details>

<details>
<summary>Hint 9</summary>

The total is the sum of the counts of the non-empty masks, times 2 to the number of 1s, all modulo 1000000007.

</details>

## The solution

```java
/** Exact judge adapter: the ten primes up to 30 become ten bits, each value with no repeated prime is a choice of its bit, and the subsets are counted by masks over those bits. */
class Solution {
    private static final int MOD = 1_000_000_007;
    private static final int[] PRIMES = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};

    public int numberOfGoodSubsets(int[] nums) {
        int[] times = new int[31];
        for (int value : nums) times[value]++;
        long[] ways = new long[1 << 10];
        ways[0] = 1;
        for (int value = 2; value <= 30; value++) {
            if (times[value] == 0) continue;
            int mask = maskOf(value);
            if (mask < 0) continue;
            for (int held = ways.length - 1; held >= 0; held--) {
                if ((held & mask) != 0) continue;
                ways[held | mask] = (ways[held | mask] + ways[held] * times[value]) % MOD;
            }
        }
        long total = 0;
        for (int held = 1; held < ways.length; held++) total = (total + ways[held]) % MOD;
        long ones = 1;
        for (int i = 0; i < times[1]; i++) ones = ones * 2 % MOD;
        return (int) (total * ones % MOD);
    }

    private int maskOf(int value) {
        int mask = 0;
        int rest = value;
        for (int i = 0; i < PRIMES.length; i++) {
            int count = 0;
            while (rest % PRIMES[i] == 0) {
                rest /= PRIMES[i];
                count++;
            }
            if (count > 1) return -1;
            if (count == 1) mask |= 1 << i;
        }
        return rest == 1 ? mask : -1;
    }
}
```

## Why it is correct

A subset is good exactly when the primes of its values are all different and at least one prime appears. The mask of a subset is the set of its primes, so the mask counts subsets by their primes. Adding a value with the mask m to a subset with a mask that shares no bit with m is allowed, and the number of ways is the number of times that value appears, because each index is a separate choice. The descending order over the masks makes each value used at most once, so every subset of indices is counted once. The 1s add no prime, so each is free, and the multiplication by 2 to their number counts the choices of the 1s. The empty mask and the subsets with no prime are left out.

## Cost

The masks are 1024, the values are 29, and the array is read once, so the time is O(1024 times 30 plus n) and the space is 1024 counters. The count for 100000 values is a few million steps, which is why the full size is comfortable.

## The honest edges

The test checks this class against a search over index subsets on random arrays of up to 10 values, and that search shares the prime factorization with the solution. At the full size the test uses one structured case whose answer can be written down, 50000 twos and 50000 ones, and no oracle. No online judge verdict is claimed.
