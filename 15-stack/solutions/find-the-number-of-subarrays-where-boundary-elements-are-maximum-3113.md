[Stack](../README.md) | [Repository root](../../README.md)

# 3113 Find the Number of Subarrays Where Boundary Elements Are Maximum

## What the problem asks

An array of positive integers, and the number of subarrays whose first and last elements both equal the largest value in the subarray. The official statement is at https://leetcode.com/problems/find-the-number-of-subarrays-where-boundary-elements-are-maximum/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A subarray qualifies exactly when its ends are equal and nothing inside it is larger than them, so the ends have to be the largest value and the same value.

</details>

<details>
<summary>Hint two</summary>

Read the array once and keep an increasing stack of values, each carrying how many equal values have been seen in a row with nothing larger between them.

</details>

<details>
<summary>Hint three</summary>

A larger value clears everything smaller, an equal value joins the run on top, and every position adds its run length to the total, because that many subarrays end there.

</details>

## The solution

The pass keeps a stack of pairs, value and run length. It pops every value smaller than the arrival, then either joins the run of an equal value or starts a new one, and adds the run length to the total.

```java
    public static long numberOfSubarrays(int[] nums) {
        Deque<int[]> waiting = new ArrayDeque<>();
        long total = 0;
        for (int value : nums) {
            int run = 1;
            while (!waiting.isEmpty() && waiting.peek()[0] < value) {
                waiting.pop();
            }
            if (!waiting.isEmpty() && waiting.peek()[0] == value) {
                run = waiting.pop()[1] + 1;
            }
            waiting.push(new int[] {value, run});
            total += run;
        }
        return total;
    }
```

The total is a long because the count of subarrays can exceed the size of an int on a long array of equal values.

## Complexity

One push and at most one pop per position, so the time is the length of the array and the space is the number of distinct values still standing.

## Where it goes wrong

- Counting subarrays without the run length, which counts one subarray per position instead of one per starting point.
- Popping with greater than or equal, which merges a larger value into a smaller run and counts subarrays that have a larger element inside.
- Keeping the value only and losing how many equal values it stands for.
- Adding the run length before merging, which misses the subarrays that end at the current position and start at the previous equal value.
- Returning an int, which overflows on a long array of equal values.

![Diagram: An increasing stack of runs](../diagrams/ns-solution-3113.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["An increasing stack of runs"]
 A --> B["A larger value clears it"]
 B --> C["An equal value joins the run"]
 C --> D["Each run counts its subarrays"]
```

</details>

