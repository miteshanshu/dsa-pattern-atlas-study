# The three readings

The row joins the same ropes three ways, and the differences are the point.

## The heap

A heap of lengths, join the two shortest, put the sum back.

## The two queues

Sort once, keep the joined lengths in a second queue, take the two smallest of the two fronts.

| Reading | Work | Use |
| --- | --- | --- |
| the heap | a logarithmic step per join | the answer |
| two queues | a sort and one pass | the same total |
| exhaustive | every order of joins | the check |

## The exhaustive search

Try every pair as the first join, then every pair of what is left, and return the smallest total. It is exponential and meant for a handful of ropes, which is what makes it a check rather than an answer.

It agrees with the heap on two hundred random sets, and the two readings agree with each other on three hundred.

![Diagram: three readings of one total](../diagrams/rop-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One total, three readings"] --> B["The heap joins the two shortest"]
 B --> C["Two queues give the same total"]
 C --> D["The exhaustive search tries every order"]
 D --> E["All three agree on every small set"]
```

</details>

[Editable diagram](../diagrams/rop-forms.mmd).

## What the three do not differ in

They do not differ in the total, and they do not differ in the rule: all three join the two shortest, and the difference is only how they find them. That is worth seeing once, because it separates the reading from the data structure the reading is usually taught with.

## Where to read next

- [The ledger](../worked-examples/rop-ledger.md)
- [Why two queues work](../explanations/rop-two-queues.md)
- [The row](../notes/14-connect-ropes.md)
