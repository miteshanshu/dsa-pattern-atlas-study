[Stack](../README.md) | [Repository root](../../README.md)

# The lesson heights, bar by bar

## The script

Seven bars: two, four, four, three, five, one, six. Each is read once, a zero is read after the last one, and the stack holds the open bars with heights increasing from the bottom to the top.

## One bar at a time

- Bar zero, two. Nothing to close. Push zero. Open: two.
- Bar one, four. The two is shorter, so nothing closes. Push one. Open: two, four.
- Bar two, four. The four before it is at least as tall, so it closes with a width of one and an area of four. Push two. Open: two, four.
- Bar three, three. The four at bar two closes with a width of two and an area of eight, because bar zero is below it on the stack. Push three. Open: two, three.
- Bar four, five. The three is shorter, so nothing closes. Push four. Open: two, three, five.
- Bar five, one. The five closes with a width of one and an area of five, the three closes with a width of four and an area of twelve, and the two closes with a width of five and an area of ten. Push five. Open: one.
- Bar six, six. The one is shorter, so nothing closes. Push six. Open: one, six.
- The zero after the last bar. The six closes with a width of one and an area of six, and the one closes with a width of seven and an area of seven. Nothing is left open.

## What the ledger shows

- Seven pushes, one per bar.
- Seven pops, one per bar, because the zero closes the last two.
- Nothing left open, which is what the final zero guarantees.
- The areas measured, in order: four, eight, five, twelve, ten, six and seven, and the largest is twelve.

The bar of height three is the one worth noticing: it closes when the one arrives, and its width of four covers the bars three and four as well as itself, because both of those are taller and were popped before it.

## Where the counts come from

The pushes are the length. The pops are also the length, because every bar closes exactly once, and the final zero is the read that makes that true for the bars at the end.

The expansion reads twenty five neighbours: the bar of height three reads four to its left and one to its right before it stops, and the bar of height one reads five to its left and one to its right. The stack reads eight, which is the length plus one.

![Diagram: Seven bars](../diagrams/lr-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seven bars"]
 A --> B["Seven pushes"]
 B --> C["Seven pops"]
 C --> D["Nothing left open"]
```

</details>

