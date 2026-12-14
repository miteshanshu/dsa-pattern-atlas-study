# The mirror of the other row

![Diagram: negating the predicate swaps the rows](../diagrams/ltf-mirror.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take a true-then-false predicate"] --> B["Negate it"]
 B --> C["It becomes false then true"]
 C --> D["Its first true is this row's first false"]
 D --> E["So the two rows are one walk"]
```

</details>

## One negation between the rows

Take a predicate that answers yes and then no. Negate it and it answers no and then yes, which is the arrangement the previous row read. Its first true is this row's first false, and its last false is this row's last true. So the two rows are not two techniques; they are one walk applied to a predicate or to its negation.

That matters in practice for two reasons. The first is that a program only needs one of the four loops if it is willing to negate, and the searching chapter's template is the first-true loop, so this row's first false can be written as that loop on the negated test. The second is that a reader who has met one of the arrangements should recognise the other immediately, because the only difference is which side of the test the target belongs to.

## Why the chapter still keeps both

The negation is free in code and not free in reading. A problem that says "the largest k such that the pattern is still found" states a last-true question, and a solution that silently negates it into a first-false question is correct and harder to check against the statement. Writing the loop in the direction the question is asked keeps the sentinel meaningful: the answer to a last-true question is a count, and one below the bottom is the honest way to say that no count works.

There is also a boundary case that the negation hides. A predicate that holds everywhere has a last true at the top of the range and no first false at all, so the first-false loop returns its sentinel. Reading the statement's direction first tells you which of those two answers is the one you are expected to return.

## The identity to test against

On any predicate that never flips back, the last true plus one is the first false. That is the same identity the previous row used, read in the other direction, and it is the cheapest check on an implementation: run both loops over the same range and compare. The row's own tests check it for every possible cut of a small range, including the two cuts where the boundary falls outside the range.

## Where to read next

- [Last true and first false](../notes/03-last-true-first-false.md)
- [When the true answers are a prefix](ltf-prefix.md)
- [Chapter 23](../README.md)
