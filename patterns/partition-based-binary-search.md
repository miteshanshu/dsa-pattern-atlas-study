# Binary search on a partition

## Central idea and why it works

Two sorted arrays are given, and the question asks for one value of their merged order: the median, the k-th smallest, the k-th of a chosen half. Building the merge costs the whole length, and neither array alone holds the answer, so the walk has to work on both at once.

It does, because the merge is decided by a cut. If the lower part of the merged order has to hold a fixed number of elements, then a cut of i from the first array forces the second to give the rest, and the pair of cuts is one number written twice. The cut is right when the largest value of the lower part is at most the smallest value of the upper part on both sides, and that test is a comparison of four values rather than a merge.

The walk is exact for the same reason a search in a sorted array is exact: the cut is right when the two comparisons hold, and when one of them fails the direction of the correction is known. The two failures cannot both happen at a cut, so the correction is a single direction, and one walk reaches the answer.

The searched cut runs over the shorter array. That is what keeps the other cut inside its own array for every candidate, and it is why the method swaps the arrays first when the first is longer. The ends of the range need no branch, because two sentinels stand in for the values that a cut of zero or a full cut does not have.

## Recognition clues and preconditions

Choose it when two sorted sequences are given, the answer is one value of their merged order, and the statement forbids building the merge or reading either sequence in full. The clues are "two sorted arrays", "median", "k-th smallest of both", a read limit on an interface, and a logarithmic requirement.

It is not the reading for a question whose answer is a value to be tested by counting how many elements are at or below it in one structure; that is a search over a candidate with a counting test, and the multiplication table and product problems of the same row are that shape. It is also not the reading when either array is unsorted, because the cut's four-value test relies on order.

## Complexity and when to choose it

The work is the probes times the cost of one test. A range of n candidates costs about the logarithm of n probes, and each probe reads four values, so the whole answer costs the logarithm of the shorter length and no space beyond a handful of variables. The arrays are never copied or merged.

## Template implementation

```java
    public static int kthElement(int[] a, int[] b, int k) {
        if (a.length > b.length) {
            return kthElement(b, a, k);
        }
        int n = a.length;
        int m = b.length;
        if (k < 1 || k > n + m) {
            throw new IllegalArgumentException("k is outside the two arrays");
        }
        int low = Math.max(0, k - m);
        int high = Math.min(k, n);
        while (low <= high) {
            int i = low + (high - low) / 2;
            int j = k - i;
            int leftA = (i == 0) ? Integer.MIN_VALUE : a[i - 1];
            int rightA = (i == n) ? Integer.MAX_VALUE : a[i];
            int leftB = (j == 0) ? Integer.MIN_VALUE : b[j - 1];
            int rightB = (j == m) ? Integer.MAX_VALUE : b[j];
            if (leftA <= rightB && leftB <= rightA) {
                return Math.max(leftA, leftB);
            }
            if (leftA > rightB) {
                high = i - 1;
            } else {
                low = i + 1;
            }
        }
        throw new IllegalStateException("no cut was right");
    }
```

## Pitfalls

- Searching the longer array, so some cuts ask the shorter array for more elements than it holds.
- Forgetting the swap, which is the same mistake written once instead of twice.
- Comparing the wrong pair of values, usually the lower value of one array against the lower value of the other.
- Omitting the sentinels, which turns the two edges of the range into special cases that are easy to get wrong.
- Halving with the sum of the ends, which overflows once both ends are large.
- Taking the answer as the smaller of the upper values when it is the larger of the lower ones.
- Averaging the two middle values in an int, so an even total overflows before the division.

![Diagram: binary search on a partition](diagrams/partition-based-binary-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Two sorted arrays] --> B[Cut the shorter]
    B --> C[The other cut follows]
    C --> D[Test the two edges]
    D --> E[Move one way]
    E --> F[Answer from the cut]
```

</details>

## Where to read next

- [Kth Element of Two Sorted Arrays](../23-advanced-binary-search/notes/15-kth-element-of-two-sorted-arrays.md), the row that uses it
- [The cut that decides the other cut](../23-advanced-binary-search/explanations/kt-halves.md)
- [Where the cut can start and stop](../23-advanced-binary-search/explanations/kt-bounds.md)
- [Median of Two Sorted Arrays](../23-advanced-binary-search/notes/14-median-of-two-sorted-arrays.md), the same cut with k fixed
