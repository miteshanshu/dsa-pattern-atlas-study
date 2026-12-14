# 352. Data Stream as Disjoint Intervals

## The statement

Numbers arrive one at a time. After each, the integers seen so far are summarised as a list of disjoint intervals in order.

## Hints

1. Keep one entry per run, keyed by the start of the run, in a sorted map.
2. A new number joins the run on its left when that run ends one below it, and the run on its right when that one starts one above it.
3. When it joins both, the two runs and the number become one entry and the right entry goes.

## The solution

```java
    /** Add a number to the stream, joining the intervals that touch it. */
    public void addNum(int value) {
        if (byStart.containsKey(value)) {
            return;
        }
        Map.Entry<Integer, Integer> left = byStart.floorEntry(value);
        if (left != null && value <= left.getValue()) {
            return;
        }
        Map.Entry<Integer, Integer> right = byStart.ceilingEntry(value);
        boolean joinsLeft = left != null && left.getValue() + 1 == value;
        boolean joinsRight = right != null && right.getKey() - 1 == value;
        if (joinsLeft && joinsRight) {
            byStart.put(left.getKey(), right.getValue());
            byStart.remove(right.getKey());
        } else if (joinsLeft) {
            byStart.put(left.getKey(), value);
        } else if (joinsRight) {
            byStart.remove(right.getKey());
            byStart.put(value, right.getValue());
        } else {
            byStart.put(value, value);
        }
    }
```

## Why the neighbours are enough

Runs never overlap and are kept in order, so the only runs a number can join are the one that ends just below it and the one that starts just above it. A number already inside a run changes nothing, which is why the check against the left run comes before anything is inserted.

## What it costs

Each number costs the logarithm of the number of runs for the two lookups and the insert, and reading the intervals costs one step per run. No number is ever moved between runs, because joining rewrites the two ends only.

![Diagram: a stream as disjoint intervals](../diagrams/eft-solution-352.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[A number arrives] --> B[Find its neighbours]
    B[Find its neighbours] --> C[Join left and right]
    C[Join left and right] --> D[The runs stay merged]
```

</details>
