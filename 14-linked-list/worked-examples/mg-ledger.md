[Linked List](../README.md) | [Repository root](../../README.md)

# Merge ledger

Every case below is run by the demo and asserted by the tests. The counts are printed by the checked implementation, not estimated.

## The lesson chain

One, two, four and one, three, four.

- Comparisons: five.
- Writes through the dummy: six.
- Loop turns: five.
- Answer: one, one, two, three, four, four.
- The same merge with the head chosen by hand: five comparisons, five writes.
- The same merge recursively: five comparisons, five writes.

## The empty cases

- Left empty, right two and five: the right chain comes back unchanged, no comparisons, one write.
- Right empty, left two and five: the left chain comes back unchanged, no comparisons, one write.
- Both empty: nothing comes back, no comparisons, no writes.

The one write in the single-empty cases is the reference that attaches the surviving chain to the dummy. It is a write even though no node was taken, which is why a merge's write count is one more than its loop turns.

## Equal values

Left two, two, two and right two, two.

- Comparisons: three.
- Writes: four.
- Answer: two, two, two, two, two, with the left chain's three nodes first.

The loop ends when the left chain is used up, after three turns, and the right chain's two nodes are attached with one write. Three comparisons for five nodes is the smallest possible here, because the answer is already ordered.

## Nodes, not copies

Merging one, four with two, three returns a chain whose head is the left chain's first node, and the reference that walks the answer finds nodes that also sit in the inputs. That is the row's whole point: the answer is the inputs, rewired.

## The two practice problems

- 1019 on two, one, five answers five, five, zero.
- 1019 on two, seven, four, three, five answers seven, zero, five, five, zero.
- 2326 on three rows and five columns from thirteen values answers the three rows three, zero, two, six, eight, then five, zero, minus one, minus one, one, then five, two, four, nine, seven.
- 2326 on one row and four columns from three values answers zero, one, two, minus one.

## Where these come from

The merge cases are printed by the demo in the lesson's package. The two practice answers are the official examples, read from the saved statements rather than from memory, and the tests assert them exactly.

![Diagram: The merge ledger](../diagrams/mg-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1, 2, 4 and 1, 3, 4"]
 A --> B["Five comparisons"]
 B --> C["Six links through the dummy"]
 C --> D["Five links by hand"]
 D --> E["1, 1, 2, 3, 4, 4"]
```

</details>
