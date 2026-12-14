# 27: commit the retained values into the consumed prefix

[Two pointers chapter](../README.md) | [Repository](../../README.md)

[Remove Element](https://leetcode.com/problems/remove-element/) is Easy 27. Given nums and val, modify nums so its first k cells contain all values not equal to val, then return k. Order may change and the remaining cells are ignored. The official input has 0 through 100 values, each 0 through 50, and val 0 through 100. Our stable method also works with any int payload.

## Baseline, recognition and improvement

Repeatedly deleting a match by shifting its suffix uses O(1) auxiliary space but O(n squared) worst-case time. Recheck the deletion index, because another unread value moved there. A fresh output buffer scans in O(n) time, but needs O(n) extra memory if copied back into nums. A reader and writer avoid both repeated shifts and the buffer.

Before read,[0, write) is the retained subsequence of original [0, read). write<=read and unread input is intact. Reject a matching value by advancing read alone. Otherwise copy nums[read] into nums[write], advance write, then continue. The copy never touches a later unread position. Appending retained values in encounter order proves stability. When read reaches n, the prefix contains exactly the required multiset and write is k. This stronger ordered result satisfies the judge's weaker unordered contract.

The algorithm performs n reads and at most n assignments, so time is O(n) and auxiliary space O(1). It returns an int, not a new array. Sorting the result would add work that is not needed. A swap-with-last approach is another valid unordered solution, but it uses a different unresolved-region invariant and does not preserve encounter order.

## Both official examples

For[3, 2, 2, 3], remove 3. Skip 3, copy 2 to slot 0, copy 2 to slot 1, skip 3. Return 2 with prefix[2, 2]. For[0, 1, 2, 2, 3, 0, 4, 2], remove 2. The stable prefix is[0, 1, 3, 0, 4], length 5. The statement shows another valid order,[0, 1, 4, 0, 3]. These are equally acceptable to its judge; our tests deliberately check our stated stronger stable contract, not an arbitrary reference permutation.

Empty input returns 0. If every value matches, k=0. If no value matches, k=n. Input is intentionally modified, and stale tail cells must not be treated as more retained output. The native method follows official nonnull input; the separate [core](../src/main/java/atlas/twopointers/ForwardPointers.java) explicitly rejects null.

## Checks and revision

The separately compiled native Solution passes 30000 independent filtering queries plus both official examples and boundaries. The exact packaged adapter runs under JUnit. These are local checks, not an online acceptance or personal solved claim. Common bugs are advancing write on rejection, copying from write instead of read, and returning read rather than the committed length.

Explain why overwriting a processed rejected cell is safe, why duplicate retained values remain, and what the caller is allowed to inspect. Return to the [practice route](../problem-sets/forward-practice.md) before trying whole-run emission.

## Visual contract

![Diagram: remove-27](../diagrams/remove-27.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A{More input?} -->|No| F[Return write]
 A -->|Yes| B{Value differs?}
 B -->|Yes| C[Copy to write]
 C --> D[Advance write]
 B -->|No| E[Advance read]
 D --> E
 E --> A
```

</details>

[Editable diagram file](../diagrams/remove-27.mmd)

## Exact native Java 17 class

```java
class Solution {
    public int removeElement(int[] nums, int val) {
        int write = 0;
        for (int read = 0; read < nums.length; read++)
            if (nums[read] != val) nums[write++] = nums[read];
        return write;
    }
}
```
