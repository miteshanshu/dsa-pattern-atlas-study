# The tree that counts overlaps

## The rule

A segment tree over the days adds one to every day a booking covers and keeps the largest value in each node, so the root is the number of bookings in force at the busiest moment.

```java
    /** Add a value to every day from left to right, both included. */
    public void add(int left, int right, int value) {
        add(1, 0, size - 1, left, right, value);
    }
```

## Why the pending value is kept per node

A range add that covers a node completely raises that node's maximum and stops, so the children are not visited. The node keeps the raise as a pending value that its children have not seen, and a parent's maximum is its own pending value plus the larger of its children's, which is what keeps every read correct without pushing anything down.

## Why the tree and the sweep agree

The sweep counts bookings in force at the boundaries; the tree counts, for each day, how many booked ranges contain it. Both are the same number read at different moments, and the tests check them against counting every day by hand on two hundred random calendars.

## When the tree is the right structure

The sweep needs every booking in hand before it can sort. The tree takes bookings one at a time, so it answers a count while the calendar is still changing, which the sweep cannot do without starting over.

## What it costs

One range add per booking at the logarithm of the days, and the answer is the root, so no extra read. The tree holds four values per day position.

## Where to read next

- [The ordered map](../explanations/bk-map.md)
- [The readings side by side](../comparisons/bk-forms.md)
- [The ledger](../worked-examples/bk-ledger.md)

![Diagram: the tree that counts](../diagrams/bk-tree.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Add one to the days booked] --> B[The root holds the largest count]
    B[The root holds the largest count] --> C[A range add touches log days]
    C[A range add touches log days] --> D[A sweep would touch every day]
```

</details>
