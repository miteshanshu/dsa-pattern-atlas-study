# Halving the Search Space

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Keep a range where the answer can still be, look at its middle, and throw away the half that cannot hold the answer. The method works only when one look rules out a whole side. In a sorted array a middle value that is too small rules out everything to its left. For a test over numbers that is false up to some number and true after it, a false answer at the middle rules out everything up to it. The range loses at least half of its positions in each call, so a range of `n` positions takes at most `floor(log2 n) + 2` calls.

## Recognition clues, uses and preconditions

Choose this when the data is sorted or the question is monotone, when the answer is the smallest or largest value that passes a test, or when the statement asks for `O(log n)`. The preconditions are an order that the caller keeps, a range whose ends are known, and a middle computed as `low + (high - low) / 2`. The next range must be smaller than the current one. The method does not check the order, and it cannot choose among equal values. A range of positions or a range of numbers can be searched, and the second form needs no array at all.

## Implementation contract

The template finds a position of a target in a sorted array, finds the first position whose value is at least a target, and finds the first number in a range where a monotone test is true, or one past the high end. It rejects a range that starts below 0, a range that ends at the largest `long` and a range with the low end more than one past the high end, with an `IllegalArgumentException`. The test and the order are the caller's duty.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.function.LongPredicate;

/** Template: recursive halving of a search space: each call looks at the middle of the range, throws away the half that cannot hold the answer and calls itself on the other half, so a range of n values takes at most floor(log2 n) + 2 calls. */
public final class HalvingSearchSpaceTemplate {
    private HalvingSearchSpaceTemplate() { }

    /** Any index of target in a sorted array, or -1. */
    public static int indexOf(int[] sorted, int target) {
        return indexFrom(sorted, target, 0, sorted.length - 1);
    }

    private static int indexFrom(int[] sorted, int target, int low, int high) {
        if (low > high) return -1;
        int mid = low + (high - low) / 2;
        if (sorted[mid] == target) return mid;
        if (sorted[mid] < target) return indexFrom(sorted, target, mid + 1, high);
        return indexFrom(sorted, target, low, mid - 1);
    }

    /** The first index in the sorted array whose value is at least target, or the length. */
    public static int firstAtLeast(int[] sorted, int target) {
        return (int) firstTrue(0, sorted.length - 1, i -> sorted[(int) i] >= target);
    }

    /** The smallest x in low..high with the test true, or high + 1, when the test is false up to some x and true from there on. */
    public static long firstTrue(long low, long high, LongPredicate test) {
        if (low < 0 || high >= Long.MAX_VALUE - 1 || low > high + 1) throw new IllegalArgumentException("range out of bounds: " + low + " " + high);
        return firstFrom(low, high, test);
    }

    private static long firstFrom(long low, long high, LongPredicate test) {
        if (low > high) return low;
        long mid = low + (high - low) / 2;
        if (test.test(mid)) return firstFrom(low, mid - 1, test);
        return firstFrom(mid + 1, high, test);
    }
}
```

## Cost and limits

A range of `n` positions takes at most `floor(log2 n) + 2` calls, counting the last call on the empty range, so 4 for 7 positions, 11 for 1000 and 31 for a billion. The stack is as deep as the calls. A scan of the same range needs up to `n` looks. A loop with two variables makes the same looks with no stack.

![Diagram: the pattern](../12-recursion/diagrams/halving-search-space-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep the range where the answer is"] --> B
 B["Compute the middle safely"] --> C
 C["One look rules out one side"] --> D
 D["Call on the other half"] --> E
 E["Empty range: the answer is low"]
```

</details>

## Where it is used

The lesson [Recursive Binary Search](../12-recursion/notes/09-recursive-binary-search.md) walks the proof, the contract and the mistakes, and practices the template on problems 441, 540 and 793. The guide [Halving analysis](halving-analysis.md) covers how the halving decides the cost, the guide [Binary search on a sorted space](binary-search-sorted-space.md) treats the loop form, and the guide [Recursive search as a return-value contract](recursive-binary-search-return-propagation.md) covers how a recursive search passes its answer back.
