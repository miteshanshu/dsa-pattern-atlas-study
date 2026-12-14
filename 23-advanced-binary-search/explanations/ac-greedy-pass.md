# The pass itself, step by step

## What the pass has to return

The pass answers one question about one distance: how many cows can be placed so that no two are closer than that distance. It returns a count rather than a yes or no, so the same pass serves the search and the explanation, and the comparison with the number required happens once, in the test that wraps it.

## The three parts

The first part is the start. The pass takes the first stall and counts one cow. Starting anywhere else can only reduce the room left for the cows after it, and starting the count at zero makes every answer one short.

The second part is the walk. For each stall in order, compare it with the stall of the last cow placed, not with the previous stall in the array. If the difference is at least the distance, place a cow there and remember that stall as the last one. Otherwise skip the stall, and keep comparing later stalls with the same last cow.

The third part is the count. When the walk ends, the number of cows placed is the answer, and the test compares it with the number required. A pass that stops early once it has placed enough cows returns the same verdict and is worth doing on a long row.

## The two ends

At a distance of zero every stall clears the bar, so the count is the number of stalls. At a distance larger than the spread between the outermost stalls only the first stall is taken, so the count is one. Those two ends are what makes the search's range meaningful: zero is always feasible when there are enough stalls, and the spread is the largest distance any pair could have.

## What goes wrong

Comparing with the previous stall rather than the last cow gives a count that is too large, and the search then returns a distance no placement can hold. Counting from zero makes every count one short. Resetting the remembered stall only when a cow is placed is correct; resetting it on every stall loses the cow the next comparison depends on. And a pass that assumes the stalls are sorted without sorting them returns a count that depends on the input order, which is the quietest of the four because it works on every example.

![Diagram: the pass, step by step](../diagrams/ac-greedy-pass.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One distance] --> B[Take the first stall, one cow]
    B --> C[Compare each stall with the last cow]
    C --> D{Far enough?}
    D -->|yes| E[Place a cow, remember the stall]
    D -->|no| F[Skip the stall]
    E --> G[Count of cows placed]
    F --> G
```

</details>

## Where to read next

- [Why the greedy pass is exact](ac-proof.md)
- [Aggressive cows](../notes/05-aggressive-cows.md)
- [The practice route](../problem-sets/ac-practice.md)
- [Chapter 23](../README.md)
