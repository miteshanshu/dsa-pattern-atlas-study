[Queue](../README.md) | [Repository root](../../README.md)

# 933. Number of Recent Calls

## What the problem asks

A counter receives times in increasing order and, for each one, has to answer how many of the times it has received fall in the closed window from `t - 3000` to `t`.

The official contract is at https://leetcode.com/problems/number-of-recent-calls/ and its example pings `1`, `100`, `3001` and `3002` for the answers `1`, `2`, `3` and `3`.

## Three hints, in order

- The times arrive in order, so the ones that fall out of the window are always the oldest ones.
- A queue keeps exactly the times that are still inside the window, with the oldest at the front.
- Add the new time at the back, drop from the front while the front is older than `t - 3000`, then answer the size.

## The solution

```java
    public int ping(int t) {
        window.addLast(t);
        while (window.peekFirst() < t - 3000) {
            window.removeFirst();
        }
        return window.size();
    }
```

The queue is the window. Adding before dropping is what makes the new time count itself, and dropping before answering is what keeps the size an honest count of the last three thousand units. Each time is added once and removed at most once, so the total work across all the pings is linear in the number of pings.

## What it costs

- Each ping is one add, at most one removal per time ever added, and one size read.
- The space is the number of times inside the window, which is bounded by the window's width in the worst case.

## What the tests check

- The four official pings and their answers.
- Two hundred increasing times with random gaps, each answer checked against a plain deque kept beside the counter.

![Diagram: the window as a queue](../diagrams/fifo-solution-933.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep the times in a queue"]
 A --> B["Drop the ones older than 3000"]
 B --> C["The size is the answer"]
```

</details>
