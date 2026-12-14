[Stack](../README.md) | [Repository root](../../README.md)

# The lesson prices, day by day

## The script

Seven prices: one hundred, eighty, sixty, seventy, sixty, seventy five, eighty five. Each is read once, and the stack holds a price with the span it already covers, falling from the bottom to the top.

## One day at a time

- Day zero, one hundred. The stack is empty, so the span is one. Push the pair. Stack: one hundred with one.
- Day one, eighty. The top is higher, so nothing is popped and the span is one. Stack: one hundred with one, eighty with one.
- Day two, sixty. The top is higher again, so the span is one. Stack: one hundred, eighty, sixty, each with one.
- Day three, seventy. Sixty is at or below, so it is popped and its span of one is added. The eighty above seventy stops the popping. Span two. Stack: one hundred, eighty, seventy with two.
- Day four, sixty. The top is higher, so the span is one. Stack: one hundred, eighty, seventy with two, sixty with one.
- Day five, seventy five. Sixty is popped and adds one, so the span is two. Seventy is popped and adds two, so the span is four. The eighty stops it. Stack: one hundred, eighty, seventy five with four.
- Day six, eighty five. Seventy five is popped and adds four, so the span is five. Eighty is popped and adds one, so the span is six. The one hundred stops it. Stack: one hundred with one, eighty five with six.

## What the ledger shows

- Seven pushes, one per day.
- Five pops, one at the third day and two each at the fifth and sixth.
- Two days left waiting, the one hundred and the eighty five, which are the only prices no later price reached.
- The spans are one, one, one, two, one, four and six, adding to sixteen.

The day worth noticing is the fifth. Its one pop of the sixty adds one, and its pop of the seventy adds two, so a single comparison at that day took three days of history at once.

## Where the counts come from

The pushes are the length, because every day is pushed. The pops are the days that meet a price at or above their own later, which is five of the seven. The two left are the prices nothing later reached.

The direct walk reads fifteen pairs: none at the first day, then one, one, two, one, four and six. The stack reads seven, which is the length and no more, so the run it adds in one pop is the work the walk does by hand.

![Diagram: Seven prices](../diagrams/ss-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seven prices"]
 A --> B["Seven pushes"]
 B --> C["Five pops"]
 C --> D["Two still waiting"]
```

</details>

