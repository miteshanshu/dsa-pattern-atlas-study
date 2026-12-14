# Prefix counting practice

[Hashing](../README.md) | [Repository](../../README.md) | [Main note](../notes/07-subarray-sum-equals-k.md)

![Diagram: prefix count practice](../diagrams/prefix-count-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["303: endpoints supplied<br/>Subtract two stored boundary sums"]
 B["560: unknown starts<br/>Count earlier matching prefixes"]
 C["1074: rectangles<br/>Fix row band; count column intervals"]
 A ~~~ B
 B ~~~ C
```

</details>

Current official statements, difficulty, public access and Java starters were checked on 26 November 2026. These are verified practice references with original local implementations, not online acceptance or personal-solving claims. Later matrix and prefix rows stay unfinished.

## Easy 303: Range Sum Query - Immutable

[Official problem](https://leetcode.com/problems/range-sum-query-immutable/) | [Original solution](../solutions/prefix-range-303.md)

The question supplies inclusive left and right boundaries for repeated queries on one fixed array. It asks for a sum, not a count of unknown boundaries. Input length is at most 10000, values are within -100000..100000, and at most 10000 queries occur. First hint: keep a leading zero boundary. Second hint: query [right+1]-query [left] removes the earlier prefix. Final hint: preprocess once in the constructor, not on every query. No frequency map is needed. The native class is NumArray with sumRange(int left, int right).

## Medium 560: Subarray Sum Equals K

[Official problem](https://leetcode.com/problems/subarray-sum-equals-k/) | [Existing original solution](../../problem-sets/subarray-sum-equals-k.md) | [New self-contained native class](../native/prefix-count-560/Solution.java)

Signed values and repeated zeros matter. Count every nonempty contiguous range at exact k. Length is at most 20000, values -1000..1000 and k has magnitude at most 10000000. First hint: express one range as a difference of boundary sums. Second hint: count earlier boundaries equal to current-k. Final hint: seed zero once, query before insertion and retain frequencies. The new ordinary signature is subarraySum(int [] nums, int k). The existing general Arrays library and solution stay byte-for-byte unchanged.

## Hard 1074: Number of Submatrices That Sum to Target

[Official problem](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/) | [Original solution](../solutions/submatrix-target-1074.md)

Count nonempty rectangles in a signed matrix of at most 100 rows and 100 columns, entries -1000..1000, target magnitude at most 100000000. A rectangle is identified by its four boundaries. First hint: fix a top and bottom row. Second hint: collapse that horizontal band into column totals. Final hint: count target-sum contiguous column intervals with a fresh prefix-frequency map for each band. The native signature is numSubmatrixSumTarget(int [][] matrix, int target). The implementation preserves the matrix and rejects invalid shapes and out-of-domain sizes/entries rather than silently relying on unbounded arithmetic.

## Validation route

Run `mvn -pl 04-arrays,08-hashing -am clean verify`. 303 tests compare every query on randomized snapshots with direct BigInteger sums and verify caller mutation cannot change stored results. 560 tests compare exhaustive signed arrays and full-int random inputs with direct BigInteger range sums, check the official maximum count and reject unrepresentable int answers. 1074 tests enumerate all tiny signed matrices and compare every direct rectangle's cell sum, plus random shapes and the 100 by 100 zero boundary.

The ordinary native classes compile independently. Their package adapters differ only by class, constructor and package names. Separate standalone harnesses enumerate direct ranges or rectangles rather than reusing the optimized prefix map as its own oracle.
