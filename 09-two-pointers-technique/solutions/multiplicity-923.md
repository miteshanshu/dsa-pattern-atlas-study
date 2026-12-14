# A matching value pair can own many occurrence pairs

[Two pointers](../README.md) | [Repository](../../README.md)

[Medium 923 3Sum With Multiplicity](https://leetcode.com/problems/3sum-with-multiplicity/) asks for the number of i&lt;j&lt;k with arr[i]+arr[j]+arr[k]=target, modulo 1000000007. Length is 3 through 3000, values 0 through 100 and target 0 through 300. Duplicate positions count separately. The native method clones input before sorting and returns an int residue.

## Baseline and fixed-anchor reduction

Enumerate all position triples in cubic time and increment for each match. This establishes the occurrence contract. A small fixed domain also permits frequency-combination algorithms; those are valid alternatives. The implementation below uses sorted occurrence positions to exercise the source's fixed-anchor two-pointer mapping directly.

For every anchor position, start the suffix endpoints anew. Do not skip equal anchors. Strict comparisons retire an impossible left row or right column. At equality, if endpoint values differ, count their equal-value runs and add the product. Each low-run occurrence can pair with each high-run occurrence, and the runs are disjoint. Consume both runs and continue. If values coincide, every remaining suffix position has that value; choose any two and finish the anchor.

## Correctness

Every original occurrence triple maps bijectively to one sorted occurrence triple. Its earliest sorted position chooses exactly one anchor. Strict monotone retirement cannot remove its pair unless impossible. An unequal matching run product credits every matching occurrence pair once. An all-equal suffix credits choose(width,2), not width squared. Run consumption removes only pairs with already-credited endpoint values. Equal anchors are retained because they own different occurrence triples. This proves completeness and uniqueness for position counts, not unique value output.

Modulo reduction after each block is valid because addition preserves residues. Local run products fit long: n&lt;=3000, so even the whole count choose(3000,3)=4495501000 fits long. It does not fit int. Sum is at most 300 and fits int under these official bounds; the general library widens full-int inputs separately.

## Official dry runs

For [1,1,2,2,2,2], target 5, each of the two 1 anchors owns choose(4,2)=6 suffix pairs. Total 12. For [1,1,2,2,3,3,4,4,5,5], target 8, the value patterns contribute 8 for (1,2,5),8 for (1,3,4),2 for (2,2,4) and 2 for (2,3,3), total 20. For [2,1,3], target 6, there is one occurrence triple.

## Complete native Java

```java
import java.util.Arrays;

class Solution {
    public int threeSumMulti(int[] arr, int target) {
        int[] a = arr.clone();
        Arrays.sort(a);
        long count = 0, mod = 1000000007L;
        for (int anchor = 0; anchor < a.length-2; anchor++) {
            int left = anchor+1, right = a.length-1;
            while (left < right) {
                int sum = a[anchor]+a[left]+a[right];
                if (sum < target) left++;
                else if (sum > target) right--;
                else if (a[left] == a[right]) {
                    long width = right-left+1L;
                    count = (count + width*(width-1)/2) % mod;
                    break;
                } else {
                    int lo = a[left], hi = a[right];
                    long lc = 0, rc = 0;
                    while (left <= right && a[left] == lo) { lc++; left++; }
                    while (left <= right && a[right] == hi) { rc++; right--; }
                    count = (count + lc*rc) % mod;
                }
            }
        }
        return (int) count;
    }
}
```

## Costs, boundaries and validation

Cloning is Theta(n), sorting O(n log n), and every anchor makes O(n) pointer moves. Worst total time is O(n squared), auxiliary storage O(n+S_sort(n)), returned scalar O(1). The method is nonmutating, not in-place. Each count is reduced modulo the official constant.

All-equal data, repeated anchors, unequal run lengths, no match and 3000 equal zeros are covered. Never skip equal anchors, use int for count products or count both pair orders. All three official examples and 30000 independent cubic queries pass. The maximum equal case checks 4495501000 mod 1000000007. No online acceptance is claimed. Compare the [exact BigInteger library](../src/main/java/atlas/twopointers/FixedAnchorTriples.java), [duplicate contracts](../comparisons/triple-output-and-duplicate-rules.md) and [practice hints](../problem-sets/fixed-anchor-triples-practice.md).

![Diagram: multiplicity-923](../diagrams/multiplicity-923.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Exact matching suffix"] --> B{"Endpoint values equal?"}
 B -->|Yes| C["w positions: add choose w,2"]
 C --> D["Finish this anchor"]
 B -->|No| E["Count low and high runs"]
 E --> F["Add run-length product"]
 F --> G["Continue between runs"]
```

</details>

[Editable diagram](../diagrams/multiplicity-923.mmd).
