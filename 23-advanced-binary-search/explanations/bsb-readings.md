# The two readings and their invariant

![Diagram: keep the best candidate and narrow](../diagrams/bsb-readings.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Remember the last candidate that could be the answer"] --> B["A yes moves the range down"]
 B --> C["A no moves the range up"]
 C --> D["The range empties"]
 D --> E["The remembered candidate is the boundary"]
```

</details>

## The loop that keeps an answer

Both readings share one shape. Start with a range that contains the boundary, or does not, and a remembered answer that means nothing found yet. Test the middle. Depending on the answer, either remember the middle and move to the half that could still hold a better one, or move to the half that could hold the boundary at all. Stop when the range is empty.

The first true remembers a middle that answered yes and then looks below it, because a smaller candidate that also answers yes would be a better answer. The last false remembers a middle that answered no and then looks above it, because a larger candidate that also answers no would be better. Same shape, opposite sides.

## The invariant

Before each test, everything below the range is known to answer no for the first true and everything above it is known to answer yes. That is the invariant, and it is what makes the discarded half safe: the boundary cannot be in a half that contradicts what is already known.

When the range empties, the two known regions meet. The first true is the smallest candidate known to answer yes, which is the first index above the false region, and the last false is the largest candidate known to answer no, which is the last index below the true region. Those two indices are neighbours by construction, which is why the identity holds on every predicate that never flips back.

## What breaks the invariant

A predicate that answers yes, then no, then yes again has no single boundary, so the invariant describes nothing and the remembered answer is whatever the walk happened to keep. A predicate that changes its mind between calls breaks it the same way, for example a test that reads a value that another thread is changing.

A range that does not contain the boundary is not a failure of the loop, it is what the sentinels are for, but a range whose ends are chosen from the wrong quantity is. Searching zero to the number of entries minus one, when the answer is allowed to be the number of entries, loses the one answer that matters most.

## Where to read next

- [First true and last false](../notes/02-first-true-last-false.md)
- [Strict and non-strict comparisons](bsb-strictness.md)
- [The three searches side by side](../comparisons/bsb-forms.md)
- [Chapter 23](../README.md)
