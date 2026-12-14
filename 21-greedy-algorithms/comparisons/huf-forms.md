# The three readings

The row builds the same tree three ways, and only one of them is the answer.

## The heap build

Put the weights in a heap, join the two smallest, put the sum back, and repeat.

## The sorted build

Keep the weights in one sorted list and the joined sums in a second, and take the two smallest from the front of either. It gives the same tree without a heap.

| Reading | Work | Use |
| --- | --- | --- |
| the heap | a heap of the weights | the answer |
| two queues | a sort and two pointers | the same cost |
| exhaustive | every order of joins | the check |

## The exhaustive search

Try every pair of weights as the first join, then every pair of what is left, and return the smallest total. It is exponential and meant for a handful of weights, which is what makes it a check rather than an answer.

It agrees with the heap reading on two hundred random sets, so the heap's cost is pinned by something that does not use the heap.

![Diagram: three readings of one tree](../diagrams/huf-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One tree, three readings"] --> B["The heap joins the two smallest"]
 B --> C["Two queues give the same cost"]
 C --> D["The exhaustive search tries every join"]
 D --> E["All three agree on every small set"]
```

</details>

[Editable diagram](../diagrams/huf-forms.mmd).

## What the three do not differ in

They do not differ in the tree's cost, and they do not differ in needing the weights sorted in some sense: the heap does the sorting as it goes, and the two-queue reading sorts once. The row teaches the heap because the heap is what the chapter's other rows use.

## Where to read next

- [The ledger](../worked-examples/huf-ledger.md)
- [Why the two lightest](../explanations/huf-two-lightest.md)
- [The row](../notes/13-huffman-coding.md)
