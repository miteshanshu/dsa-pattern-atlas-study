# Segment tree with range add and range maximum

[Intervals chapter](../22-intervals/README.md) · [Repository root](../README.md)

![Diagram: a segment tree with pending raises](diagrams/segment-tree.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One node per stretch of days] --> B[A range add raises the covered nodes]
    B[A range add raises the covered nodes] --> C[The raise is kept as pending]
    C[The raise is kept as pending] --> D[A parent is its pending plus its best child]
    D[A parent is its pending plus its best child] --> E[The root is the answer]
```

</details>

## Central idea and why it works

A segment tree covers a range of positions with a binary tree, one node per stretch. Each node keeps the largest value anywhere in its stretch, plus a raise that its children have not seen yet. A range add descends only where the range cuts a node's stretch: a node wholly inside the range is raised and stops, and a node wholly outside is left alone. A parent's maximum is then its own pending raise plus the larger of its children's maxima, which is why every read is correct without ever pushing the raise down.

The two operations that make this worth the structure are range add and maximum anywhere. A range add touches the logarithm of the positions rather than every position in the range, and the maximum is the root, so no read walks the tree at all.

## Recognition clues and preconditions

Choose it when many ranges are added to and the largest value anywhere is wanted, repeatedly, while the ranges keep arriving. The added operation must compose with itself, which addition does, and the query must be the maximum, which a pending raise can carry. A query that needs the sum of a range instead wants a Fenwick tree or a tree that keeps sums, and a query that needs the values themselves wants a difference array and one final walk.

## Complexity and when to choose it

Each range add costs the logarithm of the positions, each maximum read costs one step, and the structure holds four values per position. Choose it over the sweep when the calendar changes between reads: the sweep needs every range before it can sort, and it answers once.

## Template implementation

```java
    private void add(int node, int low, int high, int left, int right, int value) {
        if (right < low || high < left) {
            return;
        }
        if (left <= low && high <= right) {
            best[node] += value;
            pending[node] += value;
            return;
        }
        int mid = (low + high) >>> 1;
        add(2 * node, low, mid, left, right, value);
        add(2 * node + 1, mid + 1, high, left, right, value);
        best[node] = pending[node] + Math.max(best[2 * node], best[2 * node + 1]);
    }
```

## Pitfalls

- A node wholly outside the range must return before anything is written, or a raise leaks into a stretch the range never covered.
- The parent's maximum is its pending raise plus the larger child, not the larger child alone; leaving the raise out makes every read below a covered node one short.
- The tree is sized for the positions, so a range that reaches past the last position must be clipped before it is added.
- A maximum tree cannot answer a sum query, and a sum tree cannot answer a maximum: the pending value composes differently for each.

## Where to read next

- [The calendar row that uses it](../22-intervals/notes/16-calendar-booking-problems.md)
- [Endpoint sweep counting](endpoint-sweep-counting.md)
- [The ordered map that decides one booking](ordered-map-booking.md)
