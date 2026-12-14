# 20. Minimum Number of Arrows

## The problem in one line

Shoot as few vertical arrows as possible so that every balloon, each one a closed interval on the x-axis, is hit by at least one arrow.

## The two readings

Sort the balloons by where they end. The balloon that ends first has to be hit somewhere inside it, and shooting at its right end is the point that reaches furthest while still hitting it, so no other point inside that balloon can burst more. That shot bursts every balloon that starts no later than that end, and what is left is the same problem with fewer balloons. One pass over the sorted ends counts the shots.

The second reading counts rather than chooses. Balloons that share no point cannot share an arrow, so any set of pairwise disjoint balloons needs one arrow each, and the largest such set has exactly as many members as the number of arrows needed. A second end-sorted pass counts that set, and it returns the same number the scan does.

The two readings are equal for the same reason: the scan produces a set of shot points and also a set of balloons that share no point, one per shot, so each count bounds the other.

## On the lesson runs

The lesson is four balloons: 10 to 16, 2 to 8, 1 to 6 and 7 to 12. Sorted by end they are 1 to 6, 2 to 8, 7 to 12 and 10 to 16. The scan shoots at 6, which bursts the first two, then at 12, which bursts the other two, so the answer is 2 and the shots are 6 and 12.

Three balloons that touch, 1 to 2, 2 to 3 and 3 to 4, need 2: a shot at 2 bursts the first two, and 3 to 4 needs its own shot. Touching counts as sharing a point, which is why the first two share an arrow.

A balloon nested inside a wide one, 1 to 10 with 2 to 3 and 4 to 5 beside it, needs 2, because no single point lies in both 2 to 3 and 4 to 5.

Three balloons apart, 1 to 2, 3 to 4 and 5 to 6, need 3. A single balloon needs 1, and three copies of the same balloon share 1.

Two hundred random sets agree with a search that tries every set of candidate points, and the chain reading agrees on the same two hundred.

## The code

The end-sorted scan, which is the one the row is built around:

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

## What it costs

One sort and one pass, so the time is the sort's and the extra space is a copy of the balloons. The scan never looks back, which is what makes the row a greedy one.

## Where to read next

- [Why the shot goes at the right end](../explanations/mna-scan.md)
- [The chain reading](../explanations/mna-chain.md)
- [The readings side by side](../comparisons/mna-forms.md)
- [The ledger](../worked-examples/mna-ledger.md)
- [Practice](../problem-sets/mna-practice.md)
- [Interval stabbing with a greedy shot](../../patterns/interval-stabbing.md), the guide for this reading
- [Chapter 21](../README.md)

![Diagram: minimum number of arrows](../diagrams/20-minimum-number-of-arrows.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort the balloons by their right end] --> B[Take the first balloon not yet burst]
    B --> C[Shoot at its right end]
    C --> D[That shot bursts every balloon starting no later]
    D --> E[Count one and carry on]
    E --> F[The count is the answer]
```

</details>
