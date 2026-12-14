[Stack](../README.md) | [Repository root](../../README.md)

# Stock Span Problem

## The row and what it asks

This row is the eighth with the same technique label, Monotonic Stack, and it asks for a number rather than a position: for every day, how many days back, counting today, the price stayed at or below today's price without a higher price in between. That count is the span.

The source maps the row to Monotonic Stack, and the guide for that label already serves the fifth, seventh and eighth rows, so this row reuses it and adds nothing to it.

## The change from the rows before

The previous rows answered with a position and popped a candidate without keeping anything about it. Here a popped day is not thrown away: it hands over the span it already covers, and the arrival adds that span to its own.

That single change is what makes the pass linear instead of quadratic, and it is the reason the stack holds a pair rather than an index.

## Why one pop can add a whole run

A day on the stack covers a run of days ending at itself, and every day in that run is at or below its price. When a later price pops it, that later price is at or above the popped price, so it is at or above every day in the run as well, and the whole run belongs to the arrival's span.

The run does not need to be walked again. That is the work the stack saves, and on the lesson array it saves six of the fifteen reads a direct scan makes.

## What the row counts

- The reads, one per day on the stack route.
- The pushes, one per day.
- The pops, at most one per day, and exactly the days that meet a price at or above their own later.
- The waiters left at the end, which are the days no later price reached.

## The lesson prices

Seven prices: one hundred, eighty, sixty, seventy, sixty, seventy five, eighty five.

- The first three each cover only themselves, because each is lower than the one before it.
- Seventy covers itself and the sixty before it, so its span is two.
- The sixty at the fifth day covers only itself, and the seventy five after it takes that sixty and the seventy, so its span is four.
- The eighty five at the end takes the seventy five and the eighty, and stops at the hundred, so its span is six.

The spans are one, one, one, two, one, four and six, which add to sixteen, with seven pushes, five pops and two days left waiting.

## The three shapes worth knowing

- A rising run of prices pops every waiting day, so each new span is the whole run so far.
- A falling run pops nothing, so every span is one and the stack grows to the length.
- Equal prices pop each other, so a run of equal prices chains into a growing span.

## What the answer has to keep true

- Both routes give the same spans on the lesson prices, with the counts above.
- Random prices agree with a scan that shares no code with either route.
- The stack route reads each day once and pushes each day once.
- The spans are at least one and never reach past the start of the array.

## Where this goes next

The next row asks for the next greater value on a different scale, and the practice problems here use the same counting idea: a run that ends at a boundary, counted from where it starts.

![Diagram: A price arrives](../diagrams/09-stock-span-problem.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A price arrives"]
 A --> B["Pop what is not greater"]
 B --> C["Add the popped span"]
 C --> D["Push today with its span"]
```

</details>

