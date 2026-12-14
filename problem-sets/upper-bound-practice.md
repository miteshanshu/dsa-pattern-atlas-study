# Use the boundary without changing the problem contract

[Main note](../06-searching-algorithms/notes/06-upper-bound.md) · [Repository](../README.md)

Official complete statements and Java signatures were checked on 24 November 2026. Two tasks are Easy and one Medium. No Hard difficulty was invented to fill a bucket. Each transforms a strict boundary into a different result.


![Diagram: Use the boundary without changing the problem contract](diagrams/upper-bound-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["744: find first greater letter"] --> B["Wrap only if result equals end"]
 B --> C["34: lower and upper enclose equal run"]
 C --> D["Verify membership before upper minus one"]
 D --> E["1385: find first closed-interval candidate"]
 E --> F["Candidate beyond right edge means no conflict"]
 F --> G["Include validation and sort-copy costs"]
```

</details>

## Easy 744 Find Smallest Letter Greater Than Target

[Official task](https://leetcode.com/problems/find-smallest-letter-greater-than-target/). Two through ten thousand lowercase letters are sorted nondecreasingly, with at least two different letters. Target is lowercase. Return the smallest letter greater than target, or the first input letter when no greater one exists.

Hint one, equality must be skipped. Hint two, exclusive end is a valid search result. Hint three, wrap only after search ends. The generic library must not wrap automatically.

Official examples c, f, j with a and c return c and f; x, x, y, y with z returns x. The isolated Java 17 harness checks 50858 cases: all nonconstant sorted arrays of lengths 2..9 over five letters with all 26 lowercase targets, plus two maximum-size cases. An independent linear scan supplies the answer.

## Medium 34 Find First and Last Position of Element in Sorted Array

[Official task](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/). Length 0..100000, values and target within plus/minus one billion, input nondecreasing. Return first/last equal positions, or[-1,-1]. The required algorithm is logarithmic.

Hint one, an equal run is half-open. Hint two, lower gives the left edge and upper the exclusive right edge. Hint three, confirm membership before subtracting one. A predecessor is not proof of presence.

Examples return [3,4] for eights in [5,7,7,8,8,10], absence for six and absence for empty input. The isolated harness checks 14017 cases against independent linear first/last scans, including every sorted array through length 9 over five integers and three maximum/extreme cases. This practice does not complete Atlas06.07.

## Easy 1385 Find the Distance Value Between Two Arrays

[Official task](https://leetcode.com/problems/find-the-distance-value-between-two-arrays/). Both array lengths 1..500, values-1000..1000, distance 0..100. Count arr1 elements whose difference from every arr2 element has absolute value greater than d.

A pairwise baseline costs O(pq) time and constant extra space. A search alternative sorts a private arr2 copy. A value x is not far precisely when the closed interval [x-d, x+d] contains a copied value.

Hint one, find the first candidate inside or beyond the left edge. Hint two, for integers upper of `(long)x-d-1` is first at least x-d. Hint three, the interval is empty when that candidate is end or greater than `(long)x+d`. Widen before arithmetic. Lower of x-d is an equally valid alternative, not an inferior algorithm.

Official outputs are two, two, one. The isolated harness checks 40007 cases: 40000 deterministic random pairs, three examples, maximum sizes, equality at d, just beyond d and zero distance. Its oracle checks every pair independently and verifies neither input changed.

## Local validation and exercises

Six new JUnit methods check every sorted array through length 7 over five integers, every subrange and eleven long thresholds against independent counts. Every trace checks decided-region invariants, shrinkage and comparison bounds. Tests add numeric extremes, empty ranges, maximum shapes, trace ownership, invalid inputs, independent adapter scans and 15000 random distance pairs. Isolated judges compile separately from repository code. No online acceptance is claimed.

Change 744 to return an index rather than wrap. Prove why one 1385 candidate is enough to establish that the whole interval is empty. Move the cast after subtraction and explain the generalized overflow risk. Show why 34 must check length before reading a boundary. Then read the [separate solutions](../solutions/upper-bound-744-34-and-1385.md).
