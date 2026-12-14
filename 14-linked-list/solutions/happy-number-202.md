[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 202. Happy Number

Easy. Starting from a positive integer, replace it by the sum of the squares of its digits and repeat. The process either reaches one or loops forever in a cycle that does not contain one. Answer whether it reaches one. The input is at least one and at most the largest value an int can hold.

## The examples

- Nineteen is happy: eighty two, then sixty eight, then one hundred, then one.
- Two is not happy: it enters a loop that never reaches one.

## The solution

Two references walk the same successor. One applies the square sum once per round and the other twice, so the fast one closes on the slow one the way a hare closes on a tortoise. When they meet, the meeting value decides the answer: one means the walk found the fixed point, and anything else means the walk is inside a loop that never touches one.

![Diagram: Happy number](../diagrams/cyc-solution-202.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at n"]
 A --> B["Slow: one square sum"]
 B --> C["Fast: two square sums"]
 C --> D["Meet on the same number"]
 D --> E["One means happy"]
```

</details>

## What it costs

Each round applies at most three square sums, and each square sum reads the digits of a number below two to the thirty first. The walk cannot run long: the square sum of a ten digit number is at most eight hundred and ten, so after the first step every value is below one thousand and the set of reachable values is small and fixed. Time is constant in the input's size and space is two integers.

## How it relates to the row

This is the row's walk with a number as the successor instead of a node. It is worth noticing what the row's contract assumed and what survives: reference equality becomes value equality, and the guarantee that the walk is finite comes from the shrinking range of the square sum rather than from the chain's length.

## Three hints

<details>
<summary>Hint one</summary>

Write the square sum first and test it on a few numbers by hand. The walk is only as good as that one step.

</details>

<details>
<summary>Hint two</summary>

The naive answer keeps a set of values seen so far. It is correct and it costs memory that grows with the walk. The row's answer keeps two integers instead.

</details>

<details>
<summary>Hint three</summary>

The loop must test before it decides: if the first value is one, the answer is yes without a single step, and the do-while form handles that case because the first round leaves both references on one.

</details>

## The accepted source

The page's source is the same class the suite compiles and the harness checks. Its method is the one shown above, with the square sum kept as a private helper so that the public shape matches the judge's expected signature.
