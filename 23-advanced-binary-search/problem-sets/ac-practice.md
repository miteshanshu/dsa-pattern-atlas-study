# The practice route

![Diagram: the two practice routes](../diagrams/ac-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1552 spreads balls over baskets"] --> B["The count only rises"]
 B --> C["2517 spreads a basket over prices"]
 C --> D["The count only rises"]
 D --> E["Both answers are the largest passing gap"]
```

</details>

## 1552. Magnetic Force Between Two Balls

A row of baskets at given positions and a number of balls. Place every ball in a basket so that the smallest distance between any two balls is as large as possible, and return that distance. A force of the candidate distance is achievable when the pass places every ball in the first basket that clears the distance from the previous ball, and the count only rises as the distance falls, so the largest achievable force is a search over distances from zero to the spread between the outermost baskets. The official examples answer three and 999999999, and the second one is the case where the two outermost baskets are almost the whole range apart.

## 2517. Maximum Tastiness of Candy Basket

A list of candy prices and the size of a basket. The tastiness of a basket is the smallest difference between two of its prices, and the question asks for the largest tastiness any basket of that size can have. A tastiness of the candidate gap is achievable when the prices can be chosen so that no two are closer than the gap, which is the same pass on the sorted prices. The official examples answer eight, two and zero, and the last one is the case where every price is equal, which is why the search has to include zero.

## Why these two

The first problem is the row's own problem with a different story: baskets instead of stalls, balls instead of cows, and the same pass. It shows that the technique transfers without change when only the words change. The second problem keeps the pass but changes what the answer means, because its distance is between chosen prices rather than between chosen positions, and it allows equal values, so its answer can be zero. Between them the two picks show the range of the reading: one is the same problem renamed, and one is the same pass with a zero at the bottom of the range that has to be taken seriously.

## Where to read next

- [1552. Magnetic Force Between Two Balls](../solutions/magnetic-force-between-two-balls-1552.md)
- [2517. Maximum Tastiness of Candy Basket](../solutions/maximum-tastiness-of-candy-basket-2517.md)
- [The ledger of cases](../worked-examples/ac-ledger.md)
- [Maximise the smallest gap between chosen items](../../patterns/maximise-minimum-gap.md)
- [Chapter 23](../README.md)
