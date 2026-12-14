# Stable pivot groups 2161

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Task, reasoning and boundaries

The official Medium 2161 task requires less-than values first, pivot-equal values next and greater-than values last. It also requires original relative order within the less and greater groups. Length is 1..100000, values-1000000..1000000 and the pivot occurs. Return an int array. Ordinary swap DNF does not meet that stability promise.

A simple baseline gathers each class in a list, then joins them. It is linear but involves several growable allocations. The native implementation below instead counts less/equal sizes, allocates exactly one output int array, then fills the reserved intervals in encounter order. It does not modify nums and returns a fresh array. This is an implementation choice consistent with the judged value result, not an in-place claim.

For [9,12,5,10,14,3,10] around 10, less=3 and equal=2. The intervals are [0,3),[3,5),[5,7). Reading in original order writes 9,5,3 to the first interval;10,10 to the second;12,14 to the third. Output [9,5,3,10,10,12,14] matches the first official example. For [-3,4,3,2] around 2, output[-3,2,4,3] matches the second. Reversing 4 and 3 would violate the contract despite correct category order.

Each original value is placed exactly once. Counters reserve exactly enough cells for each disjoint group, so no write collides with another group. Within each group, a cursor only advances while original input is read forward. Hence order is stable and multiplicity is preserved. Counting and scattering are Theta(n) time. Fresh output costs Theta(n) storage. Other working state is constant. Full-int helper tests use direct comparisons rather than subtraction.

The [exact adapter](../src/main/java/atlas/twopointers/adapters/StablePivot2161.java) differs only by package/class wrapping. [Tests](../src/test/java/atlas/twopointers/ThreeClassPracticeTest.java) compare 10000 seeded full-int cases with independent three-list grouping and check input unchanged/fresh output. Pivots absent from the array are helper extensions, not official examples. No online verdict is claimed.

Do not use left and right fill from opposite directions unless the resulting within-group order has been proved. Do not confuse constant additional cursors with constant total storage. Cloning then applying DNF preserves original input but does not restore stable order in the clone. [Tagged proof](../worked-examples/flag-tagged-stability.md) | [Practice hints](../problem-sets/flag-boundary-practice.md).

## Complete standalone Java 17 source

```java
class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int less = 0, equal = 0;
        for (int value : nums) {
            if (value < pivot) less++;
            else if (value == pivot) equal++;
        }
        int[] out = new int[nums.length];
        int left = 0, middle = less, right = less + equal;
        for (int value : nums) {
            if (value < pivot) out[left++] = value;
            else if (value == pivot) out[middle++] = value;
            else out[right++] = value;
        }
        return out;
    }
}
```

![Diagram: stable pivot 2161](../diagrams/stable-pivot-scatter-2161.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original 9,12,5,10,14,3,10"] --> B["Count less 3 and equal 2"]
 B --> C["Reserve ranges<br/>less 0..3; equal 3..5; greater 5..7"]
 C --> D["Read original forward<br/>advance only the matching output cursor"]
 D --> E["9,5,3 | 10,10 | 12,14<br/>encounter order survives"]
```

</details>

[Editable diagram](../diagrams/stable-pivot-scatter-2161.mmd) | [SVG](../diagrams/stable-pivot-scatter-2161.svg)
