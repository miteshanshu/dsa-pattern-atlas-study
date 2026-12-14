# 210 Course Schedule II

[The row itself](../notes/12-cycle-detection-in-directed-graph.md) · [The practice pair](../problem-sets/dircycle-practice.md) · [Chapter 24](../README.md)

![Diagram: the course order route](../diagrams/dircycle-solution-210.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Count what each course waits on"] --> B["Take the free ones"]
    B --> C["Lower their dependants"]
    C --> D["Order, or empty"]
```

</details>

## The problem

The same input as the previous problem, and a different answer: an order in which every course can be taken, or an empty array when the pairs hold a cycle. Several orders may be valid and the statement accepts any of them.

## The route

The compiled Q210 answers the peel's order directly, and the peel writes the order as it goes:

```java
                waiting[next]--;
                if (waiting[next] == 0) {
                    ready.addLast(next);
```

The compiled peel lowers a course's count as its prerequisites are taken and queues it when the count reaches zero, so the array respects every pair. A short array means some course never became ready, and the row's code answers an empty array in that case rather than the partial order.

## Why the order is valid

A course joins the queue only when its waiting count falls to zero, and that happens only when every course pointing at it has been taken. So every pair is respected by construction, and no check afterwards is needed.

The reverse is also true: a course that never becomes ready waits on another that never becomes ready, and a finite set of such waits closes a loop. That is the cycle, and it is why the short array is the negative answer.

## The official examples

The first board is one pair and answers zero then one. The second has four courses with two prerequisites on the last, and several orders are valid; the statement's own example is one of them. The third is a single course, which answers its own order rather than an empty array.

All three are covered by the practice tests, which check that every pair points forward rather than comparing the array to a fixed sequence, and with a board that holds a cycle and answers an empty array.

## Costs

One number per course, one queue, and each pair read twice: once to build the counts and once when its tail is taken. The time is the courses and the pairs, and the space is the counts plus the order.

There is no recursion, so a long chain of prerequisites costs no stack. That is the practical reason this problem is written with the peel rather than with the colour walk that answers the previous one.
