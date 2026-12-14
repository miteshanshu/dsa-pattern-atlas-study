[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1172. Dinner Plate Stacks

## The statement

Plates are pushed onto the leftmost stack that still has room, popped from the rightmost stack that holds one, and can also be popped from a named stack. Each stack holds at most a given number of plates.

## Hints

1. Two questions are asked constantly: which stack has room, and which stack holds plates.
2. A heap ordered by index answers the leftmost stack with room, and a heap ordered the other way answers the rightmost stack holding plates.
3. Both heaps can hold stacks that no longer qualify, so a stack is skipped when it surfaces rather than found and removed.

## The solution

```java
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.PriorityQueue;

/** LeetCode 1172. Dinner Plate Stacks. */
public final class Q1172 {

    private final int capacity;
    private final List<Deque<Integer>> stacks = new ArrayList<>();
    private final PriorityQueue<Integer> withRoom = new PriorityQueue<>();
    private final PriorityQueue<Integer> nonEmpty = new PriorityQueue<>(Comparator.reverseOrder());

    /** Builds the stacks, each of which holds at most the given number of plates. */
    public Q1172(int capacity) {
        this.capacity = capacity;
    }

    /** Puts a plate on the leftmost stack that has room. */
    public void push(int val) {
        while (!withRoom.isEmpty() && stacks.get(withRoom.peek()).size() >= capacity) {
            withRoom.poll();
        }
        int index = withRoom.isEmpty() ? stacks.size() : withRoom.poll();
        if (index == stacks.size()) {
            stacks.add(new ArrayDeque<>());
        }
        stacks.get(index).push(val);
        if (stacks.get(index).size() < capacity) {
            withRoom.add(index);
        }
        nonEmpty.add(index);
    }

    /** Takes the plate off the rightmost stack that holds one. */
    public int pop() {
        while (!nonEmpty.isEmpty() && stacks.get(nonEmpty.peek()).isEmpty()) {
            nonEmpty.poll();
        }
        if (nonEmpty.isEmpty()) {
            return -1;
        }
        int index = nonEmpty.peek();
        int value = stacks.get(index).pop();
        if (stacks.get(index).isEmpty()) {
            nonEmpty.poll();
        }
        withRoom.add(index);
        return value;
    }

    /** Takes the plate off the given stack, or returns minus one when it holds none. */
    public int popAtStack(int index) {
        if (index >= stacks.size() || stacks.get(index).isEmpty()) {
            return -1;
        }
        int value = stacks.get(index).pop();
        withRoom.add(index);
        return value;
    }
}
```

## What it costs

Every operation is a constant number of heap steps over at most one entry per stack, so the work is the logarithm of the number of stacks and the space is one entry per stack across the two heaps.

## On the official examples

- Five plates on stacks of two fill stacks 0, 1 and 2 with 2, 2 and 1 plates, so taking from stack 0 answers 2 and from stack 2 answers 5, and the pops then answer 4, 3 and 1 before the stacks run out.
- Two plates on stacks of one fill stacks 0 and 1, so taking from stack 1 answers 2, the pop answers 1, and taking from stack 0 answers nothing.

## Why a stale stack is skipped rather than removed

A stack that fills up is still in the heap of stacks with room, and a stack that empties is still in the heap of stacks holding plates. Finding and removing those entries would need a search, so the entry is left there and skipped when it surfaces. That is the same laziness as the marks of the sliding window, applied to a heap of stacks.

![Diagram: the two heaps of stacks](../diagrams/wm-solution-1172.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[push takes the leftmost stack with room] --> B[Full stacks are skipped when they surface]
  B --> C[pop takes the rightmost non-empty stack]
  C --> D[Empty stacks are skipped when they surface]
  D --> E[popAtStack returns the stack to the heap with room]
```

</details>

## Where to read next

- [The guide this row reuses](../../patterns/two-heaps-lazy-deletion.md)
- [Sliding Window Median](sliding-window-median-480.md)
- [The row that teaches the reading](../notes/14-sliding-window-median.md)
