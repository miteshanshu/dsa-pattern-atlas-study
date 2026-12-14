# 344: settle both destination positions with one swap

[Two pointers chapter](../README.md) | [Repository](../../README.md)

[Reverse String](https://leetcode.com/problems/reverse-string/) is Easy 344. The official input is a printable-ASCII char array of length 1 through 100000. Modify that same array in place with O(1) extra memory. The Java method returns void, so returning a different array does not fulfill the contract.

## Baseline and improvement

A detached char array with result[i]=input[n-1-i] gives the right sequence in O(n) time, but uses O(n) extra space and does not by itself modify the original array. Copying it back still violates the constant-extra-space requirement. Swapping opposite positions uses one temporary char. Start at 0, n-1, swap, then move both inward. An odd-length middle position needs no work.

Before each iteration, the prefix before left and suffix after right already contain their final reversed values. Swapping places each current endpoint into its final destination. Moving both pointers preserves that invariant. When left>=right, every position is final. There are floor(n/2) swaps, so time is O(n) and auxiliary space O(1). Empty and singleton arrays are accepted as extensions; null is rejected. The method intentionally mutates its input.

## Dry run and encoding contract

For hello, swap h, o to get oellh, then e, l to get olleh. The middle l remains. Hannah becomes hannaH. Case is preserved, not normalized. These are both official examples and are explicitly checked.

A Java char is a UTF-16 code unit. The official ASCII constraint makes this direct swap meaningful. With an arbitrary supplementary character, two code units could be separated by a naive reversal. This method does not claim to reverse Unicode grapheme clusters. The [main note](../notes/01-opposite-direction-two-pointers.md) uses integer arrays to keep the convergence proof separate from text encoding.

## Checks and mistakes

The standalone native assembly passes 30000 random ASCII-array queries against an independent index-mapped reverse, plus both official examples and empty/singleton boundaries. The packaged adapter runs the same contract under JUnit. These are local checks, not an online acceptance claim. Never build a StringBuilder reverse and call its allocation constant space. Do not swap while left<=right merely to add a redundant self-swap. Return to the [practice route](../problem-sets/convergence-practice.md) and explain why moving both endpoints is valid here but can miss a pair-sum answer.

## Visual contract

![Diagram: reverse-344](../diagrams/reverse-344.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Unresolved char interval] --> B{left below right?}
 B -->|No| C[Every destination is final]
 B -->|Yes| D[Save left char]
 D --> E[Put right char at left]
 E --> F[Put saved char at right]
 F --> G[Move both endpoints inward]
 G --> B
```

</details>

[Editable diagram](../diagrams/reverse-344.mmd)

## Exact native Java 17 class

```java
class Solution {
    public void reverseString(char[] s) {
        java.util.Objects.requireNonNull(s, "s");
        for (int left = 0, right = s.length - 1; left < right; left++, right--) {
            char old = s[left]; s[left] = s[right]; s[right] = old;
        }
    }
}
```
