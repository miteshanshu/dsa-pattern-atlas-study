[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one height-tracking pass

## The tree

```
        1
       / \
      2   3
     / \    \
    4   5    6
```

## Up from the leaves

Four, five and six are leaves, so each returns a height of one, and none of them has two sides to add, so no candidate is recorded there.

Two receives one and one, records two as a candidate, and returns two. Three receives zero from its empty left side and one from six, records one, and returns two.

One receives two and two, records four, and returns three. The best candidate over the whole walk is four, so the diameter is four edges.

Six visits, and the call stack went three deep.

## The same walk for a sum

The sum walk returns gains instead of heights. Four, five and six return their own values, so four returns four, five returns five and six returns six.

Two receives four and five, records eleven as a candidate, and returns its own value plus the larger gain, which is seven. Three receives zero from the empty side and six from six, records nine, and returns nine.

One receives seven and nine, records seventeen, and returns sixteen. The best sum over the walk is seventeen, the path five, two, one, three, six.

## The same answers from the array form

Written as slots, the tree is `[1, 2, 3, 4, 5, gap, 6]`. The array-form oracle measures the distance between every pair of filled slots and finds four edges between slot three and slot six, and sums the values on the path between slot four and slot six and finds seventeen.

## What the ledger proves

Both walks and the array form agree, and the counters say what each cost: six visits and three levels of calls. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the best is four edges](../diagrams/diam-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The leaves return a height of one] --> B[Their parents add the two sides]
  B --> C[The best path is four edges]
  C --> D[The largest sum is seventeen]
```

</details>
