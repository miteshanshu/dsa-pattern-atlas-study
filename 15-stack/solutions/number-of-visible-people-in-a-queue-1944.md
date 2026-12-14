[Stack](../README.md) | [Repository root](../../README.md)

# 1944 Number of Visible People in a Queue

## What the problem asks

A queue of distinct heights, and for each person the number of people to their right they can see, where a person blocks everyone behind them. The official statement is at https://leetcode.com/problems/number-of-visible-people-in-a-queue/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A person sees the people to their right in increasing order of height, and the first one taller than them ends the view.

</details>

<details>
<summary>Hint two</summary>

So walking from the right, everyone shorter than the current person is someone the current person sees, and each of them leaves the stack for good.

</details>

<details>
<summary>Hint three</summary>

After the shorter ones are popped, the person on top of the stack, if any, is the first taller one and is seen too, so it is counted once and not popped.

</details>

## The solution

The pass walks from the right with a stack of positions. It pops every shorter waiter and counts it, then adds one if the stack is not empty, because the waiter left on top is taller and visible. Then it pushes its own position.

```java
    public static int[] canSeePersonsCount(int[] heights) {
        int n = heights.length;
        int[] seen = new int[n];
        Deque<Integer> waiting = new ArrayDeque<>();
        for (int i = n - 1; i >= 0; i--) {
            int count = 0;
            while (!waiting.isEmpty() && heights[waiting.peek()] < heights[i]) {
                waiting.pop();
                count++;
            }
            if (!waiting.isEmpty()) {
                count++;
            }
            seen[i] = count;
            waiting.push(i);
        }
        return seen;
    }
```

The taller person is counted but not popped, because they are still visible to the people further left.

## Complexity

One push and at most one pop per person, so the time is the length of the queue and the space is the length in the worst case.

## Where it goes wrong

- Popping the taller person, which removes them from the view of everyone further left.
- Forgetting the extra count for the taller person, which undercounts every person who has one.
- Counting the taller person twice, once as a pop and once as the extra.
- Walking from the left, which cannot see what the view to the right is.
- Using greater than or equal, which merges heights the statement says are distinct.

![Diagram: Count them both](../diagrams/ng-solution-1944.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk from the right"]
 A --> B["Every shorter waiter is seen"]
 B --> C["Then the first taller one"]
 C --> D["Count them both"]
```

</details>

