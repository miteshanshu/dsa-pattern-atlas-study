# Interval stabbing with a greedy shot

## Central idea and why it works

A family of interval problems is decided by one end. Sort the intervals by where they finish, take the first one that is not yet covered, and place your choice at its finish: a point, a shot, a partner, a stop. That finish is the furthest any choice inside that interval can reach, so nothing else inside it can do better, and one exchange argument settles the whole row.

The clearest case is bursting balloons with the fewest arrows. The balloon that ends first has to be hit somewhere inside it; move any answer's shot for it to its right end, and every balloon that shot burst is still burst, because a balloon that contains the old point and ends before the right end would have to end before the old point too. So the shot at the right end is never worse, and the balloons left over are the same problem again.

The same sort answers neighbours. Counting the largest set of intervals that share no point is the same scan with a different counter, and it returns the same number, which is why the fewest shots equals the largest set that cannot share one. Covering a line with as few intervals as possible reads the sort from the other side: keep the furthest end reachable from the covered prefix and extend it as far as one interval allows.

## Complexity and when to choose it

One sort and one pass, so the time is the sort's and the extra space is a copy of the intervals, or one table when the reach has to be built first.

Reach for it when the answer counts or selects intervals and the deciding quantity is where they end. When the intervals have weights and the question is a best total, the same sort still applies but the single pass becomes a prefix table, which is the practice page's first problem. When the regions are not intervals on a line, the sort by end proves nothing and the reading has to be replaced.

## Template implementation

```java
    /** The fewest arrows that burst every balloon, from the end-sorted scan. */
    public static int minArrows(int[][] points) {
        int[][] sorted = copy(points);
        Arrays.sort(sorted, (a, b) -> a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));
        int arrows = 0;
        long lastShot = Long.MIN_VALUE;
        for (int[] balloon : sorted) {
            if (balloon[0] > lastShot) {
                arrows++;
                lastShot = balloon[1];
            }
        }
        return arrows;
    }
```

## Pitfalls

- The comparison is against the last choice, not the last interval. A balloon that starts exactly where the last shot landed is already burst, so the test is `start > lastShot` and not `start >= lastShot`.
- Closed intervals make touching count as sharing. Change the test to `>=` and balloons that touch need two arrows instead of one.
- The sentinel has to be below every possible start. Using zero fails as soon as coordinates can be negative.
- The sort must not reorder the caller's array, which is why the template copies before sorting.
- A wide interval nested inside another changes nothing, so a reading that sorts by length or by start answers a different question.

## Where to read next

- [Minimum Number of Arrows](../21-greedy-algorithms/notes/20-minimum-number-of-arrows.md)
- [Why the shot goes at the right end](../21-greedy-algorithms/explanations/mna-scan.md)
- [The chain reading](../21-greedy-algorithms/explanations/mna-chain.md)
- [Interval sorting](interval-sorting.md), the previous interval guide
- [Chapter 21](../21-greedy-algorithms/README.md)

![Diagram: interval stabbing with a greedy shot](diagrams/interval-stabbing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort the intervals by their end] --> B[Take the first one not yet covered]
    B --> C[Place the choice at its end]
    C --> D[That covers everything starting no later]
    D --> E[What is left is the same problem]
```

</details>
