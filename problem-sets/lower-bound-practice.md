# Practise insertion, API transitions and successful suffix counts

[Main guide](../06-searching-algorithms/notes/05-lower-bound.md)

These official statements and Java signatures were checked on 24 November 2026. They are free problems. Two are Easy and one is Medium. No unrelated Hard problem is added merely to populate a difficulty list. [Separate original solutions](../solutions/lower-bound-35-278-and-2300.md) include ordinary standalone code and explain its assumptions.


![Diagram: Practise insertion, API transitions and successful suffix counts](diagrams/lower-bound-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["35: separate smaller values from insertion position"]
 N1["278: good versions form prefix, bad versions suffix"]
 N2["2300: sort a private potion copy"]
 N3["Positive spell makes product predicate monotonic"]
 N4["Find first qualifying coordinate in each domain"]
 N5["Return insertion index, version or suffix count"]
 N0 --> N1
 N1 --> N2
 N2 --> N3
 N3 --> N4
 N4 --> N5
```

</details>

## Easy: 35 Search Insert Position

[Official task](https://leetcode.com/problems/search-insert-position/). Input is a nonempty sorted array of distinct integers, length at most 10000, with values and target between minus 10000 and 10000. Return the matching index or its sorted insertion coordinate. Required runtime is logarithmic. The examples use `[1,3,5,6]` and targets five, two and seven, returning two, one and four.

The recognition clue is a coordinate separating values smaller than target from values at least target. First hint: the insertion answer may equal array length. Second: classify middle with greater-or-equal, not equality alone. Third: keep middle on true, skip it on false and return the converged coordinate. The generic library permits duplicates and emptiness, but this official statement does not. The checked wrapper validates that narrower domain and therefore adds linear validation work. The ordinary judge assumes valid official input.

## Easy: 278 First Bad Version

[Official task](https://leetcode.com/problems/first-bad-version/). Versions are numbered one through n. Every version after a bad version is bad, and at least one bad version exists. Bounds are `1 <= bad <= n <= 2^31-1`. The provided `isBadVersion` API is inherited from VersionControl. Examples are n five with first bad four, and n one with first bad one.

The boolean transition is explicit in the statement. First hint: search versions, not an allocated array. Second: minimise calls by halving the remaining candidates. Third: a closed candidate interval `[1,n]` can keep high equal to a bad midpoint and move low beyond a good midpoint. There is no need to represent n plus one in int. The generic wrapper uses zero-based virtual positions instead. A local stub checks API arguments and simulates a fixed first-bad version, but does not claim an online accepted submission.

## Medium: 2300 Successful Pairs of Spells and Potions

[Official task](https://leetcode.com/problems/successful-pairs-of-spells-and-potions/). Arrays are positive, each length at most 100000 and each value at most 100000. A pair succeeds if its product is at least success, where success is between one and 10^10. Return one count per original spell. Examples return `[4,0,3]` for spells `[5,1,3]`, potions `[1,2,3,4,5]`, success seven, and `[2,0,2]` for `[3,1,2]`, `[8,5,8]`, success sixteen.

First hint: fix one spell and order potion strengths. Second: positivity means every potion after the first successful one also succeeds. Third: lower-bound the long product predicate and count the suffix. Duplicate potions represent separate choices. Do not remove them. A private sorted copy preserves the input array. Cast one factor to long before multiplying, not after an overflowed int product. Floating-point division is unnecessary.

## Testing and revision

Compare small searches with a linear count of values below target. Check all-false, all-true and every possible transition position. For version search, simulate every bad boundary for small n and virtual maximum-int endpoints. For pairs, use an independent nested-loop product oracle on small arrays, then test maximum length and 10^10 products without running a quadratic maximum-size oracle.

Tests also cover ownership, original spell order, duplicates, invalid checked-wrapper inputs and empty generic selections. Unsorted or unstable fast inputs are outside the contract, not guaranteed exceptions. Explain that the official 35 query being practice does not complete Atlas 06.08. Mapped source coverage remains tied to this Lower Bound row.
