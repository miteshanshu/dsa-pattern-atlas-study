[Stack](../README.md) | [Repository root](../../README.md)

# The rule that carries a span

## The invariant

The stack holds pairs of a price and the span that price already covers, and the prices fall from the bottom to the top. The top is the nearest day that can still be reached by a later price, which is why it is compared first.

The span of a pair counts the days from the start of its run to the day it was pushed. Two pairs never overlap, so the spans on the stack always add up to the number of days pushed so far.

## The loop

For each price from left to right:

- Start the span at one, for today itself.
- While the stack is not empty and the top price is at or below today's price, pop the top and add its span.
- Push today's price with the span it ended with.

The comparison is at or below, so an equal price pops. A day with the same price still has a span of at least one, and the arrival covers that day too, so leaving it on the stack would double count it later.

## Why the top is the right comparison

Suppose the stack holds a hundred and then eighty, and eighty five arrives. Eighty five is above eighty, so eighty is popped and its span is added, and the hundred below is above eighty five, so the popping stops. The span is one for today, one for the eighty, and the run those two cover, which is two days. Nothing before the hundred can be reached, because the hundred is higher than today.

If the stack had kept the eighty below the hundred in the wrong order, the arrival would have stopped at the wrong day and undercounted.

## Why the total work is linear

Each day is pushed once and popped at most once, so the pops over the whole pass are bounded by the length. A rising array pops every day exactly once and still totals one pop per day.

## What the pass cannot do

It gives the span, which is a count, and not the position of the nearest higher day. A question that needs the position of the previous greater day, like the seventh row, keeps indices and pops them without keeping a count. The pair is what makes a count possible, and it is also what makes the positions unavailable.

![Diagram: The stack falls to the top](../diagrams/ss-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The stack falls to the top"]
 A --> B["Equal prices pop too"]
 B --> C["A pop donates a whole run"]
 C --> D["The top is the wall"]
```

</details>

