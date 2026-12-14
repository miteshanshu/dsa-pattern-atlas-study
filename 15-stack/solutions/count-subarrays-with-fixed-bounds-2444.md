[Stack](../README.md) | [Repository root](../../README.md)

# 2444 Count Subarrays With Fixed Bounds

## What the problem asks

An integer array and two bounds, and the answer is the number of subarrays whose smallest value is exactly the lower bound and whose largest value is exactly the upper bound. The official statement is at https://leetcode.com/problems/count-subarrays-with-fixed-bounds/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A value outside the two bounds can never be inside a valid subarray, so it cuts the array into runs, and every valid subarray sits inside one run.

</details>

<details>
<summary>Hint two</summary>

Inside a run, a subarray ending at the current index is valid only if both bounds have appeared since the run started, so the count for that index depends on where the later of the two sightings is.

</details>

<details>
<summary>Hint three</summary>

Every start between the run start and the later sighting works, which is a distance, so the answer is a sum of distances rather than a search over starts.

</details>

## The solution

The pass keeps the run start, the last sighting of each bound, and two monotonic deques for the smallest and largest value in the run.

```java
    public static long countSubarrays(int[] nums, int minK, int maxK) {
        long total = 0;
        int runStart = -1;
        int lastMin = -1;
        int lastMax = -1;
        Deque<Integer> smallest = new ArrayDeque<>();
        Deque<Integer> largest = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            int value = nums[i];
            if (value < minK || value > maxK) {
                runStart = i;
                smallest.clear();
                largest.clear();
                continue;
            }
            while (!smallest.isEmpty() && nums[smallest.peekLast()] >= value) {
                smallest.pollLast();
            }
            smallest.addLast(i);
            while (!largest.isEmpty() && nums[largest.peekLast()] <= value) {
                largest.pollLast();
            }
            largest.addLast(i);
            if (value == minK) {
                lastMin = i;
            }
            if (value == maxK) {
                lastMax = i;
            }
            int both = Math.min(lastMin, lastMax);
            if (both > runStart) {
                total += both - runStart;
            }
        }
        return total;
    }
```

The deques are what prove the two bounds are still present in the current run without scanning it, and the distance from the run start to the later sighting is what counts the starts that work.

## Complexity

One pass with each index entering and leaving each deque at most once, so the time is linear in the length and the space is the length of a run.

## Where it goes wrong

- Counting from the run start to the current index instead of to the later sighting, which counts subarrays that miss one bound.
- Keeping the last sightings across a run boundary, which counts subarrays that contain a value outside the bounds.
- Treating a value equal to a bound as outside it, which throws away every valid subarray.
- Rescanning the run for its smallest and largest value at each index, which is quadratic.
- Returning an int, which overflows when the array is all one value and the bounds are that value.

![Diagram: Both bounds must appear](../diagrams/ss-solution-2444.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Both bounds must appear"]
 A --> B["A value outside resets"]
 B --> C["Count back to the run start"]
 C --> D["Add each ending count"]
```

</details>

