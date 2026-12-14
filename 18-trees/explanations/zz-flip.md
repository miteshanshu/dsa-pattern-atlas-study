[Trees](../README.md) | [Repository root](../../README.md)

# The flip form and the front insert form

## Two ways to turn a level

Both forms produce the same answer. They differ in when the turning happens.

- The flip form reads the level into a list and reverses that list before adding it. The queue is untouched and the cost is one reversal per odd level.
- The front insert form builds each level in place: an even level's values are added at the end, an odd level's values are added at the front, so the level comes out backwards without ever being reversed.

## The front insert form has no queue

The front insert form is a depth-first walk. It carries the depth down the recursion, and the depth is the level number, so it knows the direction without a queue at all. The price is that it keeps one list per level while it goes, which is the same list the answer needs.

On the lesson tree it reports six visits, a largest depth of two, two front inserts and two flips, because the odd level has two values and each one is inserted at the front.

## When to use which

- Use the flip form when the walk is already level by level, because the reversal is a single call and the code stays flat.
- Use the front insert form when the tree is deep and a queue would hold a wide level, or when the answer is needed as levels and the recursion is already there.

## Where it goes wrong

- Reversing an even level, which turns the first level round and puts the root last.
- Inserting at the front on an even level, which gives the level backwards.
- Inserting at the front but adding the level after the walk, so the values land in the wrong list.

![Diagram: the queue reads forward](../diagrams/zz-flip.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The queue always reads a level forward] --> B[The level number says which way to write it]
  B --> C[Even levels stay as they came]
  C --> D[Odd levels are reversed before they are added]
  D --> E[One reversal per odd level]
```

</details>
