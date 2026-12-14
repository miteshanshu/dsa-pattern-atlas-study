# Why the count is the same from either side

## The claim

Removing the fewest intervals leaves the most kept, because the two are one list split in two. What has to be shown is that keeping the interval that ends first each time keeps the most.

## The exchange

Take any best choice of intervals to keep, and look at the first interval in it. The earliest ending interval in the whole list ends no later than it does, so swapping it in cannot create an overlap with anything the best choice keeps after it. Repeating the swap turns any best choice into one that begins with the earliest ending interval, so keeping that interval first loses nothing. What is left is the same problem on the intervals that start at or after its end, and the argument repeats.

That is why the first reading is exact rather than merely sensible: it is a choice no best answer can avoid making.

## Where the count comes from

The loop keeps an interval and moves the end, or skips an interval and counts it. Every interval is handled once, so kept plus removed is the length of the list, which is why the row can print either number and mean the same thing.

The lesson shows both numbers for the same case: four intervals, one removed, three kept. The nested case shows why the count matters: [1, 10] over [2, 3], [4, 5] and [6, 7] costs one removal, not three, and a reading that removed the short intervals would be wrong by two.

## The second reading

Sorting on the left end and pulling the carried end in when an overlap appears computes the same count from the other side. It never has to look ahead, because when two intervals overlap it keeps the one that ends sooner and drops the other, which is the same decision the first reading makes, only made while scanning starts instead of ends.

The row prints both numbers on every case, and they agree on the lesson, on the three copies, on the touching pair, on the nested case, on a hundred intervals and on two hundred random sets.

![Diagram: why the count is the same](../diagrams/nov-removals.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Any best choice] --> B[Swap in the earliest end]
    B --> C[No overlap is created]
    C --> D[The same problem is left]
    D --> E[So the first choice is safe]
```

</details>
