# 2580. Count Ways to Group Overlapping Ranges

## The statement

You are given ranges, where ranges[i] is an inclusive start and end pair. Split the ranges into two groups so that each range belongs to exactly one group and any two overlapping ranges belong to the same group, and return the number of ways to do it, modulo one billion and seven.

## Hints

1. Overlapping ranges must stay together, so a run of ranges joined by overlaps is one unit.
2. Sorting on the left end makes those units visible in one pass: a range either joins the open unit or starts a new one.
3. Each unit goes to either group, and the groups are told apart, so the answer is two to the power of the number of units.

## The solution

```java
    /** The number of ways to split the ranges into two groups, modulo one billion and seven. */
    public static int countWays(int[][] ranges) {
        int[][] sorted = new int[ranges.length][];
        for (int i = 0; i < ranges.length; i++) {
            sorted[i] = ranges[i].clone();
        }
        Arrays.sort(sorted, (one, other) ->
                one[0] != other[0] ? Integer.compare(one[0], other[0]) : Integer.compare(one[1], other[1]));
        int chains = 0;
        int openEnd = 0;
        boolean open = false;
        for (int[] range : sorted) {
            if (!open || range[0] > openEnd) {
                chains++;
                openEnd = range[1];
                open = true;
            } else {
                openEnd = Math.max(openEnd, range[1]);
            }
        }
        long ways = 1;
        for (int step = 0; step < chains; step++) {
            ways = ways * 2 % MOD;
        }
        return (int) ways;
    }
```

## What it costs

The sort dominates, so the time is O(n log n), and the scan is linear. The extra space is the sorted copy. The power is computed by doubling once per unit, which keeps the arithmetic inside a long.

## On the official examples

- 6 to 10 and 5 to 15 answer 2: they overlap, so they form one unit, and that unit has two groups to go to.
- 1 to 3, 10 to 20, 2 to 5 and 4 to 8 answer 4: the first, third and fourth form one unit and the second forms another, so there are two units and four assignments.
- 1 to 3 and 10 to 20 answer 4: two units again.

The demo prints these as `q2580 first 2 brute 2`, `q2580 second 4 brute 4` and `q2580 third 4 brute 4`.

## Why the count is two to the units

Each unit is a set of ranges that must be together, and different units share no point, so their group choices are independent. With the groups told apart, each unit doubles the number of assignments, which gives two to the number of units. A single unit therefore has two assignments, not one, and the first official example is what fixes that reading: a formula with one less in the exponent answers 1 there and is wrong.

## Where to read next

- [Practice](../problem-sets/srt-practice.md)
- [The ledger](../worked-examples/srt-ledger.md)
- [Interval sorting](../../patterns/interval-sorting.md)
- [Chapter 22](../README.md)

![Diagram: count ways to group overlapping ranges](../diagrams/srt-solution-2580.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort the ranges on the left end] --> B[Join the open unit or start one]
    B --> C[Count the units]
    C --> D[Double once per unit]
```

</details>
