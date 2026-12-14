# Practice: two problems that turn on the key

## 2580. Count Ways to Group Overlapping Ranges

Ranges are given as inclusive start and end pairs. Split them into two groups so that every two overlapping ranges are in the same group, and return the number of ways.

The key is the left end. Sorting on the start turns the ranges into chains: a range joins the open chain when its start is not past the open end, and otherwise it starts a new chain. Every chain must sit whole in one group, and the two groups are told apart, so the answer is two to the power of the number of chains. Sorting on the start is what makes one pass enough, because a range that starts later can never reach back into a chain that has already closed.

The official examples are 6 to 10 and 5 to 15, which answer 2; 1 to 3, 10 to 20, 2 to 5 and 4 to 8, which answer 4; and 1 to 3 with 10 to 20, which answer 4. All three are checked in the row's tests against a search over every assignment of ranges to groups.

## 2274. Maximum Consecutive Floors Without Special Floors

A building's floors from bottom to top are rented, some floors are special, and the question is the longest run of floors that are not special.

The key is the floor number. Sorting the special floors turns the rented range into gaps: before the first one, between each neighbouring pair, and after the last, and the answer is the largest gap. It is the same choice as sorting intervals on an endpoint: the order among the special floors is what the answer depends on, not their positions in the input.

The official examples are floors 2 to 9 with special floors 4 and 6, which answer 3, and floors 6 to 8 with every floor special, which answer 0. Both are checked against a marking of every floor.

## Why these two

Both are free, both are Medium, and neither is used anywhere else in the atlas. Between them they show the two keys: one sorts on the left end and counts chains, the other sorts a list of points and measures the gaps between them.

## What the checks add

Each solution is checked against a reading that shares nothing with it, a search over every assignment for the grouping and a marking of every floor for the gaps, and the harness repeats both on random cases.

![Diagram: practice](../diagrams/srt-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort the ranges on the left end] --> B[Count the chains]
    B --> C[Each chain picks a group]
    C --> D[Sort the special floors]
    D --> E[Take the largest gap]
```

</details>
