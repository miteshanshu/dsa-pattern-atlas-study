# Practice: two problems where the candidate set changes

## 1792. Maximum Average Pass Ratio

There are classes, each with a number of passing students out of a total, and a number of extra students who are certain to pass. Assign every extra student so the average of the pass ratios is as large as possible.

This is the row's rule with a key that moves. The gain of adding a student to a class of p out of t is (p+1)/(t+1) minus p/t, which is (t-p) divided by t times (t+1), and it shrinks as the class grows. So the best candidate changes after every placement, and the class has to go back into the heap with its new gain rather than staying where it was.

The official examples: classes 1 of 2, 3 of 5 and 2 of 2 with 2 extra students gives 0.78333, and classes 2 of 4, 3 of 9, 4 of 5 and 2 of 10 with 4 extra students gives 0.53485. Both are checked in the row's tests, and the second is compared with a search over every distribution of the four students.

## 1845. Seat Reservation Manager

A manager holds seats numbered 1 to n. A reservation returns the smallest free seat and takes it, and a release puts a seat back.

Here the candidates come and go. The free seats sit in a min-heap, so a reservation is a pop and a release is a push, and the smallest free seat is at the top without any searching. The official example is five seats with the operations reserve, reserve, release 2, reserve, reserve, reserve, reserve and release 5, which returns 1, 2, 2, 3, 4, 5 in that order.

## Why these two

Both are free problems, both are Medium, and neither is used anywhere else in the atlas. Between them they cover the two ways the candidate set can change beyond the row's own growing-budget case: a key that shrinks after every pick, and a member that leaves and comes back.

The obvious heap problem for this chapter, 1167 Minimum Cost to Connect Sticks, is subscription-only, so it cannot be the practice. 484 Find Permutation is subscription-only as well. 630, 767 and 1642 are all free but already used by earlier rows.

## What the checks add

Both solutions are checked against second readings rather than against themselves: a search over every distribution of the extra students for the pass ratio, and a scan for the smallest free seat. The independent harness repeats both on random cases.

![Diagram: practice](../diagrams/sbc-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One rule: take the best candidate]
    B[The gain shrinks after each pick]
    C[Or a member leaves and comes back]
    D[The heap handles both]
    A --> B
    B --> C
    C --> D
```

</details>
