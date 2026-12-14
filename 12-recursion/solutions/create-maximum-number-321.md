# Solution: Create Maximum Number (321)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 321](../diagrams/divide-and-conquer-solution-321.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Split k as i and k minus i"] --> B
 B["Largest i digits of the first array"] --> C
 C["Largest k minus i of the second"] --> D
 D["Merge: compare the whole rest on ties"] --> E
 E["Keep the best over all i"] --> F
 F["Return it"]
```

</details>

## Problem and contract

[Problem 321](https://leetcode.com/problems/create-maximum-number/) gives two arrays of digits and a number k, and asks for the largest number of k digits made from the digits of both, keeping the order of the digits that come from the same array. Official examples: 3 4 6 5 and 9 1 2 5 8 3 with k = 5 gives 9 8 6 5 3, 6 7 and 6 0 4 with k = 5 gives 6 7 6 0 4, and 3 9 and 8 9 with k = 3 gives 9 8 9. Official constraints: 1 to 500 digits in each array, digits from 0 to 9, and k from 1 to the total.

## Approach

The k digits come as i digits from the first array and k minus i from the second, so the call splits on i, from the larger of 0 and k minus the length of the second array to the smaller of k and the length of the first. For one value of i it solves two smaller problems. The largest subsequence of a given length from an array is taken with a stack: a digit that arrives removes smaller digits from the top while there are still digits to drop. The combine is a merge of the two subsequences. At each step it takes from the array whose rest is larger, which means it compares the whole rest of both sides, not only the front digit, so a tie is decided by the first difference after it. The largest result over all i is the answer. The argument that the merge is right is the known one for this problem, and the tests check it against a search over all subsequences.

## Native code

```java

/** Standalone solution: the k digits come as i digits from the first array and k - i from the second, so the call splits on i. For each i it solves two smaller problems, the largest subsequence of a given length from each array, and combines them by a merge that compares the rest of both sides when the front digits are equal. The best result over all i is the answer. */
public final class CreateMaximumNumber {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int m = nums1.length, n = nums2.length;
        int[] best = new int[k];
        for (int i = Math.max(0, k - n); i <= Math.min(k, m); i++) {
            int[] candidate = merge(pick(nums1, i), pick(nums2, k - i));
            if (compare(candidate, 0, best, 0) > 0) best = candidate;
        }
        return best;
    }

    private int[] pick(int[] nums, int length) {
        int[] stack = new int[length];
        int top = 0, drop = nums.length - length;
        for (int x : nums) {
            while (drop > 0 && top > 0 && stack[top - 1] < x) {
                top--;
                drop--;
            }
            if (top < length) {
                stack[top++] = x;
            } else {
                drop--;
            }
        }
        return stack;
    }

    private int[] merge(int[] a, int[] b) {
        int[] out = new int[a.length + b.length];
        int i = 0, j = 0;
        for (int k = 0; k < out.length; k++) out[k] = compare(a, i, b, j) >= 0 ? a[i++] : b[j++];
        return out;
    }

    private int compare(int[] a, int i, int[] b, int j) {
        while (i < a.length && j < b.length && a[i] == b[j]) {
            i++;
            j++;
        }
        if (j == b.length) return i < a.length ? 1 : 0;
        if (i == a.length) return -1;
        return Integer.compare(a[i], b[j]);
    }
}
```

## Complexity

At most 501 splits. For each split the picks take O(m + n) and the merge takes O(k) steps with comparisons of the rest, which is O(k squared) in the worst case of long runs of equal digits. That bound is an argument and not a measured time. Space O(k).

## What was tested

The official examples above, 800 random cases of up to 5 digits in each array against every pair of subsequences and every interleaving, 500 nines against 500 eights for k of 1000 and of 600, 200 random cases of up to 60 digits against a plain scan search over the splits and their symmetry under swapping the arrays, and a random case of 500 and 500 digits for the swap symmetry only, in the module tests, plus 6000 random cases of up to 5 digits from a separate harness (seed 1058) against the subset search. The case of 500 digits is not checked against a second method. No online verdict is claimed.

## Mistakes to avoid

- Comparing only the front digits in the merge, so a tie takes the wrong side.
- Trying only the split where both arrays give half of the digits.
- Taking a split with more digits than an array has.
- Choosing the largest digits without keeping their order.
- Taking the largest k digits of the merged arrays, which breaks the order rule.
