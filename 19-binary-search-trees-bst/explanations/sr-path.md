[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The path a search leaves

## One reference and one comparison

A search keeps one reference to the node it is looking at. Each step compares the wanted value with that node's value, writes the node down, and moves the reference to one child. Nothing else is kept, so the extra space of a search is a single reference, and the time is the number of moves.

## The path is the proof

Writing each compared value down turns the search into a record that can be checked. On the lesson tree the path to forty is fifty, thirty, forty: each value is on the side the rule says it should be, and the last one is the answer. The path to a missing forty-five is the same three values, and the search ends when forty's right reference is empty, which is the place a forty-five would have been inserted.

The path answers three questions that a plain yes or no cannot.

- Whether the search obeyed the rule at every step, which a wrong implementation fails on some path.
- Where the value would be inserted, which is the last node on the path.
- How deep the search went, which is the cost.

## A hit and a miss cost the same

A miss is not cheaper than a hit at the same depth. Both end after the last comparison, and the only difference is whether the last node's value matched or the reference became empty. On the lesson tree both the hit for forty and the miss for forty-five take three steps.

## The recursion is the same walk

A recursion passes the child reference into the next call instead of moving a variable, so the comparisons, their order and the count are the same. The difference is where the pending references live: in a variable for the loop, in call frames for the recursion. A long chain makes the recursion as deep as the tree is tall, which is why the loop is the safer form on a shape that may not be balanced.

![Diagram: the path of a search](../diagrams/sr-path.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask for forty] --> B[Fifty is larger]
  B --> C[Thirty is smaller]
  C --> D[Forty matches]
  D --> E[Three comparisons]
  E --> F[The path is the record]
```

</details>

## Where to read next

[What the order answers](sr-order.md) turns the same rule into a range and a rank, and the [ledger](../worked-examples/sr-ledger.md) records the counts this row prints.
