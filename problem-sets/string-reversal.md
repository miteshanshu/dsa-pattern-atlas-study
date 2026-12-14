# String reversal practice

[Lesson](../05-strings/notes/02-string-reversal.md) | [Strings](../05-strings/README.md) | [Root](../README.md)

## Easy: 344 Reverse String

[Official problem](https://leetcode.com/problems/reverse-string/) was checked on 24 November 2026: Easy, not paid-only. Java's ordinary signature is public void reverseString(char[] s). The input has 1 through 100000 printable ASCII characters. Modify that same array in place with O(1) extra memory. ASCII means each item fits one UTF-16 unit, so a char-array pointer solution matches the intended item contract.

### Why this pattern fits

The required destination of index i is length-1-i. An exchange finalizes two positions. No ordering assumption or value comparison is needed. A stack reverses the output order too, but storing every item violates the problem's space requirement. It is a useful comparison, not the submitted approach.

### Increasing hints

1. Find the destination of the first and last items.
2. Exchange them without losing the first value, then ignore those finalized positions.
3. Keep endpoints left=0,right=length-1; continue only while left<right and move both after each swap.

### Original implementation and proof

The repository adapter below delegates to the compiled constant-space pointer method. The [ordinary assembly](../05-strings/judge/string-reversal-344/Solution.java) has no package and compiles on its own. The repository [adapter](../05-strings/src/main/java/atlas/strings/ReverseStringJudge.java) delegates to the tested class. No online acceptance or personal solved claim is made.

```java
package atlas.strings;

/** The ordinary judge supplies printable ASCII, so one char is one symbol. */
public final class ReverseStringJudge {
    public void reverseString(char[] s) {
        StringReversal.reverseUnitsInPlace(s);
    }
}
```

Before each swap, positions outside the endpoints already hold their reversed values; the interior remains original. Saving the left value lets the exchange establish both destinations without loss. Moving inward preserves the invariant. The unresolved width drops by two, so the loop terminates. At most one center remains and it maps to itself. There are floor(n/2) swaps, giving O(n) time and O(1) auxiliary space. The method returns nothing and the caller's array contains the result.

### Official examples and visual check

Example 1: h,e,l,l,o becomes o,l,l,e,h. Example 2: H,a,n,n,a,h becomes h,a,n,n,a,H. The latter preserves case, it does not lowercase the H. Both ordinary examples are checked locally. The reusable library additionally accepts empty arrays and rejects null; those are outside the judge's guaranteed valid inputs.

![Diagram: string-reversal-practice](../diagrams/string-reversal-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Judge344<br/>mutable printable ASCII array"] --> B["Need void reverseString char array<br/>and constant extra space"]
 B --> C["Pair endpoints once<br/>save, exchange, move inward"]
 C --> D["hello becomes olleh<br/>Hannah becomes hannaH"]
 B --> E["Reject full stack for submission<br/>correct order but linear storage"]
```

</details>

[Editable source](../diagrams/string-reversal-practice.mmd).

## Medium and Hard

No unrelated problems are added to fill difficulty headings. Reversing words, palindrome testing and other transformations have different contracts and retain their own later source rows. Use the [boundary traces](../worked-examples/string-reversal-boundaries.md) to test unit assumptions beyond the judge's ASCII domain, without misrepresenting those extensions as judge requirements.
