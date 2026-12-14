# 1095. Find in Mountain Array

## The statement

A mountain array rises to one peak and falls after it. The array cannot be read directly: an interface answers the value at an index and the length, and the question asks for the smallest index holding a target, or minus one when it is absent. The official examples are the mountain one, two, three, four, five, three, one with a target of three, which answers two, and the mountain zero, one, two, four, two, one with the same target, which answers minus one.

## Hints

The slope of a mountain turns over exactly once, so the peak is a search rather than a scan. Once the peak is known the two sides are ordinary sorted runs, one rising and one falling.

## The solution

Find the peak by comparing each middle with its right neighbour: while the middle is smaller the peak is to the right, and otherwise it is at the middle or to its left. That is one halving walk over the whole array.

Then search the rising side for the target with an ordinary binary search. If it is not there, search the falling side, where the comparison is reversed so that a value above the target moves the search down the array. Returning the rising side first is what makes the answer the smallest index.

## The code

```java
    public static int findInMountainArray(int target, MountainArray mountain) {
        int peak = peakIndex(mountain);
        int found = search(target, mountain, 0, peak, true);
        if (found != -1) {
            return found;
        }
        return search(target, mountain, peak + 1, mountain.length() - 1, false);
    }
```

## What it costs

The peak costs the logarithm of the length, and each side search costs the logarithm of its own length, so the whole answer costs three halving walks. Each step reads a constant number of values through the interface, which is what keeps the count of reads inside the limit the statement sets.

## Why the search answers the exact question

The peak walk returns the index where the slope turns over, and on a mountain that index is the unique largest value. The two side searches are ordinary binary searches on sorted runs, so each finds its target if the target is on that side. Searching the rising side first, and the falling side only when the rising one misses, gives the smallest index holding the target because every index on the rising side is smaller than every index after the peak.

![Diagram: find in mountain array](../diagrams/pt-solution-1095.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The mountain] --> B[Find the peak]
    B --> C[Search the rising side]
    C --> D{Found there?}
    D -->|yes| E[Answer that index]
    D -->|no| F[Search the falling side]
    F --> G[Answer or minus one]
```

</details>

## Where to read next

- [The practice route](../problem-sets/pt-practice.md)
- [1237. Find Positive Integer Solution](find-positive-integer-solution-for-a-given-equation-1237.md)
- [Median of two sorted arrays](../notes/14-median-of-two-sorted-arrays.md)
- [Chapter 23](../README.md)
