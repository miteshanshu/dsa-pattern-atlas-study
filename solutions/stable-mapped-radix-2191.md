# Stable Original Numbers under Mapped Keys

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## Sort keys while returning payloads

[Official Medium 2191](https://leetcode.com/problems/sort-the-jumbled-numbers/) provides a digit permutation and numbers below 1e9. It asks for original numbers ordered by mapped numeric values. Equal mapped values must keep original order. This makes stability visible even when the original numbers differ.

![Diagram: stable-mapped-radix-2191](../07-sorting-algorithms/diagrams/stable-mapped-radix-2191.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original: 991, 338, 38"] --> B["Mapped keys: 669, 7, 7"]
 B --> C["Stable original-index order: 1, 2, 0"]
 C --> D["Gather originals: 338, 38, 991"]
 D --> E["Mapped 7 tie keeps original 338 before 38"]
```

</details>

The direct alternative computes `(mappedValue,originalIndex,originalNumber)` records and comparison-sorts by the first two fields in O(n log n) time after digit conversion. A stable comparison sort can omit the explicit index tie break, but its stability must be part of the contract. Our approach instead stable-radix-orders original indices using the mapped keys.

Mapping `[8,9,4,0,2,1,3,5,7,6]` changes 991 to 669, 338 to 007 and 38 to 07. Both 007 and 07 mean numeric 7, so the output is 338, 38, 991. Returning 7, 7, 669 would lose original payloads. Reversing 338 and 38 would break the required stable tie order.

## Construct numeric keys safely

Read decimal digits from right to left and add the mapped digit at its current decimal place. Use a do/while so zero contributes mapping[0], not an empty representation. Leading zeros naturally contribute nothing to the numeric result. Since each original is below 1e9, at most nine digits are processed. Each mapped key remains below 1e9; the final place multiplication reaches 1e9, still inside int. This argument would need revision for unrestricted signed or longer inputs.

## Complete native class

```java
class Solution {
    public int[] sortJumbled(int[] mapping, int[] nums) {
        int[] keys = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int remaining = nums[i], place = 1, key = 0;
            // Zero has one decimal digit, not an empty representation.
            do {
                key += mapping[remaining % 10] * place;
                remaining /= 10; place *= 10;
            } while (remaining != 0);
            keys[i] = key;
        }
        int[] indices = order(keys), result = new int[nums.length];
        for (int i = 0; i < result.length; i++) result[i] = nums[indices[i]];
        return result;
    }
    private int[] order(int[] keys) {
        int[] indices = new int[keys.length], buffer = new int[keys.length];
        for (int i = 0; i < indices.length; i++) indices[i] = i;
        for (int shift = 0; shift < 32; shift += 8) {
            int[] cursor = new int[256];
            for (int i : indices) cursor[((keys[i] ^ Integer.MIN_VALUE) >>> shift) & 255]++;
            int start = 0;
            for (int d = 0; d < 256; d++) { int count = cursor[d]; cursor[d] = start; start += count; }
            for (int i : indices) buffer[cursor[((keys[i] ^ Integer.MIN_VALUE) >>> shift) & 255]++] = i;
            int[] swap = indices; indices = buffer; buffer = swap;
        }
        return indices;
    }
}
```

## Proof

Digit conversion gives exactly the numeric mapped value described by the statement. The four stable byte passes return original indices ordered by that key. Every equal-key occurrence preserves its current order on every pass, hence original order after all passes. Gathering nums at those indices returns unchanged payloads, each once. The mapping and input arrays remain unchanged.

## Costs and edge cases

With L total decimal digits, conversion takes O(L), followed by O(4(n+256)) radix work and O(n) gathering. Under the nine-digit bound this is linear with fixed overhead. Key, index, buffer and result arrays use O(n+256) storage. Zero, all-zero mapped keys, leading zeros, duplicate numbers and distinct numbers with equal mapped keys are relevant boundaries.

Two official examples and 12000 seeded cases pass an independent oracle that maps decimal strings left-to-right and sorts indices by mapped long values and original positions. The 30000-number boundary also passes. The [adapter](../07-sorting-algorithms/src/main/java/atlas/sorting/adapters/mappedradix/Solution.java) has the same method bodies. These are local checks, not an online submission. Return to [practice](../problem-sets/radix-stable-digits-practice.md).
