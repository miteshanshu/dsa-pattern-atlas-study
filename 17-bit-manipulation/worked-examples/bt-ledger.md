[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked example: one, two and three

## The values

One is `1`, two is `10` and three is `11`. Read from the top bit down, they share long runs of zeros and part company in the last two positions.

## The tree

Inserting the three builds thirty-five nodes, because each value adds only the branches it does not share. The counts on the shared upper nodes are three, and the lower ones differ: the branch for a final zero holds one value and the branch for a final one holds two.

## The count

Counting values whose xor with three is below two walks the limit's bits. Two is `10`, so the walk adds the branch that matches three's bit where the limit has a one and follows the other branch elsewhere, and it answers two, which is the pair of three with one and with two.

## The same walk on a range

Pairs whose xor lies between two and six among one, two and three are two pairs, and comparing every pair says the same. The same tree answers a second question without being rebuilt.

## The same walk on letters

The second problem runs the identical walk over letters instead of bits: follow a branch per letter, create it when missing, and mark the node where a word ends, so a search reads a path and a prefix check reads part of one.

![Diagram: thirty-five nodes, two counted](../diagrams/bt-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One, two, three] --> B[Thirty-five nodes]
  B --> C[Count below two: two]
  C --> D[The oracle agrees]
```

</details>
