[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 1806. Minimum Number of Operations to Reinitialize a Permutation

Medium. An even number of positions is shuffled by one fixed rule: the value at an even index moves from the first half and the value at an odd index moves from the second. The question asks how many shuffles return the array to its starting order. The input is an even number between two and a thousand.

## The examples

- Two positions return after one shuffle.
- Four positions return after two shuffles, passing through zero, two, one, three.
- Six positions return after four shuffles.

## The solution

The shuffle is a fixed successor on arrangements, so repeating it walks a cycle that starts at the identity. The answer is the first time the walk comes back. The implementation applies the rule, compares with the identity and counts, which is the same walk written as a loop with the return test in the place where a cycle detector would put its meeting test.

![Diagram: Reinitialize a permutation](../diagrams/ent-solution-1806.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Apply one shuffle"]
 A --> B["Compare with the start"]
 B --> C["Count until equal"]
 C --> D["Answer is the count"]
```

</details>

## What it costs

Each shuffle is one pass of the array, and the number of shuffles is bounded by the order of the permutation, which is at most the number of positions. Time is linear in the input's size times the number of shuffles, and the extra space is one array.

## How it relates to the row

This is the row's walk where the successor is a shuffle instead of a next reference, and the question is the return rather than the entry. It is on this page because it shows the same cycle from the outside: the walk from the identity has a tail of zero, so its entry is its start.

## Three hints

<details>
<summary>Hint one</summary>

Write the shuffle first and print the array after each step for four positions. The cycle is visible in three lines.

</details>

<details>
<summary>Hint two</summary>

The answer is not always the number of positions; eight positions return after three shuffles and ten after six.

</details>

<details>
<summary>Hint three</summary>

The loop must test after shuffling, because the starting order is not an answer: the question asks for a non-zero number of operations.

</details>

## The accepted source

The accepted source applies the rule in place of a copy and counts, and the suite checks every even length up to forty by applying the rule again and confirming the return happens exactly at the reported step.
