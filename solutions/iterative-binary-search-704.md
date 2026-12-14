# A half-open loop can still return only exact matches

[Repository](../README.md) · [Practice](../problem-sets/iterative-binary-search-practice.md) · [Iterative search](../06-searching-algorithms/notes/03-iterative-binary-search.md)

For [704 Binary Search](https://leetcode.com/problems/binary-search/), I keep candidate indices in [left,right), initially the whole ascending array. The exclusive right boundary can equal nums.length without being read. The loop returns only after equality, or returns -1 after candidates become empty.

## Why each update is legal

When nums[center]>target, every index at or after center is too large. Set right=center. This excludes center itself because right is excluded. When nums[center]<target, every index through center is too small. Set left=center+1. Equality returns center directly. No later iteration is needed after a match.

![Diagram: Successful half-open transitions](diagrams/iterative-binary-search-704.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
%%{init: {"themeVariables":{"fontSize":"24px"},"flowchart":{"padding":24,"wrappingWidth":320}}}%%
flowchart TD
 A["Target 9 in -1,0,3,5,9,12
Candidates 0 through 5"] --> B["Half-open 0,6
center 3 stores 5
left becomes 4"]
 B --> C["Half-open 4,6
center 5 stores 12
right becomes 5"]
 C --> D["Half-open 4,5
center 4 stores 9
Return 4"]
 D --> E["Original index preserved
No sorting or mutation"]
```

</details>

If a target exists, its index remains in the candidates after every failed probe. Initially all indices are included. The sorted order justifies both discarded sides. Each failure leaves fewer candidates, at most half as many, so the loop must stop. If it stops without equality, the empty interval and the invariant prove no matching index exists.

## Original standalone Java

[Solution.java](../06-searching-algorithms/judge/iterative-binary-search/Solution.java) is compiled separately in the local judge check. Its complete source is:

```java
class Solution {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length;
        while (left < right) {
            int center = left + (right - left) / 2;
            if (nums[center] == target) return center;
            if (nums[center] > target) right = center;
            else left = center + 1;
        }
        return -1;
    }
}
```

For [-1,0,3,5,9,12] and target 9, the sequence is (left 0,right 6,center 3, value 5), then (4,6,5,12), then (4,5,4,9). It returns 4. For a singleton containing 3 and target 2, center 0 is too large, right becomes 0 and the loop returns -1. Using left<=right with this exclusive boundary would incorrectly try to read an empty range.

## Cost and ownership

The loop performs at most floor(log2 n)+1 probes for n>0, uses a fixed number of integer locals and never changes nums. Worst-case time is O(log(n+1)); auxiliary space is O(1). Best case is one probe. An equality comparison followed by a directional comparison still counts as one midpoint probe here, not one primitive Java comparison.

The official domain supplies ascending unique values and a nonempty array. The independent core also happens to return -1 on empty input, but it is not an input-validation API. [The checked wrapper](../06-searching-algorithms/src/main/java/atlas/searching/IterativeBinarySearchJudge.java) validates every official value, uniqueness, order, length and target range before invoking the generic closed implementation. Its O(n) validation is deliberately separate from the logarithmic standalone solution.

## Bugs worth testing

Do not return left as a fabricated match when the loop ends. Do not write right=center -1 with this exclusive-boundary proof. That can discard an additional unchecked index. Do not use left=center after a too-small comparison, which may leave the interval unchanged. Do not sort the caller to force the precondition. Midpoint arithmetic tests near Integer.MAX_VALUE demonstrate arithmetic safety without pretending to allocate an enormous array.

Local checks establish behavior on their enumerated domain and boundary cases. They do not claim an online accepted verdict. A first or last duplicate is a different output contract and remains outside this solution.
