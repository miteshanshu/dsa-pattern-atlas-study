# Why the cut is forced

## The rule

If a part contains a character, it has to contain every occurrence of that character, because a character may not appear in two parts. So the smallest possible part that starts at a position ends at the furthest last index of any character inside it.

That makes the greedy cut not merely safe but the only one. There is no choice to make: the earliest legal cut is the furthest last index reached so far, and taking it leaves the longest possible suffix for the rest of the string.

## What a later cut would cost

Cutting later than the furthest last index would put two parts where one would do, and the parts would be smaller in number, which is the opposite of what the question asks. Cutting earlier is not allowed at all, because a character would then appear again in a later part.

The lesson shows the stretch: in abac the first a returns at index 2, so the part cannot end before it, and the c that follows is not part of it.

## Why a running maximum is enough

The scan never has to look back. The furthest last index only grows, and a part ends exactly when the index being read equals it. That is why the second pass needs no stack and no nested loop, only one integer.

The same argument is what the closure reading spells out: it starts from one character's last index and extends for whatever it swallows, and the result is the same integer reached by a different route.

## The empty and single cases

An empty string has no parts, and a one-letter string has one part of one. Both fall out of the same loop without a special case, which is a good sign that the rule is stated at the right level.

![Diagram: why the cut is forced](../diagrams/plb-last-occurrence.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[A part holds every occurrence] --> B[So it must reach the furthest last index]
    B --> C[Cutting earlier is illegal]
    C --> D[Cutting later only merges parts]
    D --> E[The earliest legal cut is the answer]
```

</details>
