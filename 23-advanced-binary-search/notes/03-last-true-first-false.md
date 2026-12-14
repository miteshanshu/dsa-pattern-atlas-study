# Last True / First False

![Diagram: the mirror of the previous boundary](../diagrams/03-last-true-first-false.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One boundary in a range"] --> B["True on one side, false on the other"]
 B --> C["Last true reads the boundary from below"]
 C --> D["First false reads it from above"]
 D --> E["They differ by one"]
 E --> F["Each side has its own sentinel"]
```

</details>

## The idea

The previous row read a predicate that answers no and then yes. This row reads the other arrangement: the predicate answers yes for a while and then stops. The same boundary is now the last candidate that answers yes or the first candidate that answers no, and again the two are neighbours.

The walk is the same halving walk, with the sides swapped. When the middle answers yes, that middle is a candidate for the last true, so it is remembered and the range moves above it. When the middle answers no, the answer must be below, so the range moves below. The remembered value is the boundary when the range is empty.

## Why this arrangement shows up more often

A question that asks how much of something you can afford tends to produce this shape, because doing more gets harder rather than easier. Removing more characters makes a pattern harder to find. Cutting ribbons to a longer length gives fewer ribbons. Raising a threshold that has to be met makes a count fall short. In each case the yes answers are a prefix of the candidates and the no answers are the rest, which is exactly this row.

The previous row's shape appears when the question asks how little you can get away with: the smallest capacity, the smallest rate, the smallest load. The two shapes are the same boundary seen from opposite ends, and the chapter keeps both because the direction decides which sentinel a program needs.

## The two sentinels

If no candidate answers yes, the last true has nothing to report, and the row reports one below the bottom of the range. If every candidate answers yes, the first false has nothing to report, and the row reports one past the top. Those are the mirrors of the previous row's sentinels, and they are what make an empty answer fall out of the same arithmetic as an ordinary one instead of needing a branch.

## The lesson

The demo runs one predicate, whether a candidate is at most three, over the range zero to seven. The last true is three and the first false is four, which is the pair the identity predicts.

The array part runs the same boundary on one, two, two, two, five with the target two. The last index whose value is at most two is three, and the number of entries at most two is four, because the count is that index plus one.

## What it costs

The work is the logarithm of the number of candidates, so a range of a billion costs thirty tests, and each test is one comparison. The space is a handful of numbers, because the range is never built.

## Where to read next

- [The mirror of the other row](../explanations/ltf-mirror.md)
- [When the true answers are a prefix](../explanations/ltf-prefix.md)
- [The three searches side by side](../comparisons/ltf-forms.md)
- [Search the false-to-true transition](../../patterns/lower-bound-first-true-partition.md)
- [Chapter 23](../README.md)
