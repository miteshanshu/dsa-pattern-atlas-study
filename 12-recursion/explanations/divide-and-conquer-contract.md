# The contract of the lesson class, the templates and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the contract](../diagrams/divide-and-conquer-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["DivideConquer: split, sort, maximum, inversions"] --> B
 B["Templates: split, solve, combine"] --> C
 C["Bad input is rejected"] --> D
 D["Nothing outside is changed"]
```

</details>

## What DivideConquer promises

- The method `split(lo, hi)` returns a `Split` with lo, the middle and hi, for a range of at least 2 items and lo of 0 or more. Any other range throws `IllegalArgumentException`.
- The method `sort(a)` returns the sorted values, the calls, the comparisons and the depth. An empty array makes no calls. A missing array, or one longer than 200000 items, throws `IllegalArgumentException`. It does not change its input.
- The method `maximum(a)` needs at least one item. The method `inversions(a)` accepts an empty array and returns 0.
- The method `trace(a)` accepts 1 to 8 items and returns one line for each split, each single item and each combine.
- The method `mergeDroppingTail` is wrong on purpose.

## What the templates promise

- `SplitTemplate.midpoint(lo, hi)` is the middle of a range of at least 2 items. `SplitTemplate.bounds(n, parts)` returns the boundaries of parts that cover 0 to n exactly, with sizes that differ by at most 1, and the first n % parts parts have the extra item. It needs 1 <= parts <= n. `SplitTemplate.coversExactly` checks a list of boundaries.
- `SolveTemplate.solve(problem, rules)` takes a problem and the rules `size`, `small`, `direct`, `split` and `combine`. It counts the calls and the depth. A missing problem or rules throws `IllegalArgumentException`. A split with fewer than 2 parts, a part that is not smaller than its parent, more than 5000000 calls, or a depth over 5000 throws `IllegalStateException`.
- `CombineTemplate.merge(left, right)` merges two sorted arrays. On equal values the left one goes first. It returns the merged values, the comparisons and the cross inversions. It does not check that the inputs are sorted. A missing array throws `IllegalArgumentException`.

## What the problem classes promise

- The method `mergeTrees` of `MergeTrees` takes two roots of trees with 0 to 2000 nodes each and values from -10000 to 10000, and returns the merged tree. Where only one tree has a node, the result reuses that subtree and does not copy it.
- The method `diffWaysToCompute` of `DifferentWays` takes an expression of 1 to 20 characters with numbers from 0 to 99 and the operators plus, minus and times, and returns the result of every way to group it, with repeats, in no fixed order.
- The method `maxNumber` of `CreateMaximumNumber` takes two arrays of 1 to 500 digits and k from 1 to m + n, and returns the largest k digit number as an array, keeping the order of the digits from each array. It does not change its input.

## What the classes do not promise

- They do not check inputs outside the official limits, apart from the lesson classes and the templates above.
- The method names follow the official problem names, but the saved official data has no Java method templates, so no online verdict is claimed.
- The standalone natives use no class of the module.
