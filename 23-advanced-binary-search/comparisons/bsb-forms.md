# The three searches side by side

![Diagram: three things a walk can search](../diagrams/bsb-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["What is being searched"] --> B["A stored value at a position"]
 B --> C["A boundary between answers"]
 C --> D["A number in a range"]
 D --> E["Each has its own test"]
```

</details>

## What is being searched

Three questions look alike and are not. The first searches for a value at a position in a stored array. The second searches for the place where a test changes its answer. The third searches for a number in a range that the statement gives, with no array behind it at all.

| Search | The test | The answer |
| --- | --- | --- |
| Value | the entry equals the target | an index or a miss |
| Boundary | the entry is at least the target | an index |
| Range | the candidate is enough | a number |

The value search answers a yes or no question about presence, so a comparison that is equal is a hit and the walk can stop. The boundary search answers where, so a hit is only useful as a limit and the walk keeps going. The range search has no entries to compare, so its test has to be written by the person who states the problem.

## What they share

All three need the same order. The array searches get it from the sort, and the range search gets it from the statement, which must promise that a bigger candidate is never easier. All three halve the range, so all three cost the logarithm of the number of candidates, and all three need the middle computed without overflow.

## What they do not share

The value search can stop at the first hit, so it may test fewer candidates than the others, and it must report a miss rather than a position when the value is absent. The boundary search cannot stop early, because a hit is a candidate and not the answer. The range search cannot stop early either, and it must decide which side of the range the answer can live on before it writes a single line, which is what the previous row's predicate is for.

## Where to read next

- [First true and last false](../notes/02-first-true-last-false.md)
- [Binary Search on Answer](../notes/01-binary-search-on-answer.md)
- [Chapter 23](../README.md)
