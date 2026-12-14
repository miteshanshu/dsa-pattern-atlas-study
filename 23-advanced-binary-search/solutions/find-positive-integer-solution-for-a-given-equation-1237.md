# 1237. Find Positive Integer Solution for a Given Equation

## The statement

A function of two positive integers is hidden and rises in both arguments. The question asks for every pair of positive integers that makes it equal a target, in any order. The official examples are a target of five against a sum, which answers four pairs, and a target of five against a product, which answers two.

## Hints

The function rises in its second argument for a fixed first one, so that argument is a search rather than a scan. The first argument is walked over its own range, and every pair that lands exactly is collected.

## The solution

For each first argument from one upwards, binary search the second argument over the range the statement allows. A value below the target moves the search up and a value above moves it down, and an exact value is recorded as a pair.

The second argument is searched with the same halving walk as any sorted array, because the monotonicity of the function is what makes the values it produces sorted.

## The code

```java
    public static List<List<Integer>> findSolution(CustomFunction function, int z) {
        List<List<Integer>> pairs = new ArrayList<>();
        for (int x = 1; x <= LIMIT; x++) {
            int y = solveFor(x, function, z);
            if (y != -1) {
                pairs.add(List.of(x, y));
            }
        }
        return pairs;
    }
```

## What it costs

Each first argument costs the logarithm of the second range, and the first range is walked once, so the whole answer costs the first range times the logarithm of the second. The values are compared in a long, because a product of two arguments near a thousand already passes what an int holds comfortably.

## Why the search answers the exact question

For a fixed first argument the function is strictly rising in the second, so it takes each value at most once, and a binary search finds the argument that reaches the target if one exists. Walking every first argument therefore finds every pair, and the strictness is what makes the pairs distinct.

![Diagram: find positive integer solution](../diagrams/pt-solution-1237.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One first argument] --> B[Search the second]
    B --> C{Value equals the target?}
    C -->|yes| D[Record the pair]
    C -->|below| E[Search higher]
    C -->|above| F[Search lower]
```

</details>

## Where to read next

- [The practice route](../problem-sets/pt-practice.md)
- [1095. Find in Mountain Array](find-in-mountain-array-1095.md)
- [Median of two sorted arrays](../notes/14-median-of-two-sorted-arrays.md)
- [Chapter 23](../README.md)
