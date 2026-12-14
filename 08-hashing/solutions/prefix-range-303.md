# 303: fixed-boundary prefix queries

[Hashing](../README.md) | [Repository](../../README.md) | [Practice](../problem-sets/prefix-count-practice.md) | [Official problem](https://leetcode.com/problems/range-sum-query-immutable/)

![Diagram: prefix range 303](../diagrams/prefix-range-303.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input -2, 0, 3, -5, 2, -1<br/>Store leading zero prefix"] --> B["Prefixes 0, -2, -2, 1, -4, -2, -3<br/>Query inclusive bounds 2 through 5"]
 B --> C["Read prefix at 6 and at 2<br/>Subtract -3 minus -2"]
 C --> D["Result -1<br/>No map or search needed"]
```

</details>

A frequency map would answer a question this problem never asks. Every query supplies both endpoints. I only need the sum between them. Precompute one prefix value per boundary, then subtract two values per query.

## Contract and baseline

NumArray receives a nonempty int array. Each sumRange(left, right) uses inclusive valid bounds. The official length is at most 10000 and each input magnitude at most 100000, so every correct result fits int. The local implementation rejects null and invalid query bounds. It also allows an empty snapshot as an extension, but that snapshot has no legal query. It stores a long prefix array, not the caller's mutable array.

A direct query loops from left to right and adds values, O(length) time per query. Repeating similar queries repeats the additions. Construction of that baseline can be constant work if it keeps the caller array, but a promised independent snapshot must copy it in O(n) time and storage. State the ownership contract when comparing costs.

## Construction and proof

Set prefix [0]=0. At construction step i, prefix [i+1]=prefix [i]+nums [i]. By induction prefix [r] sums exactly the first r items. The desired inclusive range is the first right+1 items with the first left items removed. Thus prefix [right+1]-prefix [left] is exactly the requested sum. Left zero requires no special branch.

For [-2, 0, 3,-5, 2,-1], prefixes are [0,-2,-2, 1,-4,-2,-3]. Query [0, 2] returns 1-0=1. Query [2, 5] returns -3-(-2)=-1. The full query returns -3. Changes to the original array after construction do not affect these values.

```java
import java.util.Objects;

class NumArray {
    private final long[] prefix;

    public NumArray(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        prefix = new long[Math.addExact(nums.length, 1)];
        for (int i = 0; i < nums.length; i++) prefix[i + 1] = prefix[i] + nums[i];
    }

    public int sumRange(int left, int right) {
        if (left < 0 || right < left || right >= prefix.length - 1) {
            throw new IndexOutOfBoundsException("invalid inclusive range");
        }
        return Math.toIntExact(prefix[right + 1] - prefix[left]);
    }
}
```

## Complexity and boundaries

Construction visits n values, Theta(n) time and Theta(n) storage. Each query performs fixed bound checks, two reads, one subtraction and checked conversion, O(1) time and auxiliary state. No hash assumption is involved. Prefix array length uses Math.addExact for n+1. Long accumulation avoids int overflow before the final checked result. An extended input can produce an unrepresentable int query, which raises ArithmeticException rather than wrapping.

Tests check every interval on randomized arrays with independent BigInteger additions, official examples, invalid ranges, null, caller mutation and wide intermediate sums. The [compiled adapter](../src/main/java/atlas/hashing/nativeadapters/PrefixRange303.java) matches the [native class](../native/prefix-range-303/NumArray.java) apart from packaging and the class/constructor name. No online acceptance is claimed.

Explain why right+1 is used, why the leading zero is necessary, and why prefix preprocessing is not a count of target-sum intervals. Continue with the [boundary-count note](../notes/07-subarray-sum-equals-k.md) only after those query endpoints are clear.
