# The four readings side by side

![Diagram: four names for one boundary](../diagrams/ltf-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Four readings of one boundary"] --> B["First true"]
 B --> C["Last false"]
 C --> D["Last true"]
 D --> E["First false"]
 E --> F["Two loops and one negation"]
```

</details>

## Four names, two loops

A boundary in a range can be named in four ways, and the chapter spends two rows on them. The first true and the last false belong to a predicate that answers no and then yes. The last true and the first false belong to a predicate that answers yes and then no. Within each pair the two names are neighbours, and across the pairs a negation connects them.

| Reading | Predicate | Sentinel |
| --- | --- | --- |
| First true | no then yes | one past the top |
| Last false | no then yes | one below the bottom |
| Last true | yes then no | one below the bottom |
| First false | yes then no | one past the top |

The table is the whole chapter's map of the boundary. The row of the table a program needs is decided by the wording of the question, not by taste, and the sentinel column is what makes the empty answer honest.

## Which loop to write

A program needs two loops at most: one that moves down on a yes and one that moves up on a yes. The other two readings are those loops applied to a negated test. Writing the loop in the direction the statement asks keeps the sentinel readable and keeps the code checkable against the examples.

## What stays the same

All four readings halve the range, all four compute the middle without overflowing, and all four need the predicate to be monotone or the answer is meaningless. The identity between the two names inside a pair holds on every predicate that never flips back, and the row's tests use it as the cheapest check.

## Where to read next

- [Last true and first false](../notes/03-last-true-first-false.md)
- [First true and last false](../notes/02-first-true-last-false.md)
- [Chapter 23](../README.md)
