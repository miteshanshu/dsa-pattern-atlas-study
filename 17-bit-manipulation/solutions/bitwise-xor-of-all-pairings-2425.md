[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 2425. Bitwise XOR of All Pairings

## What the problem asks

Two arrays are given, and the question is the XOR of every pairing of one value from each array.

The official contract is at https://leetcode.com/problems/bitwise-xor-of-all-pairings/ and its examples answer `13` and `0`.

## Three hints, in order

- A value from the first array appears once per value of the second, so it appears the second array's length times.
- An even number of appearances cancels, so the first array contributes only when the second has an odd length.
- The second array contributes only when the first has an odd length, and the answer is the XOR of the arrays that contribute.

## The solution

```java
    public static int xorAllNums(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null) {
            throw new IllegalArgumentException("both arrays are required");
        }
        int answer = 0;
        if (nums2.length % 2 == 1) {
            for (int value : nums1) {
                answer ^= value;
            }
        }
        if (nums1.length % 2 == 1) {
            for (int value : nums2) {
                answer ^= value;
            }
        }
        return answer;
    }
}
```

The whole problem is the parity of the two lengths. When both are even nothing contributes and the answer is zero; when one is odd the other array's values are XOR-ed once each, which is one pass over the array that matters.

## What it costs

- One pass over the array with the odd length, or none when both are even.
- One number of memory, so constant space.
- The pairings themselves are never written, which is what keeps the cost linear rather than quadratic.

## What the tests check

- Both official examples, which answer 13 and 0.
- One value against one, two against one, one against two, and an empty first array.
- A missing array, refused.
- The agreement with a written-out pairing on five hundred random arrays.

![Diagram: even counts cancel, xor the odd ones](../diagrams/tg-solution-2425.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count how often each value appears"]
 A --> B["An even count cancels"]
 B --> C["Xor the odd ones"]
```

</details>
