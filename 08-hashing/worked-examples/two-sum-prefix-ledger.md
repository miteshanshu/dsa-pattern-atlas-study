# Complement states, not just the final pair

![Diagram: two sum different witnesses](../diagrams/two-sum-different-witnesses.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Same values: 2, 3, 3, 4<br/>Target 6; alternative methods"]
 B["Prefix method<br/>Second 3 finds earlier 3<br/>Return indices 1 and 2"]
 C["Sorted boundary method<br/>2 plus 4 already matches<br/>Return indices 0 and 3"]

 A ~~~ B ~~~ C
```

</details>

[Two Sum](../notes/05-two-sum.md) | [Hashing](../README.md) | [Repository](../../README.md)

For values [4,1,1,5] and target 6, the prefix map is empty before index 0. Value 4 needs 2, which is absent, so store 4 at 0. At index 1, value 1 needs 5, absent, so store 1 at 1. At index 2, value 1 again needs 5. No match exists, and putIfAbsent retains the earlier 1 at index 1. At index 3, value 5 needs 1. The stored index is 1, giving (1,3). Index 2 was also usable, but is not the earliest first index promised by this library.

The map displayed here is a mathematical association, not a claim about HashMap iteration order. No iteration over the map decides the result. Every successful lookup points strictly into the earlier prefix.

## Alternative witnesses

For [2,3,3,4] and target 6, the prefix method stores 2 at 0, then 3 at 1. The next 3 asks for 3 and returns (1,2). A sorted copy contains (value,index) records (2,0),(3,1),(3,2),(4,3). Its first boundary sum is 2+4, so it returns (0,3). Both pairs use distinct original indices and satisfy the target.

This difference is deliberate. The scan and complement methods share a tie contract. The sorted-copy method promises any witness. Exact pair equality across all three would therefore be an invalid test requirement.

## Overflow trace

With two Integer.MAX_VALUE values and target -2, the true sum is 4294967294, not -2. At the first value the required complement is -2147483649, outside int range, so the map lookup is skipped. The current value is still inserted. At the second value the complement is again outside range and no answer is returned. Narrowing that complement would create a false equal key.

With Integer.MIN_VALUE and Integer.MAX_VALUE and target -1, the first value is retained. At the second value, long complement calculation gives Integer.MIN_VALUE exactly, so the pair (0,1) is found. Boundary handling must reject impossible matches without discarding real extreme pairs.

## Executed demo

The compiled TwoSumDemo prints these lines:

```text
prefix = Pair[firstIndex=1, secondIndex=2]
sorted copy = Pair[firstIndex=0, secondIndex=3]
one 3 reused = Optional.empty
wrapped sum rejected = Optional.empty
same average = true
```

The first two lines use [2,3,3,4] with target 6. The next line uses [3] with target 6. The overflow line uses two Integer.MAX_VALUE values with target -2. The final line uses [1,2,3,4,5,6,7,8] for the advanced same-average practice implementation. This is actual local output, not an online acceptance claim.

## Complementary half-subsets

For [1,2,3,4], n is 4 and total is 10. Transformed values n*x-total are [-6,-2,2,6]. Split the first two from the last two. A left subset containing only -6 needs a right sum of 6. That right subset contains one element, so their union selects original values 1 and 4. Its average is 2.5, matching the remaining values 2 and 3.

The empty left and empty right subsets also sum to zero, but cannot form one side. The complete left and complete right subsets sum to zero too, but leave the other side empty. The native practice solution preserves attainable right subset sizes per sum and removes those two forbidden combinations before accepting a match. A size collision must not erase another valid subset of the same sum.
