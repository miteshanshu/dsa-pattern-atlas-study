[Linked List](../README.md) | [Repository root](../../README.md)

# The practice route

## Two problems, one cycle question

Both problems on this page are about cycles in a walk that is already given: one asks when a repeated shuffle returns to where it started, the other asks how large a group can be seated when everyone points at one person.

![Diagram: The practice route](../diagrams/ent-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1806: the walk returns to start"]
 A --> B["2127: cycles decide the table"]
 B --> C["Both checked against brute force"]
 C --> D["Both keep their input"]
```

</details>

## Medium: 1806, Minimum Number of Operations to Reinitialize a Permutation

An even number of positions is shuffled by one fixed rule, and the question asks how many shuffles return the array to its starting order. The input is an even number between two and a thousand, and the official examples are two, four and six, which answer one, two and four.

The row's idea applies in its first form: the shuffle is a fixed successor, so repeating it walks a cycle, and the answer is the first time the walk returns to its start. The demo prints the answers for two, four, six, eight and ten, which are one, two, four, three and six, and the harness checks every even length up to two hundred by applying the shuffle again and confirming that it returns exactly at the reported step and not before.

## Hard: 2127, Maximum Employees to Be Invited to a Meeting

Each employee has one favorite person and will attend only if seated next to them. The question asks for the largest group that can be seated round a table. The official examples are two, two, one, two, which answers three; one, two, zero, which answers three; and three, zero, one, four, one, which answers four.

This is the row's cycle question on a functional graph. Every employee points at exactly one person, so every walk ends in a cycle. A cycle of two can take the longest chain feeding each of its two members, because a chain can be seated as a line ending at the pair. A longer cycle can only seat its own members, because there is no room for a chain. The answer is the larger of the two totals. The harness checks it against an exhaustive search over every subset and every seating order on small inputs.

## Why there is no third problem

The problems whose answer is literally the cycle's entry point are already used: 141 and 142 are used by both repositories, 287 and 457 by the Atlas. Rather than reuse one, this page carries the two problems above and says plainly that they exercise the same cycle structure rather than the entry call itself.

## What each page checks

Each solution page states its method and its complexity. Both are checked against an independent reference on random inputs: the shuffle against a direct application of the rule, and the meeting against an exhaustive seating search.
