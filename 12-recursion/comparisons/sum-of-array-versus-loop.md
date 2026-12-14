# Recursive sums, halves and a loop

[Recursion](../README.md) | [Repository root](../../README.md)

## Three shapes for the same sum

- The one-item reduction: the first item plus the sum of the rest.
- The halves reduction: the sum of the left half plus the sum of the right half.
- A loop: one running total and one pass over the items.

All three give the same answer. The tests compare the two recursions with the loop for every length from 0 to 300 and for the largest length the class accepts.

## Where each shape wins

The loop wins for the sum itself. It has the same additions, it needs no stack and it has no length limit. The one-item reduction is the plainest recursion and the form to learn, because the same shape carries over to problems where each step changes the input in a way a loop does not show, such as the array of neighbor sums in problem 2221. The halves reduction keeps the chain short, which matters when the array is long, and it is the shape behind divide and conquer, which a later row of this chapter teaches.

For problem 1945 a loop over the digits is as short as the recursion. For problem 2221 a loop that rebuilds the array is as short, and a row of Pascal's triangle gives the answer in one pass. For problem 1639 a table filled by columns does the same work without recursion. The practice page says so.

## The stack cost

The one-item reduction has `n + 1` calls waiting at the deepest point. The halves reduction has about `log n`. A loop has none. In Java a chain of tens of thousands of calls overflows the stack, so a long array needs a loop or halves.

![Diagram: the three shapes](../diagrams/sum-of-array-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One item plus the rest"] --> B
 B["Two halves added"] --> C
 C["A loop with one total"] --> D
 D["All three give the same sum"] --> E
 E["Only the stack differs"]
```

</details>

## Measured against the tests

The module tests compare both recursions with the loop on random arrays, with the counts of calls by formula and by an explicit stack, and with the exact trace. The problem tests compare each class with a different method: a text and big integers for 1945, a row of Pascal's triangle for 2221, and a table by columns and an exhaustive search for 1639. No timing is claimed.
