[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 2127. Maximum Employees to Be Invited to a Meeting

Hard. Each employee has one favorite colleague and will attend only if seated next to them at a round table. The question asks for the largest group that can be seated. Nobody favors themselves, and there are up to a hundred thousand employees.

## The examples

- Two, two, one, two answers three.
- One, two, zero answers three, because all three can sit round the table with their favorites beside them.
- Three, zero, one, four, one answers four.

## The solution

Everyone points at exactly one person, so the array is a functional graph and every walk ends in a cycle. Find every cycle first. A cycle of two can take the longest chain that feeds each of its two members, because a chain can be seated as a line that ends at the pair. A cycle of three or more can only seat its own members, because every seat is already taken by the cycle. The answer is the larger of the best long cycle and the sum of every two cycle with its chains.

![Diagram: Maximum employees](../diagrams/ent-solution-2127.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Everyone points at one favorite"]
 A --> B["Find every cycle"]
 B --> C["Two cycle: add both chains"]
 C --> D["Longer cycle: the cycle alone"]
 D --> E["Largest total wins"]
```

</details>

## What it costs

Each employee is visited a constant number of times while the cycles are found, and each chain is walked once while its depth is computed, so time is linear in the number of employees and space is one array per structure.

## How it relates to the row

The row's walk finds one cycle; this problem needs all of them, and it needs the difference between a two cycle and a longer one. The entry question does not appear directly, which the practice page says: the fit is in the cycle structure, not in the second phase.

## Three hints

<details>
<summary>Hint one</summary>

Draw the graph for two, two, one, two. Two people point at each other and two others point at one of them, which is why the answer is three and not four.

</details>

<details>
<summary>Hint two</summary>

A cycle longer than two cannot take anyone else: every member already sits between two favorites.

</details>

<details>
<summary>Hint three</summary>

For a two cycle, the chains feeding it are seated as two lines that end at the pair, so the total is two plus the longest chain on each side.

</details>

## The accepted source

The accepted source finds the cycles with a walk that remembers where each node was first seen, then measures the chains feeding each two cycle. The suite checks it against an exhaustive search over every subset and every seating order on small inputs, and on the three official examples.
