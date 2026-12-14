# 2517. Maximum Tastiness of Candy Basket

![Diagram: the largest tastiness a basket can have](../diagrams/ac-solution-2517.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A candidate tastiness"] --> B["Sort the prices"]
 B --> C["Take a candy, then the first that clears the gap"]
 C --> D["Count the candies chosen"]
 D --> E["Largest tastiness that reaches the basket size"]
```

</details>

## The statement

A list of candy prices and the size of a basket. A basket holds distinct candies, and its tastiness is the smallest absolute difference between two prices inside it. Return the largest tastiness any basket of that size can have.

## Hints

The tastiness of a basket is a minimum over its pairs, so fixing a target tastiness turns the question into whether the basket can be filled without any two prices closer than the target. On sorted prices that is a pass: take the first price, then the first price that clears the target from the one taken. The count only rises as the target falls, so the largest target whose pass reaches the basket size is the answer.

## The solution

Sort the prices. For a candidate gap, walk the sorted prices and take a candy whenever its price is at least the gap beyond the last candy taken, counting as it goes. The count is the largest basket whose every pair is at least the gap apart, by the exchange argument: choosing an earlier candy never makes the next one harder to choose.

The search runs from zero to the spread between the cheapest and the dearest candy, and keeps the largest gap whose count reaches the basket size. Zero is a real candidate here, because prices may repeat and a basket of equal prices has a tastiness of zero. The demo answers eight for the prices thirteen, five, one, eight, twenty one, two with a basket of three, then two for the prices one, three, one with a basket of two, then zero for four equal prices with a basket of two.

## What it costs

The sort costs the number of prices times its logarithm and each test costs a scan, so the whole answer costs the sort plus the number of prices times the logarithm of the spread. The prices are copied before sorting, so the caller's array comes back unchanged.

## Why the answer can be zero

The statement asks for the smallest absolute difference inside the basket, and two candies with the same price differ by zero. When every price is equal, every basket of two has tastiness zero, and a search whose range started at one would answer one. That is the case the row's ledger records, and it is why the floor of the range is zero rather than one.

## Where to read next

- [1552. Magnetic Force Between Two Balls](magnetic-force-between-two-balls-1552.md)
- [The practice route](../problem-sets/ac-practice.md)
- [Maximise the smallest gap between chosen items](../../patterns/maximise-minimum-gap.md)
- [Chapter 23](../README.md)
