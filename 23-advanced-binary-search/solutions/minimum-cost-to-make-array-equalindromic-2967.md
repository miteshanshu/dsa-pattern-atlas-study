# 2967. Minimum Cost to Make Array Equalindromic

## The statement

Every value must become the same positive palindrome, and an operation moves a value by one. The question asks for the smallest number of operations.

The official examples answer six for 1, 2, 3, 4 and 5, which all become 3; eleven for 10, 12, 13, 14 and 15, which all become 11; and twenty two for 22, 33, 22, 33 and 22, which all become 22.

## Hints

Sort the values and build their prefix, so the cost of moving everything to a target is two subtractions.

The cost is convex in the target, so the cheapest target is at or beside the median.

The targets are only the palindromes, so build every palindrome once and binary search the list for the median's neighbours.

## The solution

The sorted values, the prefix and the palindrome list are all built once, and the median decides which palindromes to price.

```java
long median = sorted[sorted.length / 2];
int at = Arrays.binarySearch(palindromes, median);
if (at < 0) {
    at = -at - 1;
}
```

The cost of one target is the total below it, less the target times the count below, plus the target times the count above, less the total above.

```java
int below = RangeFit.lowerBound(sorted, target);
long total = prefix[sorted.length];
long left = target * below - prefix[below];
long right = total - prefix[below];
right -= target * (sorted.length - below);
return left + right;
```

## Why the median's neighbours are enough

The cost of moving a set of values to a target is the sum of absolute differences, which is convex and smallest at the median. The candidates are not every integer but only the palindromes, so the best one is the palindrome just below the median or the one just above it: a palindrome further away costs more, on the same convex curve.

## Why every palindrome is built rather than searched for

A palindrome near a given value can be produced by mirroring its first half, but the mirroring has to handle carries and lengths, and it is easy to be one off at a boundary such as 999 to 1001. Building every palindrome up to the limit once, a little over a hundred thousand of them, and binary searching the list is shorter, easier to check, and costs one pass before the walk.

## What it costs

The sort and the prefix are one pass each. Building the palindromes is one pass over their number, about a hundred and ten thousand for the stated limit, and the cost is two binary searches plus three prices.

![Diagram: the median, the palindromes and the prefix cost](../diagrams/rf-solution-2967.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Sort the values, build the prefix] --> B[Build every palindrome once]
    B --> C[Find the median]
    C --> D[Binary search the palindrome list]
    D --> E[Price the palindrome below and the one above]
    E --> F[Report the cheaper]
```

</details>

## Where to read next

- [The practice route](../problem-sets/rf-practice.md)
- [1889. Minimum Space Wasted From Packaging](../solutions/minimum-space-wasted-from-packaging-1889.md)
- [Why the prefix makes the test constant time](../explanations/rf-prefix.md)
- [The row itself](../notes/21-binary-search-plus-prefix-sum.md)
- [Chapter 23](../README.md)
