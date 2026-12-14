# Aggressive Cows

## The idea

A row of stalls stands at fixed positions, and a fixed number of cows has to be placed one to a stall so that no two cows are closer than some distance. The question asks for the largest distance that can still be guaranteed. Nothing is placed to find that distance; the placing is the test, and the distance is searched.

The search runs over distances, from zero to the spread between the first and last stall. Zero is a real candidate rather than a degenerate one, because the row's own class takes whatever positions it is given and a repeated position leaves zero as the only possible answer, and the spread is the largest distance any pair could have. Between those two ends the test only ever gets harder: a distance that can be guaranteed can still be guaranteed when it is made smaller, so the feasible distances form a prefix and the answer is the largest of them.

## Why the placing is greedy

The test places the first cow in the first stall, then each next cow in the first stall that is at least the distance beyond the cow before it. That is exact rather than a guess, because moving any cow to an earlier stall only makes room for the cows after it. Any arrangement that works can be rewritten into this one from the left without losing a cow, so if the greedy pass cannot place them all, no arrangement can.

The demo places three cows in the stalls one, two, four, eight, nine and then four cows in the same row. Three cows get a distance of three, and four cows get a distance of one, which is the smallest distance that still separates them.

## The two ends of the range

The floor is zero, because a distance of zero asks only that every stall can hold a cow, which is true whenever there are at least as many stalls as cows. The ceiling is the spread between the outermost stalls, which two cows can always take. The count the pass returns is also the row's cheapest check on the search: at the distance the search returns the pass places at least the number of cows required, and one step beyond it places fewer.

## The lesson

The stalls one, two, four, eight, nine with three cows answer three, and with four cows answer one. The pass at a distance of three places exactly three cows, which the demo prints. The same pass answers both practice problems: the baskets one, two, three, four, seven with three balls answer a force of three, the baskets five, four, three, two, one and a thousand million with two balls answer 999999999, and the candy prices thirteen, five, one, eight, twenty one, two with a basket of three answer a tastiness of eight, then two, then zero.

## What it costs

The sort costs the number of stalls times its logarithm and the pass costs one scan, so the answer costs the sort plus the number of stalls times the logarithm of the spread. The row sorts a copy, because the caller's array should come back unchanged, and the search itself holds two numbers. The distances are compared as longs, since a spread near a thousand million is still inside an int but the arithmetic around it is safer wide.

![Diagram: aggressive cows](../diagrams/05-aggressive-cows.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Stalls, cows to place] --> B[Sort the stalls]
    B --> C[Floor: distance zero]
    C --> D[Ceiling: the spread]
    D --> E[Test the middle distance]
    E --> F[Greedy pass counts cows]
    F --> G{All cows placed?}
    G -->|yes| H[Keep it, search above]
    G -->|no| I[Search below]
    H --> J[Largest distance that works]
    I --> J
```

</details>

## Where to read next

- [Why the greedy pass is exact](../explanations/ac-proof.md)
- [The pass itself, step by step](../explanations/ac-greedy-pass.md)
- [The two readings of one boundary](../comparisons/ac-forms.md)
- [The ledger of cases](../worked-examples/ac-ledger.md)
- [The practice route](../problem-sets/ac-practice.md)
- [Maximise the smallest gap between chosen items](../../patterns/maximise-minimum-gap.md)
- [Chapter 23](../README.md)
