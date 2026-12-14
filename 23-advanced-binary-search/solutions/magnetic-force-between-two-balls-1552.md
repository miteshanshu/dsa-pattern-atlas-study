# 1552. Magnetic Force Between Two Balls

![Diagram: the largest force the baskets can hold](../diagrams/ac-solution-1552.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A candidate force"] --> B["Sort the baskets"]
 B --> C["Place a ball, then the first basket that clears it"]
 C --> D["Count the balls placed"]
 D --> E["Largest force that places them all"]
```

</details>

## The statement

A list of basket positions and a number of balls. Every ball goes into a basket, and the force between two balls is the distance between their baskets. Return the largest force that can be guaranteed, meaning the largest value such that every pair of balls is at least that far apart.

## Hints

Fix a force and ask how many balls the baskets can hold with every pair at least that far apart. Placing each ball in the first basket that clears the force from the previous ball is the arrangement that leaves the most room, so the count it produces is the most any arrangement can hold. That count only rises as the force falls, so the largest force that still holds every ball is a search over forces.

## The solution

Sort the basket positions. For a candidate force, take the first basket, then walk the rest and take the first basket at least the force beyond the last one taken, counting as it goes. The count is the largest number of balls the baskets can hold at that force, by the same exchange argument as the row's own problem: moving a ball to an earlier basket never makes the next one harder to place.

The search runs from zero to the distance between the outermost baskets. Zero is always achievable, and the spread is the largest distance any pair could have. It keeps the largest force whose count reaches the number of balls, so it reads the maximum side of the boundary. The demo answers three for the baskets one, two, three, four, seven with three balls, and 999999999 for the baskets five, four, three, two, one and a thousand million with two balls.

## What it costs

The sort costs the number of baskets times its logarithm and each test costs a scan, so the whole answer costs the sort plus the number of baskets times the logarithm of the spread. The positions are copied before sorting so the caller's array is untouched.

## Why the search includes zero

The basket positions are distinct in this statement, so the true force is at least one and a search starting at one would pass every example. Starting at zero anyway costs one extra halving and keeps the loop honest: the range covers every value the answer could take rather than the values the examples happen to use, and the same code then serves a problem whose values may repeat, which is exactly what the second practice problem of this row is.

## Where to read next

- [The practice route](../problem-sets/ac-practice.md)
- [2517. Maximum Tastiness of Candy Basket](maximum-tastiness-of-candy-basket-2517.md)
- [Maximise the smallest gap between chosen items](../../patterns/maximise-minimum-gap.md)
- [Chapter 23](../README.md)
