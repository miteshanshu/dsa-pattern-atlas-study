# String Reversal

[Strings](../README.md) | [Root](../../README.md)

## Topic introduction

Reversal maps item i to position n-1-i. The first question is what one item means. Reversing a char array moves individual UTF-16 units. Reversing decoded code points keeps each existing supplementary pair together. Neither operation promises to keep a displayed character together when it uses several code points.

Source row 05.02 names **Two Pointers** and **Stack**. Both are taught here on the same units before changing the unit contract. The [reversal pointer guide](../../patterns/string-reversal-two-pointers.md) proves finalized destinations. The [stack guide](../../patterns/stack-reversal-order.md) proves last-in-first-out order. Sorted-pair elimination is an existing but different pointer proof. This row does not complete palindrome checking, subsequence checking or later stack rows.

## Why this concept exists

An array already has every destination needed for its reversed form. Swapping symmetric endpoints uses that storage instead of creating a second array. A stack shows another reason order can reverse: the last item read becomes the first item removed. That is useful when items arrive only from the front, but storing every item costs space. I compare those costs only after making their outputs identical.

For a String, changing the reference does not mutate the input. A method returning a reversed String must construct a result. Calling an algorithm in-place because it swaps inside a temporary int array would hide that allocation.

## Prerequisites

Read [string traversal](01-string-traversal.md), [array reversal](../../04-arrays/notes/05-reverse-an-array.md) and [linear complexity](../../02-time-and-space-complexity/notes/07-linear-complexity-o-n.md). Know array aliases, UTF-16 pairs, half-open ranges and stack push/pop. A char stores one unit; a code point may require two units. An unpaired surrogate is permitted in a Java String even though it is not a Unicode scalar value.

## Core explanation: two finalized ends

Set left=0 and right=n-1. Before each body, every position before left and after right already has its reversed destination value. The unresolved interval is [left,right], and its values are still their original values. If left<right, save the left value, move right into left, then move the saved value into right. Both destinations are final. Move both indices inward.

At termination there are zero or one unresolved positions. An odd-length center maps to itself. No comparison of item values is needed, and sorting is not a precondition. Swapping all i with n-1-i for the whole array would undo each pair later. Stopping at left<right visits each pair once and avoids a pointless center swap.

The proof names the original input but the implementation does not allocate a saved original array. The same caller-owned array is changed, and every alias sees the result. The reusable methods reject null. Empty arrays need no special write: right=-1 makes the first guard false.

## Core explanation: stack order

Push the input units in increasing index order. After k pushes, the stack from top to bottom contains original[k-1] through original[0]. Once all n are stored, pop into indices 0 through n-1. Before the j-th pop, the output prefix already contains the last j original items in reverse order. The stack top is exactly original[n-1-j], so the next assignment extends that prefix.

All pushes finish before any array cell is overwritten. This keeps the original data available without an unread-suffix ownership proof, but it uses n stack entries. ArrayDeque implements the stack through push and pop at its front. Its stack operations are amortized constant time; boxing char or int values changes constants, not the linear bound. A queue with offer at one end and poll at the other would preserve input order instead.

## Core explanation: change the unit deliberately

reverseCodePoints decodes once using text.codePoints().toArray(), reverses that int array with the same endpoint algorithm, then creates a String from the reversed values. reverseCodePointsWithStack scans with codePointAt and advances by Character.charCount, pushes each decoded value, then appends popped values with appendCodePoint. Both methods reverse the same Java-decoded sequence.

A valid high/low pair becomes one supplementary value and stays encoded high then low in the result. An unpaired surrogate is treated as its own numeric value. Reversing a low surrogate followed by a high surrogate emits high then low, which becomes a pair in the new String. Therefore the resulting String's decoded sequence need not be a simple permutation of the input's decoded sequence on malformed UTF-16. Reversing twice is not guaranteed to recover such input. The [boundary examples](../../worked-examples/string-reversal-boundaries.md) show the exact units.

This policy is intentional, not a Unicode-validating or grapheme-aware service. For well-formed scalar-value strings, code-point reversal is an involution. For arbitrary char arrays, unit reversal is always an involution, but it may split pairs. Pick the promise the caller actually needs.

## Visual explanation

