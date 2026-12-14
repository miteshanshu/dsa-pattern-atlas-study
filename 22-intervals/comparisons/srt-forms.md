# The two keys side by side

## One technique, two questions

| Key | Question it answers |
| --- | --- |
| Right end | How many intervals fit |
| Left end | What is covered, and which pairs touch |

The two keys are the same technique read from opposite ends. The right end is the key for fitting, because the interval that ends first leaves the most room. The left end is the key for coverage, because a covering interval never starts later than the interval it covers.

## What decides the choice

The question decides it, not the data. A problem that asks how many intervals can be kept, removed or scheduled asks for the right end. A problem that asks how much is covered, how many chains there are, or which intervals sit inside another asks for the left end.

When a problem asks both, it is usually two passes or a merge, and the merge is the left end followed by a sweep that carries the largest right end.

## Ties

Equal keys are broken on the other end, which is what the row's sorted copies do: equal starts are ordered by end, and equal ends by start. The tie rule changes the order of the copies but not any of the answers in this row, and the tests check it explicitly so a later row cannot change it by accident.

## What the row checks

The sorted copies are verified monotone on their own key, the fitting count is compared with a subset search, and the touching count is compared with the lesson cases. The harness repeats all three on random collections.

![Diagram: the two keys side by side](../diagrams/srt-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One technique: sort the intervals] --> B[Right end for how many fit]
    B --> C[Left end for what is covered]
    C --> D[The question picks the key]
```

</details>
