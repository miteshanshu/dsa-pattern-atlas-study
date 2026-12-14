# The exchange argument for the first end

![Diagram: why the first end is the right place](../diagrams/isb-greedy.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Any answer must hit the first ending interval] --> B[Move its point to that end]
    B[Move its point to that end] --> C[The end is no further right]
    C[The end is no further right] --> D[Everything the point hit is still hit]
    D[Everything the point hit is still hit] --> E[Repeat on the rest]
    E[Repeat on the rest] --> F[No answer is shorter]
```

</details>

## The claim

The greedy is exact, not just plausible: some best answer places a point at the right end of the interval that ends first.

## The argument

Let the interval that ends first be F. Any answer has to hit F, so it has a point p inside F, and p is not to the right of F's end. Move that point to F's end. Every interval the original point hit still contains the new point: it contains p, so it starts at or before p, which is at or before the new point, and it cannot end before F's end because F ends first. So the moved point hits everything the old one did, and the number of points does not grow. Repeating the argument on the intervals left unstabbed gives an answer the rule matches.

```java
    /** Fewest points so that every closed interval contains at least one of them. */
    public static int minPoints(int[][] intervals) {
        return pointsUsed(intervals).length;
    }
```

## Why the same order answers two questions

The selection reading keeps as many intervals as fit and sorts by the same end. The two counts are equal, and the argument shows why: a family of intervals that share no point needs one point each, and the greedy attains that bound. The answers agree in number while keeping different things, the points in one reading and the intervals in the other.

## Where to read next

- [The rule](isb-points.md)
- [The three questions side by side](../comparisons/isb-forms.md)
- [Interval stabbing with a greedy shot](../../patterns/interval-stabbing.md)
