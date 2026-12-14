[Patterns](../README.md) | [Repository root](../README.md)

# Local Optimal Choice

![Diagram: take the best move now](diagrams/local-optimal-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Define the move the rule makes] --> B[Keep the smallest state it needs]
  B[Keep the smallest state it needs] --> C[Take the move and never look back]
  C[Take the move and never look back] --> D[Prove it or find a counterexample]
```

</details>

## Central idea and why it works

A greedy reading is a loop with a rule, a test and a state. The rule names one move from the current state, the test says whether the move is allowed, and the state is what the move changes. Because nothing else is kept, the reading costs one pass and cannot reconsider, which is why it is the cheapest reading a problem can have and why it is only right when the rule is safe.

The rule is a claim about the whole answer. "Take the largest coin" claims some best answer uses the largest coin, and that claim is either argued or refuted. An argument shows the claim holds for every input; a single small counterexample shows it does not. Both are cheap, and skipping both is how a greedy reading becomes a guess.

## Complexity and when to choose it

The loop costs one step per item, plus the sort that puts the items in the order the rule needs, so the work is the items times the logarithm of the items when a sort is needed and the items alone when the order is given. Choose this reading when the rule has an argument, when the state is small enough to carry in a few numbers, and when a single pass matters. When no argument holds, a search over the same small inputs is the honest reading, and running the two side by side is how a rule is checked.

## Template implementation

```java
        int[] order = coins.clone();
        Arrays.sort(order);
        int used = 0;
        int steps = 0;
        int left = amount;
        for (int i = order.length - 1; i >= 0; i--) {
            steps++;
            int take = left / order[i];
            used += take;
            left -= take * order[i];
        }
```

## Pitfalls

- Believing the rule because it works on the examples, without a counterexample search or an argument.
- Sorting by the wrong key, which turns a safe rule into a wrong one.
- Keeping more state than the rule needs, which turns the loop back into a search.
- Taking the largest of something when the smallest is what leaves room for the rest.
- Comparing two greedy answers instead of comparing with the best possible answer.
- Forgetting that a local choice can block a later one, which is what the coin counterexample shows.

## Where to read next

- [Exchange Argument](exchange-argument.md) is the proof that makes a local choice safe.
- [Max Heap + Greedy](max-heap-greedy-refill.md) is the same loop with a heap deciding the move.
- [The row that writes this guide](../21-greedy-algorithms/notes/01-greedy-fundamentals.md)
