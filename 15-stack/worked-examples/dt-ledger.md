[Stack](../README.md) | [Repository root](../../README.md)

# The lesson temperatures, day by day

## The script

Eight days: sixty, sixty five, sixty two, seventy, sixty six, sixty four, seventy two, sixty eight. Each is read once, and the stack holds the days still waiting, with temperatures falling from the bottom to the top.

## One day at a time

- Day zero, sixty. The stack is empty, so nothing is answered. Push zero. Stack: sixty.
- Day one, sixty five. Sixty is cooler, so it is popped and answers one. Push one. Stack: sixty five.
- Day two, sixty two. The sixty five is warmer, so nothing is popped. Push two. Stack: sixty five, sixty two.
- Day three, seventy. Sixty two is cooler, so it answers one. Sixty five is cooler, so it answers two. The stack is empty. Push three. Stack: seventy.
- Day four, sixty six. The seventy is warmer, so nothing is popped. Push four. Stack: seventy, sixty six.
- Day five, sixty four. The sixty six is warmer, so nothing is popped. Push five. Stack: seventy, sixty six, sixty four.
- Day six, seventy two. Sixty four answers one, sixty six answers two and seventy answers three. The stack is empty. Push six. Stack: seventy two.
- Day seven, sixty eight. The seventy two is warmer, so nothing is popped. Push seven. Stack: seventy two, sixty eight.

## What the ledger shows

- Eight pushes, one per day.
- Six pops, one at the first day and two each at the third and sixth days.
- Two days left waiting, the seventy two and the sixty eight, which are the days no warmer day followed.
- The waits are one, two, one, three, two, one, zero and zero, adding to ten.

The sixth day is the one worth noticing: three days were waiting under it, and one arrival answered all three, so a single read settled three waits.

## Where the counts come from

The pushes are the length, because every day is pushed. The pops are the days that meet a warmer day later, which is six of the eight. The two left are the days nothing warmer followed, and they answer zero.

The direct scan reads eleven pairs: one at the first day, then two, one, three, two, one, one and none. The stack reads eight, which is the length and no more, and the difference is the work the waiting list saves.

![Diagram: Eight days](../diagrams/dt-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Eight days"]
 A --> B["Eight pushes"]
 B --> C["Six pops"]
 C --> D["Two still waiting"]
```

</details>

