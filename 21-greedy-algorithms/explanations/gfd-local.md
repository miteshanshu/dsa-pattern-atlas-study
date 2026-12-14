[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The local choice and where it fails

## One decision, repeated

A greedy reading is a loop with three parts: a rule that picks one move, a test that the move is allowed, and a state that the move changes. The coin loop picks the largest coin, tests that it still fits, and reduces the amount. Nothing else is remembered, which is why the reading is cheap and why it can be wrong.

The rule is a claim about the whole answer, not about the next move. Saying "take the largest coin" claims that some best answer uses the largest coin, and that claim has to be argued or refuted.

## What a step looks like

| Moment | What happens | Cost |
| --- | --- | --- |
| a coin is chosen | the largest still in the system | one look |
| the count is taken | how many fit in what is left | one division |
| the amount falls | the coins taken come off it | one subtraction |

## The counterexample

The system 1, 3, 4 makes 6 in three coins by the rule: the 4 is taken, then two 1s. The best answer is two coins, 3 and 3. The rule is not slow or unlucky here, it is wrong, and the reason is that taking the 4 first removes the chance to use two 3s.

One tiny input is enough to refute a rule, and the honest way to test a rule is to run it beside a search on small inputs and look for the first disagreement. The row's own search is that check, and it is what turns the canonical system from a belief into a fact.

## The lesson run by hand

The canonical system 1, 5, 10, 25 makes 63 by taking two 25s, one 10 and three 1s, which is 6 coins, and the search agrees. The system 1, 3, 4 makes 6 by taking a 4 and two 1s, which is 3 coins, and the search says 2. Same rule, same code, different system, and only the search can tell you which one you are in.

![Diagram: the rule is a claim about the whole answer](../diagrams/gfd-local.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A rule picks the largest coin] --> B[The state is the amount left]
  B[The state is the amount left] --> C[Nothing is remembered]
  C[Nothing is remembered] --> D[A tiny counterexample refutes the rule]
```

</details>

## Where to read next

- [The exchange argument](gfd-exchange.md)
- [Greedy or a search](../comparisons/gfd-forms.md)
- [The row that teaches the reading](../notes/01-greedy-fundamentals.md)
