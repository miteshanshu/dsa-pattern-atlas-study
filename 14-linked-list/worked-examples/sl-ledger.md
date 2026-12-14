[Linked List](../README.md) | [Repository root](../../README.md)

# One Sort, Split by Split

## The chain

The lesson chain holds seven values in this order: four, two, seven, one, nine, three, eight. The answer is one, two, three, four, seven, eight, nine, in the same nodes.

This page walks the top down sort over that chain and writes down every split and every merge, so the counters the row quotes can be checked by hand.

![Diagram: Seven values to one ordered chain](../diagrams/sl-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seven values"]
 A --> B["Six splits"]
 B --> C["Six merges"]
 C --> D["Twenty five writes"]
 D --> E["Answer 1 2 3 4 7 8 9"]
```

</details>

## The splits

The chain of seven is walked by the slow and fast references until the fast one reaches the end, and the slow one stands on the fourth node, the value one. Its next reference is set to nothing, which is the first split, and the halves are four, two, seven, one and nine, three, eight.

Each half is then split the same way. Four, two, seven, one splits after the second node into four, two and seven, one. Nine, three, eight splits after the first node into nine and three, eight. The chains of two are split once more into single nodes, and single nodes need no split. That is six splits in all, which is what the row quotes.

## The merges

Each pair of single nodes is merged into a chain of two, then the chains of two are merged into chains of four, and the two chains of four and three are merged into the answer. That is six merges, one per internal node of the split tree, which is the general rule: a merge sort makes exactly one merge for every split.

The first merge compares four and two, takes two, then attaches four with one write. The second compares seven and one, takes one, then attaches seven. The third compares nine with three and eight: it takes three, then nine, then attaches eight. The fourth merges four, two with seven, one and answers one, two, four, seven. The fifth merges nine with three, eight and answers three, eight, nine. The last merges one, two, four, seven with three, eight, nine and answers the chain in order.

## The counters

The whole sort visits twenty three nodes, writes twenty five references and makes six cuts and six merges. The writes are the six cuts, the twenty three attachments inside the merges, and the two tail attaches where a run was spent before the other.

## The edges on the same page

A chain of four values that is already in order costs six moves and ten writes: the sort cannot tell, so it splits and merges anyway. A chain of five in reverse order costs eleven moves and thirteen writes. A single node costs nothing at all, and an empty chain costs nothing and answers nothing.

## What the ledger shows

- A merge sort makes one merge per split, whatever the order of the values.
- The order of the input changes the comparisons inside the merges, not the shape of the tree.
- An already sorted chain pays the full cost, which is why a real sort checks first when it can.
- The value array route answers the same order for fewer writes by not sorting the chain at all.
