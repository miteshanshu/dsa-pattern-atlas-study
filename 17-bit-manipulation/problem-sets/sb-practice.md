[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: masks over sticks and over skills

Two problems, one Medium and one Hard, both free, neither used earlier in this repository.

## 473. Matchsticks to Square

[Solution](../solutions/matchsticks-to-square-473.md)

Every stick must be used once, so the answer is whether the sticks can be split into four equal sides. The search places each stick on one of four sides and backtracks, and the mask of used sticks is what names the state. The official examples answer true and false.

## 1125. Smallest Sufficient Team

[Solution](../solutions/smallest-sufficient-team-1125.md)

Each person is a mask of the skills they hold, and the answer is the smallest set of people whose masks cover every required skill. The table is indexed by the covered mask, which is the row's own mask used as a state. The official examples answer `[0,2]` and `[1,2]`.

## How to work them

- For 473, say why the total must divide by four before any search begins.
- For 1125, write the skill mask of two people and the mask of their team.
- Then read both solutions and say which mask each one stores as its state.

![Diagram: the practice route](../diagrams/sb-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Practice route] --> B[473 Matchsticks to Square]
  B --> C[1125 Smallest Sufficient Team]
  C --> D[Both walk masks]
```

</details>
