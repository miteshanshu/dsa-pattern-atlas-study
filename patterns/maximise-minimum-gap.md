# Maximise the smallest gap between chosen items

## Central idea and why it works

Some questions ask for the largest separation that can still be guaranteed: the widest spacing that still fits a herd into a row of stalls, the strongest magnetic force that still fits a set of balls into baskets, the greatest tastiness a basket of candies can have when its tastiness is the closest pair inside it. In each case the answer is a distance, the candidates form a range from zero to the spread of the positions, and the question comes with a test that answers yes or no about one distance: can the required number of items be chosen so that no two are closer than this?

The test is a greedy pass over the sorted positions. Take the first position, then take the first position that is at least the candidate distance beyond the last one taken, and continue. That pass is exact, and the argument is an exchange: any selection of the required size can be rewritten to start at the first position without losing a member, because moving a chosen item earlier only makes it easier for the next item to clear the distance, never harder. Applying that substitution left to right turns any valid selection into the greedy one, so the greedy pass finds a selection whenever one exists.

The search over distances is the same halving walk as every other row in this chapter, but it is read from the maximum side. A distance that works still works when it is made smaller, so the feasible distances form a prefix of the range, and the answer is the largest feasible distance. The range starts at zero, which is always feasible when the items may repeat a position and is the only sensible floor, and ends at the spread between the outermost positions, which fits two items and is the largest distance any pair could have.

## Recognition clues and preconditions

The statement asks to maximise a minimum, or to make the closest pair as far apart as possible, and it names how many items must be chosen. The positions are given unsorted, so the first step is a sort; the greedy pass has no meaning until the positions are in order. The number of items is at least two, since a single item has no pair and the distance would be unbounded.

The technique does not apply when the items are chosen with a different structure, such as a fixed number of groups or a constraint on the sum, and it does not apply when the distance is not measured between chosen neighbours on a line. When the answer is a capacity rather than a spacing, the same walk is read from the minimum side instead, and the test is a packing rather than a spread.

## The greedy pass

The pass has three parts. It starts at the first position, because the earliest position is always at least as good a start as any later one. It compares each position with the last one taken, not with the previous position in the array, because the distance that matters is between chosen items. And it returns a count, which the test compares with the number required, so the same pass answers every candidate distance without being rewritten.

Two counts are worth keeping in mind. With a distance of zero every position is taken, so the count is the number of positions. With a distance larger than the spread only the first position is taken, so the count is one. Those two ends are the search's own sanity check.

## Complexity and when to choose it

The sort costs the number of positions times its logarithm, and the pass costs a linear scan, so the whole answer costs the sort plus the number of positions times the logarithm of the spread. Memory is the copy made for the sort. That is fast enough for a hundred thousand positions and a spread of a thousand million.

Choose it when the answer is a spacing between chosen items on a line and a single pass can decide whether a spacing works. When the positions are already sorted, skip the sort and the cost is only the search.

## Template implementation

```java
    public static int placed(int[] stalls, long gap) {
        if (stalls.length == 0) {
            return 0;
        }
        int count = 1;
        long last = stalls[0];
        for (int i = 1; i < stalls.length; i++) {
            if (stalls[i] - last >= gap) {
                count++;
                last = stalls[i];
            }
        }
        return count;
    }
```

## Pitfalls

Comparing each position with the previous position in the array instead of the last one taken gives a count that is too large, and the search then returns a distance that no selection can hold. Forgetting that the first position is taken for free makes every count one short. Reading the search from the minimum side returns the smallest feasible distance, which is zero on any input that allows a repeated position, and that is the wrong end of the boundary for this technique. And a distance of zero is a real candidate rather than a degenerate one, because prices and positions may repeat; a search that starts at one silently answers one when the true answer is zero.

![Diagram: maximise the smallest gap between chosen items](diagrams/maximise-minimum-gap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Sorted positions, items to choose] --> B[Take the first position]
    B --> C[Walk the rest in order]
    C --> D[Take the first that clears the gap]
    D --> E{Enough items taken?}
    E -->|yes| F[Gap is feasible]
    E -->|no| G[Gap is too large]
```

</details>

## Where to read next

- [Aggressive cows](../23-advanced-binary-search/notes/05-aggressive-cows.md)
- [Why the greedy pass is exact](../23-advanced-binary-search/explanations/ac-proof.md)
- [Search the false-to-true transition](lower-bound-first-true-partition.md)
- [Chapter 23](../23-advanced-binary-search/README.md)
