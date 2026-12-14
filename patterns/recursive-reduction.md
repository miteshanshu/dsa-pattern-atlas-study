# Recursive Reduction

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Replace a problem on a whole input by a smaller problem of the same kind plus one step of work. The smaller problem can be the input without its first item, the two halves of the input, or the input after one round of a process. A call for the smallest input is the base case and returns the answer for nothing or for one item. The method is correct by induction: the call on the smaller input returns the right answer by the claim, and the one step joins it with the work left over. The calls stop because every input is smaller than its caller's.

## Recognition clues, uses and preconditions

Choose this when a task folds a sequence into one value, such as a sum, a count or a digit total, or when a process repeats on a result that is smaller each time. The preconditions are a size measure that shrinks in every call, a base case that covers the smallest input, and one combining step. If the same small question is asked many times, add a table. If the input is long, remember that the chain has one call for each item unless it splits into halves.

## Implementation contract

The template sums an array, sums a range, sums by two halves, records the returns in order and counts the calls and the depth, for a length from 0 to 2000. It rejects other lengths with an `IllegalArgumentException`. Each method has the same shape: reject a bad input, return the answer for the base case, ask for the answer on the smaller input, and combine in one step.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: recursive reduction replaces a problem on n items by one item plus the same problem on n - 1 items, or by the same problem on two halves, and combines the returned answers with one step. */
public final class RecursiveReductionTemplate {
    /** The largest length accepted, so the call chain stays shallow. */
    public static final int MAX_LENGTH = 2000;

    private RecursiveReductionTemplate() { }

    /** The sum of the items: the first item plus the sum of the rest. */
    public static long sum(int[] values) {
        checkLength(values.length);
        return sumFrom(values, 0);
    }

    private static long sumFrom(int[] a, int index) {
        if (index == a.length) return 0;
        return a[index] + sumFrom(a, index + 1);
    }

    /** The sum of the items from position from to position to, both included. */
    public static long sumRange(int[] values, int from, int to) {
        checkLength(values.length);
        if (from < 0 || to >= values.length || from > to + 1) throw new IllegalArgumentException("range must lie inside the array");
        return rangeFrom(values, from, to);
    }

    private static long rangeFrom(int[] a, int from, int to) {
        if (from > to) return 0;
        return a[from] + rangeFrom(a, from + 1, to);
    }

    /** The sum of the items as the sum of two halves, which makes a chain of about log n calls. */
    public static long sumByHalves(int[] values) {
        checkLength(values.length);
        return halves(values, 0, values.length - 1);
    }

    private static long halves(int[] a, int from, int to) {
        if (from > to) return 0;
        if (from == to) return a[from];
        int mid = (from + to) / 2;
        return halves(a, from, mid) + halves(a, mid + 1, to);
    }

    /** The returns of the one-item reduction in the order they happen, as "return i total", where total is the sum of the items from i on. */
    public static List<String> returnTrace(int[] values) {
        checkLength(values.length);
        List<String> events = new ArrayList<>();
        trace(values, 0, events);
        return events;
    }

    private static long trace(int[] a, int index, List<String> events) {
        if (index == a.length) return 0;
        long total = a[index] + trace(a, index + 1, events);
        events.add("return " + index + " " + total);
        return total;
    }

    /** The calls the one-item reduction makes for a length: one for each item and one that stops. */
    public static int callCount(int length) {
        checkLength(length);
        return length + 1;
    }

    /** The calls the halves reduction makes for a length: one for every item, one for every split, and one for an empty array. */
    public static int halvesCallCount(int length) {
        checkLength(length);
        return length == 0 ? 1 : 2 * length - 1;
    }

    /** The most calls waiting at once in the halves reduction for a length. */
    public static int halvesDepth(int length) {
        checkLength(length);
        return depth(length);
    }

    private static int depth(int length) {
        if (length <= 1) return 1;
        return 1 + depth((length + 1) / 2);
    }

    private static void checkLength(int length) {
        if (length < 0 || length > MAX_LENGTH) throw new IllegalArgumentException("length must be from 0 to " + MAX_LENGTH);
    }
}
```

## Cost and limits

The one-item reduction on `n` items makes `n + 1` calls, so time is O(n), and the stack holds all of them. The halves reduction makes `2n - 1` calls, so time is still O(n), and the stack is about `log n` deep. Java does not remove tail calls, so a very long chain overflows the stack. Use halves or a loop for a large input. A loop does the same additions with constant extra space.

![Diagram: the pattern](../12-recursion/diagrams/sum-of-array-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the whole input"] --> B
 B["Stop at the smallest input"] --> C
 C["Reduce to a smaller input"] --> D
 D["Ask the same question"] --> E
 E["Combine the answer in one step"]
```

</details>

## Where it is used

The lesson [Sum of Array](../12-recursion/notes/07-sum-of-array.md) walks the proof, the contract and the mistakes, and practices the template on problems 1945, 2221 and 1639. The earlier [Opposite-End Comparison](opposite-end-comparison.md) guide reduces a range from both ends, and the [repeated reduction guide](repeated-reduction.md) covers a related loop form.
