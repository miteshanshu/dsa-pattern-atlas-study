# 275. H-Index II

![Diagram: the boundary read from the top](../diagrams/bsb-solution-275.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted citations"] --> B["Paper i has n minus i papers from it"]
 B --> C["Test whether its citations reach that count"]
 C --> D["First index that passes gives the answer"]
 D --> E["Answer is n minus that index"]
```

</details>

## The statement

Citations sorted in non-decreasing order, one entry per paper. Return the h-index, the largest h such that at least h papers have at least h citations each. The required time is logarithmic in the number of papers.

## Hints

1. At index i there are exactly n minus i papers from that index to the end.
2. If the citation count at i reaches n minus i, then those papers are all cited at least that many times.
3. That test is monotone along the array, so the first index that passes gives the answer as n minus that index.

## The solution

```java
    public static int hIndex(int[] citations) {
        int n = citations.length;
        int first = BoundarySearch.firstTrue(0, n - 1, i -> citations[i] >= n - i);
        return n - first;
    }
```

When no index passes, the walk returns n, and n minus n is zero, which is the right answer for a researcher with no cited papers.

## What it costs

One walk of the logarithm of the number of papers, and a constant amount of space. The predicate is a comparison against a value that depends on the index, so it costs one subtraction and one comparison per probe.

## Why the predicate is monotone

Moving one index to the right lowers the number of papers by one and never lowers the citation count, because the array is sorted. So if the test passes at an index it passes at every index to its right, and the boundary is a single step.

## Where to read next

- [The practice route](../problem-sets/bsb-practice.md)
- [The two readings and their invariant](../explanations/bsb-readings.md)
- [Chapter 23](../README.md)
