# 1608. Special Array With X Elements Greater Than or Equal X

![Diagram: the last x whose count still reaches x](../diagrams/ltf-solution-1608.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort a copy of the array"] --> B["For a candidate x count entries at least x"]
 B --> C["The count falls while x rises"]
 C --> D["Take the last x whose count still reaches x"]
 D --> E["Keep it only if the count equals x"]
```

</details>

## The statement

An array of non-negative integers. A number x is special when exactly x entries are at least x. Return x if the array is special, minus one otherwise. A special x is unique when it exists.

## Hints

1. Sorting a copy turns the count of entries at least x into a position.
2. The count falls as x rises, so the count minus x strictly falls and at most one x can make them equal.
3. The largest x whose count still reaches x is the only candidate, so check that one for equality.

## The solution

```java
    public static int specialArray(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int n = sorted.length;
        int x = LastTrue.lastTrue(0, n, candidate -> n - BoundarySearch.firstAtLeast(sorted, candidate) >= candidate);
        if (x < 0) {
            return -1;
        }
        return n - BoundarySearch.firstAtLeast(sorted, x) == x ? x : -1;
    }
```

The candidate range is nought to the length inclusive, because x can equal the number of entries. For each candidate the test counts the entries at least x by finding the first index that reaches x and subtracting it from the length, which is the previous row's boundary search used inside this row's predicate. The surviving candidate is checked for equality, and a candidate that merely has enough entries but not exactly x entries answers minus one.

## What it costs

The sort is the dominant term, and the walk adds a logarithm of the length with a logarithmic test inside it. The space is the copied array.

## Why the equality check is not redundant

The last x whose count reaches x can have a count strictly larger than x, and such an x is not special. The check costs one comparison and turns a nearly-right answer into the right one, which is why the row keeps it explicit instead of returning the walk's result.

## Where to read next

- [The practice route](../problem-sets/ltf-practice.md)
- [When the true answers are a prefix](../explanations/ltf-prefix.md)
- [Chapter 23](../README.md)
