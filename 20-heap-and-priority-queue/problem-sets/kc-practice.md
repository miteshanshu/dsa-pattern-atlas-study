[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: ladders on the largest climbs, and the longest course dropped

Both problems keep a bounded heap over a key that is not a distance, which is the point of the practice: the reading travels, and only the comparison changes.

## 1642. Furthest Building You Can Reach

Medium. A climb is paid for by a ladder or by bricks, so the ladders are worth most on the largest climbs. A min heap keeps the climbs the ladders have been promised to, and when it holds more than there are ladders the smallest is paid for with bricks.

- Answer the heights 4, 2, 7, 6, 9, 14, 12 with five bricks and one ladder.
- Then the nine heights with ten bricks and two ladders.
- Then the four heights with seventeen bricks and no ladder, and say why the heap is empty at the end.

## 630. Course Schedule III

Hard. Taking the courses in the order of their last day is the only order that can be right, and a max heap keeps the lengths of the courses already chosen so that the longest can be dropped when the total passes the current last day.

- Answer the four courses, where the answer is three.
- Then a single course, and then the pair 3 by day 2 and 4 by day 3, where nothing can be taken.
- Then say what the heap holds and why dropping the longest course never costs a course.

## The order to try them

1. Read [why a max heap of the k nearest](../explanations/kc-heap.md) and write the reading from memory.
2. Solve 1642, then say which heap is used and what its root holds.
3. Solve 630, then say what the sort order is for and what the heap holds.
4. Come back to [the row](../notes/10-k-closest-points.md) and say what changes when the key is not a distance.

![Diagram: the practice route](../diagrams/kc-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[1642 keeps a min heap of the climbs] --> B[The ladders go to the largest climbs]
  B --> C[630 keeps a max heap of the course lengths]
  C --> D[The longest course is dropped]
  D --> E[Both keep a bounded heap over a key]
```

</details>

## Where to read next

- [Furthest Building You Can Reach](../solutions/furthest-building-you-can-reach-1642.md)
- [Course Schedule III](../solutions/course-schedule-iii-630.md)
- [The guide this row writes](../../patterns/bounded-max-heap.md)
