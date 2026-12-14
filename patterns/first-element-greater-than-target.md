# A strict successor is a boundary, not a match

[Main note](../06-searching-algorithms/notes/06-upper-bound.md) · [Repository](../README.md)

Once a nondecreasing array changes from values at most target to values greater than target, it never changes back. I search for that change, not for an equal element. First Element Greater Than Target is the exact mapped technique.


![Diagram: A strict successor is a boundary, not a match](diagrams/first-element-greater-than-target.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need first strictly greater value"] --> B["Rejected prefix: values at most target"]
 B --> C["Accepted suffix: values greater than target"]
 C --> D["Prove no later return to rejected values"]
 D --> E["Find transition with half-open search"]
 E --> F["Translate boundary into requested output"]
 F --> G["Count, insertion, predecessor or explicit wrap"]
```

</details>

## Recognition and preconditions

The predicate `values[i] > target` must form a false prefix and true suffix. All-false and all-true are valid. Sortedness guarantees this for every threshold, but is stronger than a partition for one fixed threshold. `[3,1,8,7]` is partitioned around five even though it is not sorted. This explains the mathematics, not permission to violate the sorted-range library contract.

Input must stay fixed during search. Reading a midpoint must have the cost assumed in the analysis. Java arrays have constant-time indexed access. A linked-list traversal would need a different cost analysis.

## Template implementation

Write rejected as at most target and accepted as greater than target. Keep rejected indices before low and accepted indices from high onward. Search `[low, high)`. Accepted middle becomes high; rejected middle makes low become middle plus one. At convergence the decided regions touch.

```java
    public static int iterative(int[] values, int from, int to, long target) {
        range(values, from, to);
        int low = from, high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] > target) high = middle;
            else low = middle + 1;
        }
        return low;
    }
```

The complete runnable class is the [UpperBound library](../06-searching-algorithms/src/main/java/atlas/searching/UpperBound.java), reproduced exactly in the [main note](../06-searching-algorithms/notes/06-upper-bound.md#java-implementation). Its iterative version uses constant extra space. Its recursive version spends logarithmic stack space. Its checked method adds linear validation.

## Translate a position into an answer

For `[2,2,5,9]` and target two, upper is two. It is the insertion position after the existing twos, the count of values at most two, and one past the predecessor. Those are different output questions using one coordinate.

For a selected subrange, subtract from to get a count. Do not confuse an absolute index with a local offset. To find the equal interval, pair upper with lower bound and confirm membership before reporting a last occurrence.

Official 744 adds wraparound: if no greater letter exists, return the first letter. The generic boundary still returns the exclusive end. Only the adapter wraps. Empty generic input has a valid boundary but no first letter; official 744 excludes that case.

An integer closed interval `[left, right]` can be checked using upper bound of `left-1`. If the candidate exists and is at most right, the interval is occupied. Subtract in a wide enough type. For real-valued data there is no general immediate predecessor left minus one, so lower bound is the clearer form. This is an integer-domain transformation, not a universal arithmetic trick.

## Failure conditions and alternatives

A false-true-false outcome pattern invalidates the search. Descending order needs a different comparison. NaN and custom comparators introduce ordering contracts outside this int-array library. If the answer needs a first equal index, use lower bound and verify equality. If any equal index is enough, exact search can return early.

Do not manufacture strictness with target plus one at a numeric maximum. Do not treat a language library's arbitrary equal match as a duplicate boundary. The [comparison](../comparisons/upper-bound-lower-bound-and-exact-search.md) uses concrete duplicates to show the difference.

Search alone takes logarithmic comparisons and constant iterative space. Sort-then-search includes preprocessing and ownership costs. Practise [744,34,1385](../problem-sets/upper-bound-practice.md), naming the predicate, sentinel behavior and output conversion before writing the loop.
