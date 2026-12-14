[Linked List](../README.md) | [Repository root](../../README.md)

# One Sum, Column by Column

## The sum

The lesson's numbers are three hundred and forty two and four hundred and sixty five, which the chains hold as two four three and five six four, least significant digit first. The answer is eight hundred and seven, held as seven zero eight.

This page walks the carry loop over those two chains and writes down every read and every write, so the counters the row quotes can be checked by hand.

![Diagram: Three hundred and forty two plus four hundred and sixty five](../diagrams/at-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["342 plus 465"]
 A --> B["Ones: 2 and 5"]
 B --> C["Tens: 4 and 6"]
 C --> D["Hundreds: 3 and 4"]
 D --> E["Answer 7 0 8"]
```

</details>

## The walk

The loop starts with a dummy node in front of the answer, a tail pointing at it, and a carry of zero. The dummy is never part of the answer; it is there so the first written node needs no special case.

- Column one. The left chain gives two, the right gives five, the carry is zero, so the sum is seven. The carry becomes zero and a node holding seven is written and hung on the tail. Two reads, two writes.
- Column two. The left gives four, the right gives six, the carry is zero, so the sum is ten. The carry becomes one and a node holding zero is written. Four reads, four writes.
- Column three. The left gives three, the right gives four, the carry is one, so the sum is eight. The carry becomes zero and a node holding eight is written. Six reads, six writes.
- The loop's fourth test. Both chains are spent and the carry is zero, so the loop ends without a fourth node.

The answer reads seven zero eight from the dummy's next node, which is eight hundred and seven. The counters are six moves, six writes and one pass, which is what the row quotes.

## The same sum on the array route

The array route reads the same six digits into two arrays, then writes four cells: one for each of the three columns and one for a carry position it always reserves. Its fourth pass builds the chain from those cells, writing three nodes and six more writes, and trimming the reserved position because it holds a zero.

That is where its ten writes come from against the loop's six. The sum is the same and the answer is the same, and the extra four writes buy nothing here.

## The sum that grows

On ninety nine plus one the columns run out of digits before the carry does. Two columns are read, three nodes are written, and the last node holds the carry. The counters are three moves and six writes, and the answer reads one zero zero, which is a hundred.

## What the ledger shows

- The loop reads each digit once and writes each answer node once.
- The carry is carried in a single number between columns.
- The dummy node removes the special case for the first node and costs no write.
- The answer is written in the order it is read, so no reversal is needed.
