[Linked List](../README.md) | [Repository root](../../README.md)

# Unequal Chains and the Last Carry

## The two shapes that break a loop

A loop written for two chains of the same length works on the row's first example and fails on the two shapes that follow: chains of different lengths, and a sum that needs one more digit than either input. Both are ordinary, and both are where a careless route stops early or writes a number too wide for its node.

The fix for the first is to treat a missing digit as zero. The walk does not stop when the shorter chain ends; it stops when both have ended, and each column reads a digit from a chain only while that chain still has a node.

![Diagram: Unequal chains, walked to the end](../diagrams/at-align.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Unequal lengths"]
 A --> B["Missing digit is zero"]
 B --> C["Walk both to the end"]
 C --> D["Carry out makes a node"]
```

</details>

## The missing digit is a zero

A number written with a shorter chain is not shorter in value, it is simply finished. Four hundred and sixty five plus nine is four hundred and seventy four, and the nine has no hundreds digit to offer. Treating the absent digit as zero keeps the column arithmetic the same for every column, and the loop needs no special case for the end of the shorter chain.

This is the same reason the row's route reads a chain with a check before each digit rather than one digit from each chain unconditionally. The check is what makes the two chains of different lengths behave like two chains of the longer length, one of them padded with zeros.

## The last carry makes a node

The second shape is the carry that survives the last column. Both chains are spent, the loop would end, and a one is still in hand. That one is the most significant digit of the answer, and the loop's condition has to allow one more turn so it can be written.

The row measures it on ninety nine plus one: three moves, because three digits are read, and six writes, because three nodes are made. The third node exists only because of the carry, and it is the node that makes the answer a hundred rather than a zero and a nine read the wrong way.

## When the answer keeps its length

Most sums do not grow. If the leading digits add to less than ten and no carry arrives from the column before, the answer has as many digits as the longer input, and the route writes exactly that many nodes. The array route has to decide this after the fact, by trimming the leading zero its fixed width array leaves; the loop route never writes that zero at all, because it only writes a node when there is a digit or a carry to put in it.

## What to take away

- Walk while either chain has a node, or while a carry is in hand.
- Read a digit only from a chain that still has one, and let the other column be zero.
- The carry after the last column is a node of the answer, not a rounding detail.
- The loop route writes no leading zero, so it needs no trimming step.
