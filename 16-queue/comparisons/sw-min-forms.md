[Queue](../README.md) | [Repository root](../../README.md)

# Two Ways to Find Every Minimum

## A scan of every window

- For each window, look at all of its values and keep the smallest.
- No extra structure and no invariant to maintain, so the code is short.
- Each window costs the width, so the sweep costs the width times the number of windows.
- The answer is obviously correct, which makes it the right oracle for tests.

## A rising line of indexes

- Keep one line whose values increase from front to back.
- Offer each index, drop the smaller values behind it, expire the front when it leaves the window.
- Each index enters once and leaves once, so the sweep is linear.
- The line is an invariant to maintain, so the code has one more moving part.

## Which is which

- The scan is the definition written out, and it is what a reader would write first.
- The line is what makes the sweep usable on a long array.
- The scan needs no memory beyond the answer, and the line needs one window's worth of indexes.
- On a short array the two are indistinguishable.

## A third option, and why it is not here

A heap of the window's values would also give the minimum, at the cost of a logarithmic step per arrival and a lazy removal of values that have left the window. The line wins because its drops are amortised constant work.

## What both keep

Both answer the same minimum for every window, and the tests compare them on hundreds of random arrays. Neither sorts the array, and neither looks at a window twice.


![Diagram: scan or line](../diagrams/sw-min-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Scan every window"]
 A --> B["Keep a rising line"]
 B --> C["One pass either way"]
```

</details>
