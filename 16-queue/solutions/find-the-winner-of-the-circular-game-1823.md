[Queue](../README.md) | [Repository root](../../README.md)

# 1823. Find the Winner of the Circular Game

## What the problem asks

`n` friends stand in a circle numbered from one, and every `k`-th friend leaves, with the count starting again at the next friend. The answer is the number of the last friend left.

The official contract is at https://leetcode.com/problems/find-the-winner-of-the-circular-game/ and its examples answer `3` for `n` five and `k` two, and `1` for `n` six and `k` five.

## Three hints, in order

- The circle is a queue that never ends, so a friend who is not chosen goes to the back.
- Counting to `k` means moving `k - 1` friends to the back and then removing the one at the front.
- The rotation is a modulo, so `(k - 1) % size` moves are enough even when `k` is larger than the circle.

## The solution

```java
    public int findTheWinner(int n, int k) {
        Deque<Integer> ring = new ArrayDeque<>();
        for (int friend = 1; friend <= n; friend++) {
            ring.addLast(friend);
        }
        while (ring.size() > 1) {
            for (int step = 0; step < (k - 1) % ring.size(); step++) {
                ring.addLast(ring.removeFirst());
            }
            ring.removeFirst();
        }
        return ring.peekFirst();
    }
```

The queue holds the friends still in the circle in their seating order. Each round moves `k - 1` of them from the front to the back and removes the next one, which is the friend who leaves. The last friend left is the answer.

The `% ring.size()` is what keeps the count honest when `k` is larger than the circle: a full lap of the circle changes nothing, so only the remainder of the count matters.

## What it costs

- Each friend is removed once, and the moves before each removal are bounded by `k`, so the time is at most `n` times `k`.
- The space is one entry per friend still in the circle.

## What the tests check

- Both official examples.
- Two hundred random pairs of `n` and `k` against the recurrence, which folds the answer one friend at a time and needs no queue at all.

![Diagram: rotate, then remove](../diagrams/ri-solution-1823.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Queue the friends in a ring"]
 A --> B["Rotate k minus one times"]
 B --> C["The next friend leaves"]
```

</details>
