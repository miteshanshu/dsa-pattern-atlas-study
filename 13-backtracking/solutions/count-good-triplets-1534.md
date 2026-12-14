# 1534 Count Good Triplets

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

Given an array and three gaps a, b and c, count the triplets of three increasing indices where the first two values differ by at most a, the second and third by at most b, and the first and third by at most c. The array has 3 to 100 items with values from 0 to 1000, and the gaps are from 0 to 1000.

Example 1: the array 3, 0, 1, 1, 9, 7 with the gaps 7, 2 and 3 gives 4 triplets.
Example 2: the array 1, 1, 2, 2, 3 with the gaps 0, 0 and 1 gives 0 triplets.

![Diagram: 1534 Count Good Triplets](../diagrams/generate-all-subsets-solution-1534.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the first index"] --> B
 B["Choose a later second index"] --> C
 C["Choose a later third index"] --> D
 D["Three gaps must fit"] --> E
 E["Count the choice"] --> F
 F["Stop after three items"]
```

</details>

## Hints

<details>
<summary>Hint 1</summary>

The indices must increase, so a choice of three indices is a subset of size three, taken in order.

</details>

<details>
<summary>Hint 2</summary>

The include or exclude loop already walks the array from a start position. A stop at three items turns it into a choice of three.

</details>

<details>
<summary>Hint 3</summary>

Keep the chosen values in a small array of three places, and fill one place per call.

</details>

<details>
<summary>Hint 4</summary>

The start position for the next choice is the index after the one just taken, which is what keeps the indices increasing.

</details>

<details>
<summary>Hint 5</summary>

A call that has three values can decide the answer at once, because all three gaps can be checked.

</details>

<details>
<summary>Hint 6</summary>

The loop bound matters: stop early enough that three values can still be taken.

</details>

<details>
<summary>Hint 7</summary>

Each complete choice is one triplet of indices, so the answer is the number of complete choices that pass the three checks.

</details>

<details>
<summary>Hint 8</summary>

The order of the three checks does not matter, but checking the first gap before the loop over the third index saves work.

</details>

<details>
<summary>Hint 9</summary>

The count can be large, so return a long from the recursion and narrow it to an int at the end.

</details>

## The solution

```java
/** Exact judge adapter: three increasing indices are chosen by the include or exclude recursion with a start position and a fixed size of three, and a full choice is counted when the three gaps fit. */
class Solution {
    public int countGoodTriplets(int[] arr, int a, int b, int c) {
        return (int) choose(arr, 0, new int[3], 0, a, b, c);
    }

    private long choose(int[] arr, int start, int[] picked, int used, int a, int b, int c) {
        if (used == 3) {
            return Math.abs(picked[0] - picked[1]) <= a && Math.abs(picked[1] - picked[2]) <= b
                && Math.abs(picked[0] - picked[2]) <= c ? 1 : 0;
        }
        long total = 0;
        for (int i = start; i <= arr.length - (3 - used); i++) {
            picked[used] = arr[i];
            total += choose(arr, i + 1, picked, used + 1, a, b, c);
        }
        return total;
    }
}
```

## Why it is correct

Every call picks the next index after the last one, so the three indices of a complete choice are increasing. Every set of three increasing indices is reached by exactly one path, because the path is the list of the three indices. A complete choice is counted exactly when the three gaps fit. So the count is the number of good triplets.

## Cost

The number of complete choices is the number of triplets, which is at most 161700 for 100 items, and each is checked in constant time. The space is the depth of the recursion, which is 3, so it is constant. The three nested loops of the check do the same number of steps, which is why the two agree on every random array.

## The honest edges

This problem fixes the size at three, so it is the include or exclude loop with a stop and not a full subset enumeration. It is the Easy pick of this row because no free and unused Easy problem about full subsets existed at the time of writing.
