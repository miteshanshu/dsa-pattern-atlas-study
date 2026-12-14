# Why the earliest end leaves the most room

## The rule

Sort on the right end and keep an interval when its start is past the last kept end. The first interval in end order is always kept, and every later one is kept only if it does not touch the last kept interval.

## The exchange

Take any answer and look at the interval with the earliest end, call it e. If the answer does not contain e, it contains some other interval f that overlaps e, or it contains nothing that overlaps e and could simply add e. In the first case, replace f with e: e ends no later than f, so every interval that was compatible with f is still compatible with e, and the count is unchanged. Repeating the replacement gives an answer whose first choice is e, and the same argument applies to what remains after e is kept.

That is the whole proof, and it needs only that e ends no later than any other interval still available.

## Why the closed convention matters

Under the closed convention an interval that starts exactly where the last one ended touches it, so it is not kept. The test is a strict comparison, the start being past the last end, and the row's tests state it by checking three copies of the same interval, which keep exactly one.

Under the half-open convention the comparison becomes a non-strict one, and the same proof goes through with that test. Mixing the two is what makes a program right on the examples and wrong on the boundary.

## What the row checks

Every collection the tests build is compared with a search over every subset, on the closed convention, and the harness repeats it on three hundred random collections. The subset search assumes nothing about the rule, which is what makes it a check rather than a second opinion.

![Diagram: why the earliest end leaves the most room](../diagrams/srt-by-end.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Take the interval that ends first] --> B[It leaves the most room after it]
    B --> C[Keep it, never worse than another]
    C --> D[Repeat on what is left]
    D --> E[Count the kept intervals]
```

</details>
