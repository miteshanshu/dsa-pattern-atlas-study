[Linked List](../README.md) | [Repository root](../../README.md)

# The ledger of one middle

## The list

The chain holds three, one, four, one, five. Its size is five and it is built once before the calls, because no call here changes it except split.

## The middle

Slow starts on the three and fast starts on the three. The first test finds the three's next reference and that reference's next reference, so both are real: slow moves to the one, fast moves to the one after the four. The second test finds the four's next reference and its next reference, so both are real again: slow moves to the four, fast moves past the five to nothing. The third test finds nothing, so the loop stops and slow stands on the four.

Two slow steps, four fast steps, three tests, and the widest gap between the two references is two nodes. The answer is the four, which is the third of five nodes.

![Diagram: The ledger](../diagrams/mid-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Chain three, one, four, one, five"]
 A --> B["middle: two slow steps"]
 B --> C["fast: four steps"]
 C --> D["length: five steps"]
 D --> E["split: middle plus rest"]
```

</details>

## The first middle

The same chain through the other form stops one test earlier, because it asks whether the fast reference's next reference and that reference's next reference are both real before moving. On five nodes it answers the same node, the four. On four nodes the two forms part: the second middle is the third node and the first middle is the second.

## The length and the parity

The length call walks every node and reports five steps. The parity call moves the fast reference twice at a time and reports four fast steps and an odd length, because fast ends on the five rather than on nothing.

## The split

The split call finds the four, saves the one after it as the right half, and sets the four's next reference to nothing. It reports two slow steps and leaves three, one, four and one, five. Exactly one link was written, which is the only write this lesson makes.

## The empty chain and one node

The empty chain answers nothing from every call that answers a node, and its counters stay at zero, because the first test finds nothing before any step. One node answers itself with no step and no write, because the fast reference's next reference is nothing on the first test.

## What the ledger says

The middle costs half the chain in slow steps and the whole chain in fast steps, and it needs no count. The count costs the whole chain and then the first half again, which is seven steps on this chain. The parity comes free from the same loop. The split is the middle plus one write.
