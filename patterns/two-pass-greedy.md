[Patterns](../README.md) | [Repository root](../README.md)

# Two-Pass Greedy

![Diagram: read once from each side and keep the larger bound](diagrams/two-pass-greedy.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A constraint that looks one way only] --> B[One pass fixes the bounds it can see]
  B[One pass fixes the bounds it can see] --> C[The other side needs its own pass]
  C[The other side needs its own pass] --> D[Keep the larger of the two bounds]
  D[Keep the larger of the two bounds] --> E[Both constraints hold and the total is fewest]
```

</details>

## Central idea and why it works

Some rules compare every element with both of its neighbours, and a single pass can only see one side. Reading once from the left fixes the bound the left neighbour demands and reading once from the right fixes the bound the right neighbour demands; the answer at each element is the larger of the two, because both demands have to be met and neither pass can see the other side.

The result is the fewest, and the argument has two halves. Every valid assignment must meet each bound, since a rising run forces each element to exceed the one before it and a falling run forces the reverse, so the sum of the larger bounds is a lower bound on every valid total. And the larger bound is itself valid, because where a pass raised an element the comparison with that side already holds and taking a larger value keeps it. A valid assignment that meets a lower bound is the fewest.

## Complexity and when to choose it

Two passes and one array of bounds: the elements twice, and one count per element. The second pass can be done in place by raising an element only where it is still too low, which keeps a single array and gives up the printed bounds.

Choose this reading when the rule is local and one-sided on each side, so that each direction can be satisfied independently. It does not survive a rule that reaches past the immediate neighbour, or one where raising an element can break a constraint elsewhere, because then the two passes are no longer independent.

## Template implementation

```java
    /** Reads the ratings from the left and then from the right, and takes the larger bound. */
    public static Run minimum(int[] ratings) {
        int size = ratings.length;
        int[] sweets = new int[size];
        Arrays.fill(sweets, 1);
        int steps = 0;
        for (int at = 1; at < size; at++) {
            steps++;
            if (ratings[at] > ratings[at - 1]) {
                sweets[at] = sweets[at - 1] + 1;
            }
        }
        int total = sweets[size - 1];
        for (int at = size - 2; at >= 0; at--) {
            steps++;
            if (ratings[at] > ratings[at + 1] && sweets[at] <= sweets[at + 1]) {
                sweets[at] = sweets[at + 1] + 1;
            }
            total += sweets[at];
        }
        return new Run(total, steps, sweets);
    }
```

## Pitfalls

- Writing only the left pass, which underpays the last element of every falling run.
- Writing only the right pass, which underpays the first element of every rising run.
- Taking the sum of the two bounds instead of the larger, which counts each element twice.
- Forgetting that equal neighbours carry no constraint, and raising an element because it merely differs.
- Applying the reading to a rule that reaches further than a neighbour, where the two passes stop being independent.

## Where to read next

- [Candy Distribution](../21-greedy-algorithms/notes/10-candy-distribution.md)
- [Why one pass cannot do it](../21-greedy-algorithms/explanations/cdy-left-right.md)
- [Why the larger bound is the fewest](../21-greedy-algorithms/explanations/cdy-bounds.md)
- [Valid Mountain Array](../21-greedy-algorithms/solutions/valid-mountain-array-941.md)
- [Wiggle Subsequence](../21-greedy-algorithms/solutions/wiggle-subsequence-376.md)
- [Maximum Reach Tracking](maximum-reach-tracking.md)
