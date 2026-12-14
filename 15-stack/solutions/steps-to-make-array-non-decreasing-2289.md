[Stack](../README.md) | [Repository root](../../README.md)

# 2289 Steps to Make Array Non-decreasing

## What the problem asks

An array, and one step removes every value smaller than the value immediately before it. The answer is the number of steps before the array is non-decreasing. The official statement is at https://leetcode.com/problems/steps-to-make-array-non-decreasing/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A value disappears one step after the last value it is greater than has disappeared, because until then something smaller still stands between it and the value that removes it.

</details>

<details>
<summary>Hint two</summary>

So each position needs the largest removal time among the values it beats to its right, plus one.

</details>

<details>
<summary>Hint three</summary>

That is a decreasing stack walked from the right: pop every waiter the current value beats, taking one more than each of their times, and push the current position with its time.

</details>

## The solution

The pass walks from the right with a stack of positions and an array of times. For each position it pops every waiter whose value is smaller, taking one more than that waiter's time and keeping the largest, and it stops at the first waiter that is not smaller, which keeps the stack decreasing.

```java
    public static int totalSteps(int[] nums) {
        int n = nums.length;
        int[] steps = new int[n];
        Deque<Integer> waiting = new ArrayDeque<>();
        int best = 0;
        for (int i = n - 1; i >= 0; i--) {
            int need = 0;
            while (!waiting.isEmpty() && nums[waiting.peek()] < nums[i]) {
                need = Math.max(need + 1, steps[waiting.peek()]);
                waiting.pop();
            }
            steps[i] = need;
            best = Math.max(best, need);
            waiting.push(i);
        }
        return best;
    }
```

The running maximum is kept because the answer is the largest time anywhere, not the time of the first position.

## Complexity

One push and at most one pop per position, so the time is the length of the array and the space is the length in the worst case, which is a falling array.

## Where it goes wrong

- Taking the time of the last popped waiter instead of the largest, which is wrong when the waiters have different times.
- Adding one only once per arrival instead of once per popped waiter.
- Comparing with greater than or equal, which pops a waiter that is not smaller and inflates the answer.
- Walking from the left, which cannot know what happens to the right.
- Reading the answer from the first position rather than from the largest time.

![Diagram: Walk from the right](../diagrams/ng-solution-2289.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk from the right"]
 A --> B["A greater value pops"]
 B --> C["Each waiter takes one more round"]
 C --> D["The largest count answers"]
```

</details>

