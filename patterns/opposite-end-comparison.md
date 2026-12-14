# Opposite-End Comparison

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Pass two indices as parameters, one for each end of a range. A call compares or relates the two end items, and if they agree it calls itself on the range between them. A range of at most one item is the base case, and a failed comparison is a second stop. The method is correct by induction: a range is acceptable exactly when its two ends agree and the range between them is acceptable, and the call on the shorter range answers that. The calls stop because each range is shorter than its caller's.

## Recognition clues, uses and preconditions

Choose this when a task asks whether a sequence equals its reverse, when mirror positions must match, or when a mirror must be written from one half. A text or an array of up to a few thousand items is the usual input. The preconditions are two indices that move toward each other, a stop test `left >= right` that covers odd and even lengths, and a range short enough for the stack, because the depth is half the length, or the full length when some items are skipped. If the task needs the answer for every substring instead of one range, a table is needed and this pattern is not enough.

## Implementation contract

The template tests a text and an array, tests a text while ignoring items that are not letters or digits, finds the first mismatch, records the comparisons in order and counts the calls, for a length from 0 to 2000. It rejects other lengths with an `IllegalArgumentException`. Each method has the same shape: reject a bad input, stop true when `left >= right`, stop false when the two items differ, and call on `left + 1` and `right - 1`.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: opposite-end comparison keeps a left index and a right index as parameters, compares the two end items, and calls itself on the range between them only while the ends agree. */
public final class OppositeEndComparisonTemplate {
    /** The largest length accepted, so the call chain of at most that length stays shallow. */
    public static final int MAX_LENGTH = 2000;

    private OppositeEndComparisonTemplate() { }

    /** True when the text reads the same from both ends. */
    public static boolean isPalindrome(String text) {
        checkLength(text.length());
        return same(text, 0, text.length() - 1);
    }

    private static boolean same(String s, int left, int right) {
        if (left >= right) return true;
        if (s.charAt(left) != s.charAt(right)) return false;
        return same(s, left + 1, right - 1);
    }

    /** True when the array reads the same from both ends. */
    public static boolean isPalindrome(int[] values) {
        checkLength(values.length);
        return same(values, 0, values.length - 1);
    }

    private static boolean same(int[] a, int left, int right) {
        if (left >= right) return true;
        if (a[left] != a[right]) return false;
        return same(a, left + 1, right - 1);
    }

    /** True when the letters and digits of the text read the same from both ends, ignoring case and every other character. */
    public static boolean isPalindromeIgnoringOthers(String text) {
        checkLength(text.length());
        return cleaned(text, 0, text.length() - 1);
    }

    private static boolean cleaned(String s, int left, int right) {
        if (left >= right) return true;
        if (!Character.isLetterOrDigit(s.charAt(left))) return cleaned(s, left + 1, right);
        if (!Character.isLetterOrDigit(s.charAt(right))) return cleaned(s, left, right - 1);
        if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) return false;
        return cleaned(s, left + 1, right - 1);
    }

    /** The first pair of positions whose items differ, as "mismatch i j", or "none" for a palindrome. */
    public static String firstMismatch(String text) {
        checkLength(text.length());
        return mismatch(text, 0, text.length() - 1);
    }

    private static String mismatch(String s, int left, int right) {
        if (left >= right) return "none";
        if (s.charAt(left) != s.charAt(right)) return "mismatch " + left + " " + right;
        return mismatch(s, left + 1, right - 1);
    }

    /** The comparisons the recursion makes, as "compare i j", ending with the first one that fails. */
    public static List<String> compareTrace(String text) {
        checkLength(text.length());
        List<String> events = new ArrayList<>();
        trace(text, 0, text.length() - 1, events);
        return events;
    }

    private static void trace(String s, int left, int right, List<String> events) {
        if (left >= right) return;
        events.add("compare " + left + " " + right);
        if (s.charAt(left) != s.charAt(right)) return;
        trace(s, left + 1, right - 1, events);
    }

    /** The calls the recursion makes on a palindrome of a length: one for each comparison and one that stops. */
    public static int callCount(int length) {
        checkLength(length);
        return length / 2 + 1;
    }

    private static void checkLength(int length) {
        if (length < 0 || length > MAX_LENGTH) throw new IllegalArgumentException("length must be from 0 to " + MAX_LENGTH);
    }
}
```

## Cost and limits

A palindrome of `n` items makes `n / 2` comparisons and `n / 2 + 1` calls, so time is O(n). The stack holds all the waiting calls, and Java does not remove tail calls. A very long range overflows the stack, so use a loop with two indices for a large input. The loop does the same comparisons with constant extra space. If a comparison fails, the recursion stops at that pair, so time is proportional to the pairs read.

![Diagram: the pattern](../12-recursion/diagrams/palindrome-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two indices: left and right"] --> B
 B["Stop true when left >= right"] --> C
 C["Stop false when the ends differ"] --> D
 D["Call on left + 1 and right - 1"] --> E
 E["Return the inner answer"]
```

</details>

## Where it is used

The lesson [Palindrome Recursion](../12-recursion/notes/06-palindrome-recursion.md) walks the proof, the contract and the mistakes, and practices the template on problems 1332, 1328 and 564. The earlier [Two-Pointer Recursion](two-pointer-recursion.md) guide swaps the two end items where this guide compares them, and the [palindrome matched frontiers guide](palindrome-matched-frontiers.md) covers a related loop form.
