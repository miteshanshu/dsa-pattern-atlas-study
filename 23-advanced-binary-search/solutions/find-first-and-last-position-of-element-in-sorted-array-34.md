# 34. Find First and Last Position of Element in Sorted Array

## The statement

A sorted array is given that may hold repeats, along with a target. The answer is the first and last index of the target, and the pair of minus ones when the target is absent.

The official examples are five, seven, seven, eight, eight, ten with a target of eight, which answers three to four, the same array with a target of six, which answers minus one twice, and the empty array with a target of zero, which answers minus one twice as well.

## Hints

A plain search finds one position and stops, which is not the question. The question asks where the run of equal values begins and ends.

Ask instead for the earliest position whose value is at least the target, and again for the latest position whose value is at most the target. Each of those is a search you already know.

## The solution

Run the same halving twice, with a flag for which end is wanted. On a match, record the position and keep going in the direction of the wanted end: to the left for the first, to the right for the last.

```java
int found = -1;
while (low <= high) {
    int mid = low + (high - low) / 2;
    if (nums[mid] == target) {
        found = mid;
        if (first) {
            high = mid - 1;
        } else {
            low = mid + 1;
        }
    } else if (nums[mid] < target) {
        low = mid + 1;
    } else {
        high = mid - 1;
    }
}
return found;
```

The inner search records every match it meets and keeps narrowing, so the last record is the boundary on the side it kept going towards.

## Why the two searches agree on the range

The array is sorted, so every index holding the target sits between the first and the last. The first search keeps the earliest match because it always discards everything to the right of a match, and the second keeps the latest because it always discards everything to the left. Between them they bound the run exactly, and an absent target makes both answer minus one.

## What it costs

Each search halves the array, so the pair costs two logarithms, which is one logarithm in the usual counting, and the extra constant is the second pass. Nothing is copied and the array is read once per test.

![Diagram: two boundary searches](../diagrams/rs-solution-34.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Sorted array with repeats] --> B[Search the first boundary]
    B --> C{Found?}
    C -->|no| D[Answer minus one twice]
    C -->|yes| E[Search the last boundary]
    E --> F[Answer first and last]
```

</details>

## Where to read next

- [The practice route](../problem-sets/rs-practice.md)
- [540. Single Element in a Sorted Array](single-element-in-a-sorted-array-540.md)
- [Search rotated sorted array with duplicates](../notes/18-search-rotated-sorted-array-with-duplicates.md)
- [Chapter 23](../README.md)
