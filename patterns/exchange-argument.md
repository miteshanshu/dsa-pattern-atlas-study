[Patterns](../README.md) | [Repository root](../README.md)

# Exchange Argument

![Diagram: swap and compare](diagrams/exchange-argument.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Name the move the rule makes] --> B[Take any answer that differs]
  B[Take any answer that differs] --> C[Swap in the rule's move]
  C[Swap in the rule's move] --> D[Show the swap is allowed and free]
  D[Show the swap is allowed and free] --> E[Some best answer uses the rule]
```

</details>

## Central idea and why it works

An exchange argument proves a greedy rule safe by taking any answer that disagrees with the rule and swapping the disagreement for the rule's move. If the swap keeps the answer valid and never makes it worse, then some best answer uses the rule's move, so the reading can take it and repeat.

The argument has four parts and every one has to hold: the move the rule makes, the part of an arbitrary answer that conflicts with it, the swap that puts the rule's move in and the other move out, and the comparison that says the total does not rise. A rule that fails the swap or the comparison fails on a counterexample, and the coin system 1, 3, 4 is that failure for the largest-coin rule.

## Complexity and when to choose it

The argument is a proof, not a reading, so its cost is the cost of the reading it justifies: a sort and a pass, or a single pass. Reach for it whenever a greedy rule has to be trusted, and reach for a counterexample search when the argument cannot be completed. The two are complementary: the argument says why the rule is safe, and the search says where it is not.

## Template implementation

```java
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(costs[one][0] - costs[one][1],
                costs[other][0] - costs[other][1]));
        int total = 0;
        for (int place = 0; place < n; place++) {
            total += place < n / 2 ? costs[order[place]][0] : costs[order[place]][1];
        }
```

## Pitfalls

- Claiming a swap is free without comparing the totals.
- Swapping two moves that do not fit the same slot, so the answer stops being valid.
- Proving the rule for one case instead of for an arbitrary answer that disagrees.
- Sorting by a key that is not the difference the argument turns on.
- Forgetting the tie: equal keys need any order, and the argument has to allow it.

## Where to read next

- [Local Optimal Choice](local-optimal-choice.md) is the loop this argument protects.
- [Interval Scheduling by Earliest Finish](min-heap-interval-sorting.md) rests on the same swap argument.
- [The row that writes this guide](../21-greedy-algorithms/notes/01-greedy-fundamentals.md)
