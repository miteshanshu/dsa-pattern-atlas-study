# The insert as one pass

## The three stretches

An insert into a sorted, merged list splits it into three stretches. Everything that ends before the new interval starts is copied through untouched. Everything that starts before the growing end is absorbed, widening the new interval on both sides. Everything after is copied through untouched.

One pass finds the stretches because the list is already sorted: the first loop stops at the first interval that could touch the new one, the second loop stops at the first interval that cannot, and the third copies the rest.

## Why the new interval can grow on both sides

The absorbed intervals can start before the new one does, so the left end has to be a minimum as well as the right end being a maximum. Inserting [4, 8] into a list containing [3, 5] gives [3, 10] on the second official example, because 3 is taken from the absorbed interval and 10 from the one after it.

## The second reading

Appending the interval and merging the whole list again is slower, because it sorts work the list had already done, but it needs no case analysis and it is the reading the row uses as a check. The two agree on every case the demo prints and on two hundred random insertions in the tests.

## When the one pass is worth it

The insert is the reason the list is kept sorted and merged in the first place. A stream of intervals that arrives one at a time is cheaper to fold in this way than to merge from scratch each time, which is the practical argument for the shape of the data.

![Diagram: the insert as one pass](../diagrams/mrg-insert-one-pass.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Copy intervals that end before it starts] --> B[Absorb those that start before the end]
    B --> C[Left end takes the minimum]
    C --> D[Right end takes the maximum]
    D --> E[Copy the rest]
```

</details>
