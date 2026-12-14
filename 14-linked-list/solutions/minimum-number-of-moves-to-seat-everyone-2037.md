[Linked List](../README.md) | [Repository root](../../README.md)

# 2037 Minimum Number of Moves to Seat Everyone

## What the problem asks

Two arrays of positions are given, one of seats and one of students, both of length n, and every student has to end on a different seat. A move changes one student's position by one, and the answer is the smallest total number of moves. The official statement is at https://leetcode.com/problems/minimum-number-of-moves-to-seat-everyone/ and the method name minMovesToSeat is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The seats and the students are given in no particular order, and the order they arrive in has nothing to do with the answer.

</details>

<details>
<summary>Hint two</summary>

Sort both arrays. Once both are in order, the smallest student belongs on the smallest seat: any other pairing crosses and costs at least as much.

</details>

<details>
<summary>Hint three</summary>

With both arrays sorted, one walk adds the distance between each seat and the student paired with it.

</details>

## The solution

Both arrays are copied and sorted, then one loop adds the absolute difference between the seat and the student at each position. The copies are made so the caller's arrays are not changed, which the statement does not require but keeps the method honest.

The proof of the pairing is an exchange argument: if two students are paired the other way round, swapping them cannot increase the total, so the sorted pairing is optimal.

![Diagram: Sort both, pair by position, add the distances](../diagrams/sl-solution-2037.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the seats"]
 A --> B["Sort the students"]
 B --> C["Pair by position"]
 C --> D["Add the distances"]
```

</details>

## Cost

Two sorts of n items, so n log n comparisons, then one walk of n pairs. The extra memory is two copies of the input.

## What it teaches the row

This is the merge's comparison walk on two sorted sequences, without the relinking. The merge takes the smaller front at each step for the same reason this problem pairs the smallest with the smallest: two sequences in order are compared from their fronts and never from their middles.