![Diagram: 02-string-reversal](../diagrams/02-string-reversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Mutable unit array<br/>left0, right n minus1"] --> B{"left less than right?"}
 B -->|No| F["Finish: caller array reversed<br/>center if any maps to itself"]
 B -->|Yes| C["Save left unit<br/>copy right unit to left"]
 C --> D["Copy saved unit to right<br/>both destinations now final"]
 D --> E["Increase left<br/>decrease right"]
 E --> B
```

</details>

[Editable source](../diagrams/02-string-reversal.mmd).

## Straightforward alternatives and what improves

Copying original[n-1-i] into a separate char array is a direct O(n)-time, O(n)-space baseline. Endpoint swapping removes that output buffer only when the caller permits mutation of the original array. Stack reversal still takes O(n) time but does not remove the O(n) storage. Immutable String concatenation in a loop can repeatedly copy a growing prefix and do quadratic total work. A StringBuilder collects output without that repeated immutable-prefix copy.

StringBuilder.reverse is a useful library alternative when its documented surrogate-aware behavior is the desired contract. It is not equivalent to swapping raw char units, and its handling of newly paired surrogates means it is not a universal double-reversal identity. A library call also does not teach why the pointer or stack version works, which is why both implementations remain explicit here.

## Java implementation

The complete [compiled class](../src/main/java/atlas/strings/StringReversal.java) follows. All four methods reject null. The array methods accept empty input, mutate the same array and return void. The String methods accept empty input and return a result without mutating the input. No normalization, case conversion or grapheme segmentation is performed.

```java
package atlas.strings;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/** Reversal with explicit units, mutation and workspace contracts. */
public final class StringReversal {
    private StringReversal() { }

    /** Reverses all UTF-16 units in the same array. May split surrogate pairs. */
    public static void reverseUnitsInPlace(char[] values) {
        Objects.requireNonNull(values, "values");
        for (int left = 0, right = values.length - 1; left < right; left++, right--) {
            char saved = values[left];
            values[left] = values[right];
            values[right] = saved;
        }
    }

    /** Same output/mutation as the pointer method, but with linear stack space. */
    public static void reverseUnitsWithStack(char[] values) {
        Objects.requireNonNull(values, "values");
        Deque<Character> stack = new ArrayDeque<>();
        for (char value : values) stack.push(value);
        for (int i = 0; i < values.length; i++) values[i] = stack.pop();
    }

    /** Reverses Java-decoded code points, not grapheme clusters. */
    public static String reverseCodePoints(String text) {
        Objects.requireNonNull(text, "text");
        int[] points = text.codePoints().toArray();
        for (int left = 0, right = points.length - 1; left < right; left++, right--) {
            int saved = points[left];
            points[left] = points[right];
            points[right] = saved;
        }
        return new String(points, 0, points.length);
    }

    /** Unpaired surrogates are individual numeric values and may re-pair in output. */
    public static String reverseCodePointsWithStack(String text) {
        Objects.requireNonNull(text, "text");
        Deque<Integer> stack = new ArrayDeque<>();
        for (int offset = 0; offset < text.length(); ) {
            int value = text.codePointAt(offset);
            stack.push(value);
            offset += Character.charCount(value);
        }
        StringBuilder output = new StringBuilder(text.length());
        while (!stack.isEmpty()) output.appendCodePoint(stack.pop());
        return output.toString();
    }
}
```

## Detailed dry run

For hello, left=0 and right=4 exchange h and o: o e l l h. Then left=1 and right=3 exchange e and l: o l l e h. The remaining center at2 is unchanged. There are floor(5/2)=2 swaps.

For the stack version, push h,e,l,l,o. The top-to-bottom order is o,l,l,e,h. Pop o into 0, l into 1, l into 2, e into 3 and h into 4. The output matches the pointer method, but all five items were stored before output began.

For A followed by U+1F600 followed by B, input units are0041,D83D,DE00,0042. Unit reversal gives0042,DE00,D83D,0041, splitting the pair. Code-point decoding gives0041,1F600,0042. Both point algorithms produce0042,1F600,0041 and encode0042,D83D,DE00,0041. There are four units but three decoded items.

## Correctness and termination

The endpoint invariant holds initially because both finalized regions are empty. A swap establishes the required destination values at left and right and leaves the strictly interior values untouched. Advancing the endpoints extends both finalized regions. Each body decreases the unresolved width by two, so it terminates. At exit every noncenter position is final, and a possible center is already its own destination.

For the stack, induction on pushes establishes the reverse order of the consumed prefix at the top. Induction on pops establishes the reversed output prefix. Exactly n pushes and n pops occur, and popping starts only after the stack has n items, so no pop uses an empty stack. The point variants apply these same proofs to decoded numeric values. Encoding caveats on malformed surrogates concern the representation of the result, not the stack ordering proof.

## Complexity analysis

Let n be the number of UTF-16 units and m the number of Java-decoded values. Unit pointers do floor(n/2) swaps: Theta(n) time for growing n and O(1) auxiliary space. Empty and singleton arrays take constant time. Unit stack reversal does n pushes and n pops, giving O(n) amortized time and O(n) auxiliary entries.

Code-point pointers decode n units, swap floor(m/2) pairs and encode n units. Time is O(n), with O(m) temporary numeric storage plus O(n) result storage. Since each decoded item occupies one or two units, m lies between ceiling(n/2) and n. The point-stack version also takes O(n) amortized time, O(m) stack entries and O(n) output storage. Neither String version is constant-space or in-place. All four methods must handle the whole input even when values repeat; this is not an early-exit search.

## Recognition, limits and alternatives

Choose endpoint swapping when arbitrary indexed access is available and mutation is allowed. Choose a stack to demonstrate LIFO reversal or when a forward-only item source must be buffered. It is not preferable for judge 344, whose O(1)-extra-memory requirement rejects a full stack. A linked list needs rewired links or a different traversal strategy; random-access array swaps do not transfer automatically.

Reversing words, reversing only letters and reversing grapheme clusters are different contracts. A combining mark may move before its base when code points are reversed. Emoji joined by U+200D can have their internal order reversed. Unicode text segmentation defines grapheme boundaries; implementing those boundaries is outside this row. Do not silently label code-point reversal as reversing visible characters.

## Edge cases and common mistakes

Check even and odd lengths, empty input, null, repeated values, supplementary pairs, lone surrogates and combining sequences. Saving the left value after overwriting it loses data. Moving only one endpoint breaks the destination pairing. Using a char stack in a code-point method splits pairs. Casting an int code point to char truncates supplementary values. Returning a new char array does not meet an in-place void judge signature. Declaring a temporary int array constant-space because the final swap loop uses two indices ignores the earlier decoding allocation.

## Practice problems

[Easy 344 Reverse String](../../problem-sets/string-reversal.md) has verified current metadata, increasing hints, an original proof and an independently compilable ordinary Java assembly. Only the constant-space char-array pointer method fits its full contract. Medium and Hard filler is not added to make headings look complete.

## Revision notes

Name the unit, mutation and workspace promise first. Endpoint swaps finalize two destinations. A stack reverses removal order but stores the input. Code points do not imply graphemes. Involution depends on the representation contract, especially when surrogates were initially unpaired.

## Interview questions

1. Why is left<right sufficient for odd and even arrays? Explain the fixed center.
2. Why does a stack produce the same unit output but fail judge 344? Separate output correctness from resource constraints.
3. Why can code-point reversal fail double reversal on malformed UTF-16? Trace low then high becoming a valid pair.
4. Why is the point-pointer method not O(1) auxiliary space? Count the decoded array before discussing swaps.
5. What must change to reverse user-perceived characters? State a segmentation policy before choosing data structures.

## Related concepts and sources

The [comparison](../../comparisons/string-reversal-contracts.md) separates units, ownership and space. [Worked boundaries](../../worked-examples/string-reversal-boundaries.md) retain traces. Later palindrome and word-transform rows need their own teaching and do not inherit completion from this prerequisite.

Primary references: Java 17 String, StringBuilder reverse, Character, ArrayDeque, Deque, [Unicode text segmentation](https://www.unicode.org/reports/tr29/) and [official 344](https://leetcode.com/problems/reverse-string/). Java specifications ground API behavior, Unicode grounds the grapheme limit, and the loop proofs and implementations here are original.
