# When the greedy walk is exact

The walk takes the largest coin that fits and never looks back. On some systems that is the fewest coins; on others it is not, and the difference is a property of the system rather than of the amount.

## The property

The walk is exact when every coin is at least twice the next smaller coin, which holds for 1, 5, 10 and 25 and for 1, 2, 5, 10 and 20 but not for 1, 3 and 4. When it holds, taking a larger coin can never be replaced by two or more smaller ones at no extra cost, because two of the next coin down are still no more than the coin above.

That is enough to make the walk's first choice safe, and the argument repeats on what is left, so the walk is exact on the whole system.

## What happens without it

With 1, 3 and 4 the property fails at 4 against 3: three is not at least twice one, and 4 is less than two threes. So a 4 can be worse than two 3s, which is exactly the counterexample at 6, and again at 10 where the walk takes 4, 4, 1 and 1 for four coins and the table finds 4, 3 and 3 for three.

## How the row checks it

The row does not assume the property. It runs the walk and the table on a thousand random amounts of the money system and prints how many agree, and it runs both on 1, 3 and 4 where they disagree. The test suite asserts both: agreement on the money system, disagreement on the odd one.

![Diagram: when the walk is exact](../diagrams/mnc-greedy-when.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A coin at least twice the next one down"] --> B["A larger coin is never worse than two smaller"]
 B --> C["The walk's first choice is safe"]
 C --> D["The argument repeats on the rest"]
 D --> E["The walk is exact on that system"]
```

</details>

[Editable diagram](../diagrams/mnc-greedy-when.mmd).

## The honest reading

The property is a sufficient condition, not the definition of every system the walk gets right, and the row does not claim otherwise. What it claims is narrower and checkable: where the walk and the table agree on every amount the row tests, the walk is the cheaper reading, and where they disagree the table is the answer.

## Where to read next

- [Why 1, 3 and 4 breaks it](mnc-counterexample.md)
- [The three readings](../comparisons/mnc-forms.md)
- [The row](../notes/12-minimum-coins.md)
