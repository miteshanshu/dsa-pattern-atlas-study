# Two-Pointer Recursion

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Pass two indices as parameters, one for each end of a range. A call does the work for the two end positions, moves both indices inward, and calls itself on the range between them. A call for a range of at most one cell is the base case. The method is correct by induction: the call on the shorter range does its part right, and the work at the two ends does the part that belongs to the ends. The calls stop because each call makes the range two cells shorter.

## Recognition clues, uses and preconditions

Choose this when a task pairs the first cell with the last, the second with the second to last, and so on. Reversing an array or a text, reversing a part of an array, and flipping a row are direct cases. Comparing the two ends of a text is the same shape. The preconditions are two indices that move toward each other, a stop test of `left >= right` that covers both odd and even lengths, and a range short enough for the stack, because the depth is half the length. If the work at each end differs by case, the moves of the two indices change, but the shape stays.

## Implementation contract

The template reverses an array into a copy, reverses only a range, reverses a text, records the swaps in order and counts the calls, for a length from 0 to 2000. It rejects lengths and ranges outside the limits with an `IllegalArgumentException`. Each method has the same shape: reject a bad input, stop when `left >= right`, do the work at the two ends, and call on `left + 1` and `right - 1`.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Template: two-pointer recursion keeps a left index and a right index as parameters, handles both ends in one step, and calls itself on the range between them. */
public final class TwoPointerRecursionTemplate {
    /** The largest length accepted, so the call chain of about half that length stays shallow. */
    public static final int MAX_LENGTH = 2000;

    private TwoPointerRecursionTemplate() { }

    /** A reversed copy of the array: the two end cells are swapped, then the call moves both indices inward. */
    public static int[] reversed(int[] values) {
        checkLength(values.length);
        int[] copy = Arrays.copyOf(values, values.length);
        swapInward(copy, 0, copy.length - 1);
        return copy;
    }

    private static void swapInward(int[] a, int left, int right) {
        if (left >= right) return;
        int held = a[left];
        a[left] = a[right];
        a[right] = held;
        swapInward(a, left + 1, right - 1);
    }

    /** A copy with only positions from to to (both included) reversed. */
    public static int[] reversedRange(int[] values, int from, int to) {
        checkLength(values.length);
        if (from < 0 || to >= values.length || from > to + 1) throw new IllegalArgumentException("range must lie inside the array");
        int[] copy = Arrays.copyOf(values, values.length);
        swapInward(copy, from, to);
        return copy;
    }

    /** A reversed copy of the text. */
    public static String reversedText(String text) {
        checkLength(text.length());
        char[] chars = text.toCharArray();
        swapChars(chars, 0, chars.length - 1);
        return new String(chars);
    }

    private static void swapChars(char[] a, int left, int right) {
        if (left >= right) return;
        char held = a[left];
        a[left] = a[right];
        a[right] = held;
        swapChars(a, left + 1, right - 1);
    }

    /** The swaps the recursion makes for a length, as "swap i j" in the order they happen. */
    public static List<String> swapTrace(int length) {
        checkLength(length);
        List<String> events = new ArrayList<>();
        trace(0, length - 1, events);
        return events;
    }

    private static void trace(int left, int right, List<String> events) {
        if (left >= right) return;
        events.add("swap " + left + " " + right);
        trace(left + 1, right - 1, events);
    }

    /** The calls the recursion makes for a length: one for each swap and one that stops. */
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

A range of `n` cells makes `n / 2 + 1` calls, one step each, so time is O(n). The stack holds all the waiting calls, which is `n / 2 + 1`, and Java does not remove tail calls. A very long range overflows the stack, so use a loop with two indices for a large input. The loop does the same steps with constant extra memory.

![Diagram: the pattern](../12-recursion/diagrams/reverse-array-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two indices: left and right"] --> B
 B["Stop when left >= right"] --> C
 C["Work at the two end positions"] --> D
 D["Call on left + 1 and right - 1"] --> E
 E["Return to the caller"]
```

</details>

## Where it is used

The lesson [Reverse Array Recursively](../12-recursion/notes/05-reverse-array-recursively.md) walks the proof, the contract and the mistakes, and practices the template on problems 832, 1190 and 546. The earlier [Pre-Order and Post-Order Execution](pre-order-post-order-execution.md) guide covers the order of work around one call, and the [Linear Recursion](linear-recursion.md) guide covers a single chain of calls. The [chapter README](../12-recursion/README.md) lists the order of the lessons in the chapter.
