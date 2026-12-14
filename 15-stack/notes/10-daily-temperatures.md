[Stack](../README.md) | [Repository root](../../README.md)

# Daily Temperatures

## The row and what it asks

This row is the fifth row's question asked again with a number for an answer: for every day, how many days until a strictly warmer day, or zero if no warmer day comes. The source maps it to a technique label of its own, Next Greater Element Pattern, and this row creates that label's guide rather than reusing one.

The stack holds the days still waiting, and their temperatures fall from the bottom to the top. A warmer day answers every waiting day it beats, which are the ones on top, and each of those days takes its answer from the distance.

## Why the stack falls to the top

A day is pushed only after every waiting day at or below its temperature has been popped, so every day below it on the stack is warmer. The top is therefore the coolest waiter, which is the one a new day is most likely to beat.

That order is kept by the pops and not by a sort, and it is what makes one comparison per pop enough. A day that is not beaten stays where it is, and a warmer day arriving later answers it then.

## What the row counts

- The reads, one per day on the stack route.
- The pushes, one per day.
- The pops, at most one per day, and exactly the days that meet a warmer day later.
- The waiters left at the end, which are the days no warmer day ever followed.

## The lesson temperatures

Eight days: sixty, sixty five, sixty two, seventy, sixty six, sixty four, seventy two, sixty eight.

- The sixty waits one day, because the sixty five is warmer.
- The sixty five waits two days, because the sixty two in between is cooler.
- The seventy waits three days, and the sixty six and the sixty four each wait two and one for the same seventy two.
- The seventy two and the sixty eight are left waiting, because nothing after them is warmer.

The waits are one, two, one, three, two, one, zero and zero, adding to ten, with eight pushes, six pops and two days left waiting. The direct scan reads eleven pairs on the same days, and the two days left at the end are the ones that make the stack route cheaper rather than the same.

## The three shapes worth knowing

- A rising run pops every waiting day, so each new day answers the whole run and the stack never holds more than one day.
- A falling run pops nothing, so every day waits to the end and the stack grows to the length.
- Equal temperatures do not pop, because the question asks for a strictly warmer day, so a run of equal temperatures waits together.

## What the answer has to keep true

- Both routes give the same waits on the lesson temperatures, with the counts above.
- Random temperatures agree with a scan that shares no code with either route.
- The stack route reads each day once and pushes each day once, and pops no more than the length.
- A day with no warmer day after it answers zero rather than the distance to the end.

## Where this goes next

The next row turns the same waiting list into the largest rectangle under a histogram, and the two after it use the two bounds of every bar. The practice problems here ask a boundary question of a different shape: which element is the largest by prime score in every subarray, and where the sorted order of an array breaks.

![Diagram: A day waits](../diagrams/10-daily-temperatures.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A day waits"]
 A --> B["A warmer day answers"]
 B --> C["The wait is the distance"]
 C --> D["Every day pushed once"]
```

</details>

