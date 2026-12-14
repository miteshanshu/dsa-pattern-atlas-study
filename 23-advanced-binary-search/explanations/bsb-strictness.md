# Strict and non-strict comparisons

![Diagram: the comparison decides the count](../diagrams/bsb-strictness.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pick the comparison the answer needs"] --> B["At least keeps the target"]
 B --> C["Greater than skips the target"]
 C --> D["Below keeps the values before the target"]
 D --> E["The two comparisons count what the question asks"]
```

</details>

## Two comparisons, one array

The same sorted array answers two different boundary questions depending on whether the comparison is at least or greater than. With at least, the target belongs to the true side, so the first true is the first entry equal to the target or larger. With greater than, the target belongs to the false side, so the first true is the first entry strictly larger than the target.

That difference is what turns one array into two counts. The distance from the start of the array to the first entry that is at least the target is the number of entries below it. The distance from the first entry greater than the target to the end is the number of entries above it. Subtracting the two positions gives the number of entries equal to the target, without a second walk.

## Why zero needs its own care

A value of zero is neither positive nor negative, so a problem that counts both signs has to keep it out of both. Counting negatives means finding the first entry that is at least zero, because every entry before it is negative. Counting positives means finding the first entry that is greater than zero, because zero must not be counted. The two comparisons are the whole answer to that question, and getting either one non-strict would count the zeros once.

The same trap appears in the other direction. A problem that asks for the last entry below a target and a problem that asks for the last entry at most a target differ by exactly the entries equal to the target, which is the same as the difference between greater than and at least read from the other side.

## Duplicates

Duplicates do not change the walk. The boundary still moves in one step, because the predicate still answers the same way across the run of equal entries: every one of them is at least the target. What changes is only how many candidates the boundary represents, which is what the distance between the two boundaries measures.

## Where to read next

- [The two readings and their invariant](bsb-readings.md)
- [The practice route](../problem-sets/bsb-practice.md)
- [Chapter 23](../README.md)
