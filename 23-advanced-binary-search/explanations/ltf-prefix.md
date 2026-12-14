# When the true answers are a prefix

![Diagram: the most that still works](../diagrams/ltf-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Ask for the most that still works"] --> B["More effort makes the test fail"]
 B --> C["True answers form a prefix"]
 C --> D["The answer is the last true"]
```

</details>

## The wording that gives it away

The true-answers-are-a-prefix shape appears when the question asks for the most of something that still leaves a condition satisfied: the most characters you can remove and still find the pattern, the longest ribbon length that still yields enough ribbons, the largest x whose count still reaches x. In every one of them, doing more makes the test harder to pass, so the passing candidates are the small ones.

Read the opposite wording and you get the previous row: the least capacity that still ships in time, the slowest rate that still finishes, the smallest load that still fits. The words most and least are the clue, and they are more reliable than the word binary.

## Why the test has to be monotone

The prefix shape is a promise, not an observation. A test can be true for a small candidate, false for a middle one and true again for a large one, and then there is no last true in the sense this row means, because the boundary is not a single step. Removing characters is monotone because a superset of removals is harder than a subset. Cutting ribbons is monotone because a longer required length cannot increase the number of pieces. A count reaching a rising x is monotone because the count only falls.

When the promise fails, the walk still returns a number and the number is meaningless. That is the failure mode worth watching for: a program that passes every example and answers a case where the test flips back twice with a plausible but wrong boundary.

## What the test costs

Each test here is not a comparison but a scan. Counting the entries at least x is a walk of the array, removing k characters is a walk of the string, cutting ribbons is a walk of the ribbon lengths. So the total cost is that scan times the logarithm of the range, which is what makes the reading worth having: a direct search over every candidate would be the scan times the range.

## Where to read next

- [The mirror of the other row](ltf-mirror.md)
- [The practice route](../problem-sets/ltf-practice.md)
- [Chapter 23](../README.md)
