[Stack](../README.md) | [Repository root](../../README.md)

# 2818 Apply Operations to Maximize Score

## What the problem asks

An array of positive integers and a budget of k operations, where each operation picks a subarray it has not picked before and multiplies the score by the element with the highest prime score in it, taking the smallest index on a tie. The official statement is at https://leetcode.com/problems/apply-operations-to-maximize-score/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

An element is chosen by a subarray only when it has the highest prime score in that subarray and no equal score sits to its left, so the number of times an element can be used is the number of subarrays in which it wins.

</details>

<details>
<summary>Hint two</summary>

That number is a product of two distances: the next element to the left with a strictly higher prime score and the next element to the right with a higher or equal one, both found with the row's stack.

</details>

<details>
<summary>Hint three</summary>

The largest values should be used first and as many times as they are reachable, so the elements are sorted by value from the largest down and each is raised to its reachable count, capped by what is left of k.

</details>

## The solution

The pass computes prime scores, bounds every element with two stack passes, sorts the elements by value and multiplies the reachable powers.

```java
    public static int maxScore(int[] nums, int k) {
        int n = nums.length;
        int[] scores = primeScores(nums);
        int[] left = new int[n];
        int[] right = new int[n];
        Deque<Integer> bound = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!bound.isEmpty() && scores[bound.peek()] < scores[i]) {
                bound.pop();
            }
            left[i] = bound.isEmpty() ? -1 : bound.peek();
            bound.push(i);
        }
        bound.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!bound.isEmpty() && scores[bound.peek()] <= scores[i]) {
                bound.pop();
            }
            right[i] = bound.isEmpty() ? n : bound.peek();
            bound.push(i);
        }
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> nums[a] != nums[b] ? Integer.compare(nums[b], nums[a]) : Integer.compare(a, b));
        long answer = 1;
        int remaining = k;
        for (int index : order) {
            if (remaining <= 0) {
                break;
            }
            long reachable = (long) (index - left[index]) * (right[index] - index);
            long uses = Math.min(reachable, remaining);
            answer = answer * power(nums[index], uses) % MOD;
            remaining -= (int) uses;
        }
        return (int) answer;
    }
```

The two comparisons are not the same on purpose: the left pass pops a strictly smaller score so the left bound is strictly higher, and the right pass pops a smaller or equal score so the right bound is higher or equal. That split is what makes each subarray charge exactly one element.

## Complexity

A sieve-free factorisation per element up to its square root, two linear passes and a sort, so the time is dominated by the sort and the space is the length.

## Where it goes wrong

- Counting subarrays per element with the same comparison on both sides, which charges a subarray twice when two equal scores meet.
- Taking the smallest index tie the wrong way, which charges the wrong element when scores are equal.
- Multiplying without the modular power, which overflows as soon as an element is used many times.
- Sorting by index instead of by value, which uses small elements while large ones are still reachable.
- Forgetting that k can run out in the middle of an element's reachable count.

![Diagram: Prime score per value](../diagrams/dt-solution-2818.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Prime score per value"]
 A --> B["Bounds by prime score"]
 B --> C["Count reachable subarrays"]
 C --> D["Take the largest first"]
```

</details>

