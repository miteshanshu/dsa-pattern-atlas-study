[Stack](../README.md) | [Repository root](../../README.md)

# The lesson bars, one basin at a time

## The script

Six bars: four, two, zero, three, two, five. Each bar is read once, and the stack holds the bars whose basin is still open, with heights falling from the bottom to the top.

## One bar at a time

- Bar zero, four. The stack is empty. Push. Open: four.
- Bar one, two. The four is taller, so nothing closes. Push. Open: four, two.
- Bar two, zero. The two is taller, so nothing closes. Push. Open: four, two, zero.
- Bar three, three. The zero is lower, so it is popped as a floor. The left wall is the two at bar one, the width is one, and the depth is the two minus zero, so two units. The two at bar one is lower too, so it is popped as a floor. The left wall is the four at bar zero, the width is two, and the depth is three minus two, so two more units. The four is taller than the three, so the pass stops. Push. Open: four, three.
- Bar four, two. The three is taller, so nothing closes. Push. Open: four, three, two.
- Bar five, five. The two at bar four is popped, with the three as its left wall, a width of one and a depth of one. The three at bar three is popped, with the four as its left wall, a width of four and a depth of one, so four units. The four at bar zero is popped, but the stack is then empty, so nothing is added for it. Push. Open: five.

## What the ledger shows

- Six pushes, one per bar.
- Five pops, one per bar except the five at the end, which stays open.
- Nine units of water: two, two, one and four.
- The three at bar three is the bar worth noticing: it closes two basins at once, and the second of them spans four cells at a depth of one.

## Where the counts come from

The pushes are the length. The pops are the bars that are ever a floor, and the bar left open is the last one, because no taller bar follows it. The scan of both walls reads forty two bars on the same six, because the zero alone reads six bars twice.

![Diagram: Six bars](../diagrams/tr-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Six bars"]
 A --> B["Six pushes"]
 B --> C["Five pops"]
 C --> D["Nine units of water"]
```

</details>

