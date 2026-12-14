[Linked List](../README.md) | [Repository root](../../README.md)

# The practice route

## Two problems, one kind of write

Both problems on this page change references deliberately and have to leave a chain that is still correct. Neither of them removes a loop, which the page states plainly: the row's own lesson carries that, because the problem that asks for it is a chapter exercise rather than a LeetCode one.

![Diagram: The practice route](../diagrams/rm-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["138: copy every pointer"]
 A --> B["2807: insert between neighbours"]
 B --> C["Both checked against a rebuild"]
 C --> D["Both keep the original"]
```

</details>

## Medium: 138, Copy List with Random Pointer

A chain whose nodes also hold a random reference has to be copied deeply: every new node must point at new nodes and none at an original. The official example is seven, thirteen, eleven, ten, one with random references at none, zero, four, two and zero.

The row's habit applies in its second form: decide the structure first, then write references. One pass makes a copy of every node and remembers it, a second pass sets each copy's next and random from the remembered copies. The demo prints the copy's values and its random indices and confirms that no copy shares a node with the original, and the harness repeats that check on two hundred random lists.

## Medium: 2807, Insert Greatest Common Divisors in Linked List

Between every pair of neighbouring nodes a new node is inserted, holding the greatest common divisor of the two values. The official examples are eighteen, six, ten, three, which becomes eighteen, six, six, two, ten, one, three, and seven alone, which is unchanged.

This is the row's other kind of pointer update: an insert between two nodes, done by pointing the new node at the second and the first at the new node, then continuing from the new node's successor. The harness checks that the length doubles minus one, that the ends are unchanged, and that every inserted value is the divisor of its two neighbours.

## Why there is no third problem

The problem that asks to remove a loop does not exist on LeetCode; the two rows before this one already cover 141, 142, 287 and 457, and all four are used. Rather than reuse one, the page carries the two pointer-update problems above and says how each one fits.

## What each page checks

Each solution page states its method and its complexity, and each is checked against an independent rebuild on random inputs: a structural comparison for the copy and a divisor-by-divisor comparison for the insertion.
