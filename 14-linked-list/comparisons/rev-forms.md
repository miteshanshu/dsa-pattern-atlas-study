[Linked List](../README.md) | [Repository root](../../README.md)

# Four forms of one reversal

## The forms

- The whole chain. Previous starts at nothing, current at the head, and the loop runs until current is nothing. Every node is visited once and every next reference is written once, so the cost is the length in steps and the length in writes. On the five node chain that is five and five.
- A segment. The walk first reaches the node before the segment and keeps it, then reverses the segment with the same loop, then joins the reversed segment in front and its old first node back to the rest. On positions two to five of the five node chain that is five steps and six writes: four for the segment and two for the joins.
- Groups of a size. Each group is measured first, so the loop pays a step per node to measure and a step per node to reverse, and a group of one therefore costs two steps and changes nothing. On the five node chain with groups of two the answer is nine steps and seven writes, and the leftover node stays where it is.
- By values. The values are copied into an array, the array is reversed and the values are written back. On the five node chain that is four value writes and no link writes, and the answer as an array is the same as the whole-chain reversal.

![Diagram: Four forms](../diagrams/rev-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One walk, three references"]
 A --> B["Whole chain"]
 B --> C["A segment, then two splices"]
 C --> D["Groups of k"]
 D --> E["Values swapped, links untouched"]
```

</details>

## When each one is the right one

The whole chain is the form to write first, because every other form is this loop with a splice added. The segment form is right when the caller names two positions, and it is the form behind the practice problem that reverses a range. The group form is right when the caller names a size and wants the leftover left alone, and it is the form behind the growing-group practice problem. The by-values form is right only when the nodes themselves must stay where they are, for example when other references into the chain must keep pointing at the same positions; in every other case it does more work and hides the change from a reader of the code.

## What the forms agree on

All four answer the same values in the same order for a whole-chain reversal, and the tests check that on three hundred random chains. They do not agree on the chain itself: the first three leave every node in the same place and change the links, and the fourth leaves every link and moves the values. A caller holding a reference to the third node sees the value that was there before in the first three forms only if the chain length is odd.

## What the forms do not agree on

The counters do not compare across forms, because a value write is not a link write. The page states the difference rather than adding them up: the first three forms pay in links, and the fourth pays in values and in the array it needs.
