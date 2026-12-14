[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The exchange argument

## Swap and compare

An exchange argument shows a greedy rule is safe by taking any answer that disagrees with the rule, swapping the disagreement for the greedy choice, and showing the swap never makes the answer worse. If every disagreeing answer can be swapped without loss, some best answer uses the greedy choice, and the reading can take it.

The argument has three parts: name the choice the rule makes, name the part of an arbitrary answer that conflicts with it, and show the swap is allowed and does not cost anything. All three have to hold; a rule that fails the third part fails on a counterexample.

## What the parts look like

| Part | What it says | Where it fails |
| --- | --- | --- |
| the choice | the move the rule makes | the rule is unclear |
| the conflict | the part of an answer that differs | no answer differs |
| the swap | the exchange keeps the answer valid | the swap breaks a limit |
| the cost | the total does not get worse | a counterexample exists |

## The worked case

For the interview costs, the rule is to send the person with the largest gain from the first city there, which is the same as sorting by the difference between the two cities' costs and taking the first half. Take any plan that sends two people to the cities the other way round. Swapping them keeps exactly one person in each city, so the plan is still valid, and the change in the total is the difference of the two differences, which the sorted order says is not negative. So the sorted plan is never worse, which is the whole argument.

The coin system 1, 3, 4 fails the same test: swapping the 4 for two 3s changes the count of coins, so there is no swap of one coin for one coin that keeps the answer valid, and the counterexample is what remains.

## The lesson run by hand

The four interview pairs 10 and 20, 30 and 200, 400 and 50, 30 and 20 have differences of -10, -170, 350 and 10. Sorted, the first two go to the first city and the last two to the second, which costs 10, 30, 50 and 20, and the total is 110. The second lesson case costs 1859 the same way.

![Diagram: name the choice, swap, and compare](../diagrams/gfd-exchange.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Name the move the rule makes] --> B[Take an answer that differs]
  B[Take an answer that differs] --> C[Swap in the rule's move]
  C[Swap in the rule's move] --> D[Show the swap costs nothing]
  D[Show the swap costs nothing] --> E[Some best answer uses the rule]
```

</details>

## Where to read next

- [The local choice and where it fails](gfd-local.md)
- [Greedy or a search](../comparisons/gfd-forms.md)
- [The row that teaches the reading](../notes/01-greedy-fundamentals.md)
