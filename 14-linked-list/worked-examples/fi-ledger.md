[Linked List](../README.md) | [Repository root](../../README.md)

# One intersection, call by call

## The lesson chains

The first chain is one, two, three, four, then seven, eight, nine. The second is five, six, then seven, eight, nine. The shared tail is three nodes long and the join is the node holding seven.

![Diagram: The ledger of the lesson chains](../diagrams/fi-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seven and five nodes, three shared"]
 A --> B["Alignment: 18 moves, 3 comparisons"]
 B --> C["Switching: 18 moves, 11 comparisons"]
 C --> D["Both answer the node seven"]
```

</details>

## The alignment route, step by step

The counts are seven and five, which costs twelve moves. The first chain is longer by two, so its pointer advances two nodes and now stands on three.

From there both move together: three against five, then four against six, then seven against seven. Three comparisons, and the answer is the node holding seven. The moves are twelve for the counts, two for the difference and four for the walk, which is eighteen.

## The switching route, step by step

Both pointers start on the heads. They move in step until the first pointer falls off its chain, which takes four moves, and it is then placed on the second chain's head while the second pointer keeps walking.

The second pointer falls off its own chain next and is placed on the first chain's head. From there the two pointers converge on the join, and the first node they both name is the one holding seven.

The route takes eighteen moves, eleven comparisons and two switches. The moves are the same as alignment; the comparisons are not.

## The other rows the demo prints

- Equal lengths: four nodes each with a shared tail of two, answer five, twelve moves by alignment and four by switching.
- No shared node: both routes answer nothing, ten moves each, and switching still reports its two switches.
- Empty first chain: both routes answer nothing, four moves, because alignment counts the second chain and switching switches at once.
- One chain that is the other: the answer is the head, and the first comparison decides it.

## The two practice problems by hand

Problem 415 with eleven and one hundred twenty three. The pointers start on the last digits, one and three, which add to four with no carry. Then one and two give three, then zero and one give one, so the answer is one, three, four. Three steps.

Problem 844 with a b hash c and a d hash c. Both pointers skip the hash and the character it deletes, so both read c, and the strings are equal. The third official example reads c against b and answers false on the first comparison.

## What the numbers mean

The ledger is the row's evidence that both routes answer the same node by different accounting. The moves are equal on the lesson chains and the comparisons are not, which is why the row measures instead of asserting that one route is cheaper.
