# Radix Sort

[Sorting chapter](../README.md) | [Repository root](../../README.md)

## Sort a digit without forgetting the earlier work

I can sort integers without asking which whole key is smaller at every step. I first group them by their lowest digit. Then I group that result by the next digit, keeping the existing order inside every tied group. When all digit positions have been processed, the keys are ordered. That last condition, keeping tied records in their current order, is the reason this works.

Take 21A, 12B, 11C, 22D, where letters identify original occurrences. A stable units pass gives 21A, 11C, 12B, 22D. A stable tens pass gives 11C, 12B, 21A, 22D. The tens pass decides the more important groups, while stability keeps the units order inside each group. If that second pass reverses its tied tens groups, 12B can move before 11C and ruin the answer.

![Diagram: 08-radix-sort](../diagrams/08-radix-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keys: 21A, 12B, 11C, 22D"] --> B["Stable units pass: 21A, 11C, 12B, 22D"]
 B --> C["Stable tens pass: 11C, 12B, 21A, 22D"]
 C --> D["Tens decide groups; units order survives inside each group"]
 D --> E["Reverse a tied tens group and the units result is lost"]
```

</details>

The PDF maps this row to **Digit-Wise Stable Sorting**. Its [dedicated guide](../../patterns/stable-digit-composition.md) develops the invariant and a compiled template. [Counting Sort](07-counting-sort.md) supplies the stable bounded-digit distribution, but a radix sort does not allocate one counter for every possible full integer. It reuses a small digit alphabet across several passes. The later Bucket Sort source row is still separate.

## Preconditions and output contract

Read [counting destinations](07-counting-sort.md), array traversal and Java integer representation first. A key is what determines order. A record can carry a key plus a label or original position that must stay attached. A digit is one part of the key's representation. The radix is the number of possible digits, 10 for decimal or 256 for one byte. Least significant means lowest place value, not the smallest digit currently present.

The primary library accepts every Java int, including MIN_VALUE, rejects null and accepts empty input. It returns a detached array of original indices in signed-key order. Equal keys keep their original-index order. A separate convenience method returns a sorted value copy. Neither method mutates the input. These contracts let tests observe occurrence preservation and stability instead of trusting equal-looking sorted values.

This is fixed-width integer ordering. Variable-length strings need rules for missing positions and character ordering. Floating-point values need a separate mapping for negatives, signed zero and NaN. A decimal digit routine that accepts only nonnegative values cannot silently claim these domains.

## Start with a simpler complete order

A direct stable insertion sort maintains a sorted consumed prefix. It is easy to trace and needs no digit representation, but reverse input can cause quadratic movement. A comparison merge sort gives O(n log n) worst-case time with a linear buffer and supports general comparators. These are reasonable baselines. They do not become incorrect merely because radix avoids whole-key comparisons.

Another tempting baseline is counting the whole key domain. That works when the range is small enough. It fails as a practical allocation strategy when just two signed keys span billions of values. Radix sorts such keys using four 256-way passes, not billions of counters. The [comparison guide](../../comparisons/radix-width-domain-and-comparisons.md) separates full range, digit alphabet, word width and required output.

## What one stable pass does

Start with the current occurrence-index order. Count the selected digit of every occurrence. Replace counts with exclusive starting positions, so digit d owns a disjoint output interval whose length equals its count. Scan occurrences forward in current order. Place each occurrence into its digit's next unused slot and advance that cursor.

The intervals cover exactly n slots. No occurrence is lost because each is placed once. No two occurrences share a slot because each digit cursor advances within its reserved interval. Equal selected digits retain current order because the earlier current occurrence takes the earlier free slot. That is stability with respect to the input of this pass, which may already be the output of a lower-digit pass.

Swap the current and output buffers, clear the counters and repeat for the next digit. Do not restart each pass from the original input. That would keep discarding the lower-digit ordering. Do not sort each digit into unrelated arrays and concatenate them afterward either. The order passed between stages is part of the algorithm's state.

## Prove the composed order

After zero passes, the empty low-digit suffix is trivially ordered. Suppose the current order is correct on the lowest k digits. The next stable pass groups by digit k in increasing order. Different digit-k values now have the correct priority regardless of lower digits. Inside one equal digit-k group, stability preserves the old order by the lowest k digits. Therefore the result is ordered by the lowest k+1 digits.

After every digit has been processed, that suffix is the entire key. This proves the final order. Equal whole keys have equal digits in every pass, so their original order survives all passes. Occurrence preservation follows from the individual stable distributions.

This proof is about least-significant-digit passes. Sorting once by the most significant digit and then globally sorting by less significant digits is wrong. A most-significant-digit radix algorithm needs a different recursive grouping rule that never mixes already-separated high-digit groups. That is not the loop implemented here.

## Make signed Java order explicit

Raw bytes read as an unsigned 32-bit number put nonnegative values before negatives. Signed int ordering needs negatives first. Map the ordering key with `value ^ Integer.MIN_VALUE`. This flips only the sign bit. In unsigned order, mapped negatives occupy the lower half and mapped nonnegatives the upper half. Within either half, their old bit order is unchanged, so the transformation preserves the intended signed ordering.

The transformed key is an ordering representation, not a value to display or compare as a signed int. Extract each byte using unsigned right shift and mask 255. Shifts are 0, 8, 16, 24. The sign flip changes only the last extracted byte; the lower three passes can look unsorted in signed-value order and still be correct intermediate states. The [actual pass ledger](../../worked-examples/radix-signed-byte-ledger.md) shows this with MIN_VALUE, MAX_VALUE and repeated 256.

Do not use `Math.abs` to split negative keys. MIN_VALUE has no positive int counterpart. Do not negate a negative subarray and reverse it without considering equal-key stability. Flipping the sign bit avoids both problems. Also stop before shift 32: Java masks int shift distances, so 32 would act like 0 rather than extracting a fifth byte.

## Complete Java 17 library

[Source](../src/main/java/atlas/sorting/DigitRadix.java). `stableOrder` returns original positions; `sortedCopy` gathers values using that order. Four immutable snapshots are available only through the bounded trace API.

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Stable signed-int ordering by four least-significant-byte passes. */
public final class DigitRadix {
    private DigitRadix() { }
    public record Pass(int shift, List<Integer> originalIndices, List<Integer> values) {
        public Pass { originalIndices = List.copyOf(originalIndices); values = List.copyOf(values); }
    }
    public record Trace(List<Integer> resultIndices, List<Pass> passes) {
        public Trace { resultIndices = List.copyOf(resultIndices); passes = List.copyOf(passes); }
    }
    /** Detached original indices, sorted by signed key and then original position. */
    public static int[] stableOrder(int[] keys) {
        Objects.requireNonNull(keys, "keys");
        return order(keys, null);
    }
    /** Input is unchanged. Four passes take O(4(n+256)) time and O(n+256) space. */
    public static int[] sortedCopy(int[] keys) {
        int[] indices = stableOrder(keys);
        int[] result = new int[keys.length];
        for (int i = 0; i < result.length; i++) result[i] = keys[indices[i]];
        return result;
    }
    /** Four detached full snapshots, with a pre-allocation input bound. */
    public static Trace trace(int[] keys) {
        Objects.requireNonNull(keys, "keys");
        if (keys.length > 64) throw new IllegalArgumentException("trace accepts at most 64 keys");
        List<Pass> passes = new ArrayList<>();
        return new Trace(boxed(order(keys, passes)), passes);
    }
    private static int digit(int key, int shift) {
        // Flipping the sign bit makes unsigned byte order agree with signed int order.
        return ((key ^ Integer.MIN_VALUE) >>> shift) & 255;
    }
    private static int[] order(int[] keys, List<Pass> trace) {
        int[] current = new int[keys.length], next = new int[keys.length];
        int[] positions = new int[256];
        for (int i = 0; i < current.length; i++) current[i] = i;
        for (int shift = 0; shift < 32; shift += 8) {
            Arrays.fill(positions, 0);
            for (int index : current) positions[digit(keys[index], shift)]++;
            int start = 0;
            for (int d = 0; d < 256; d++) {
                int count = positions[d]; positions[d] = start; start += count;
            }
            // Forward scan and exclusive starts preserve the current tie order.
            for (int index : current) next[positions[digit(keys[index], shift)]++] = index;
            int[] swap = current; current = next; next = swap;
            if (trace != null) {
                int[] values = new int[keys.length];
                for (int i = 0; i < current.length; i++) values[i] = keys[current[i]];
                trace.add(new Pass(shift, boxed(current), boxed(values)));
            }
        }
        return current;
    }
    /** Decimal teaching alternative: nonnegative keys only, no signed abs trick. */
    public static int[] decimalCopy(int[] keys) {
        Objects.requireNonNull(keys, "keys");
        int maximum = 0;
        for (int value : keys) {
            if (value < 0) throw new IllegalArgumentException("decimal keys must be nonnegative");
            maximum = Math.max(maximum, value);
        }
        int[] current = keys.clone(), next = new int[keys.length];
        // long avoids exponent overflow after the billion's-place pass.
        for (long place = 1; place <= maximum; place *= 10) {
            int[] cursor = new int[10];
            for (int value : current) cursor[(int) (value / place % 10)]++;
            int start = 0;
            for (int d = 0; d < 10; d++) { int count = cursor[d]; cursor[d] = start; start += count; }
            for (int value : current) next[cursor[(int) (value / place % 10)]++] = value;
            int[] swap = current; current = next; next = swap;
        }
        return current;
    }
    private static List<Integer> boxed(int[] values) {
        List<Integer> result = new ArrayList<>(values.length);
        for (int value : values) result.add(value);
        return List.copyOf(result);
    }
}
```

The [minimal compiled template](../src/main/java/atlas/sorting/DigitRadixTemplates.java) removes trace and occurrence-index output when a value copy is enough. The [demo](../src/main/java/atlas/sorting/DigitRadixDemo.java) prints the exact intermediate states used by the ledger. Build from the repository root with `mvn -B clean verify`, then run `java -cp 07-sorting-algorithms/target/classes atlas.sorting.DigitRadixDemo`.

## Decimal alternative and its limits

`decimalCopy` is a separate nonnegative contract. It scans for a maximum, then uses places 1, 10, 100 and so on. Its exponent is long, so the multiplication after the billion's-place pass does not wrap into a negative int and corrupt the loop. Leading zeros are implicit. An all-zero or empty input needs no decimal passes, but still has input scanning/copy and array allocation costs.

For n keys and d processed decimal places, time is O(n+d(n+10)); the initial scan is not free. Working arrays use O(n+10) space. At most ten places are needed for nonnegative Java ints. This bound depends on the fixed representation. If arbitrary-precision values acquire more digits, d grows. No method here sorts unbounded integers in time independent of their representation length.

## Derive costs from these implementations

The byte library initializes n indices and allocates two n-sized index buffers plus 256 counters. Each of four passes clears 256 counters, counts n indices, computes 256 starts and scatters n indices. Time is Theta(n+4(n+256)), even on sorted, reverse or all-equal input. There is no order-sensitive early stop. Empty input still performs the fixed histogram work. With 32-bit width and radix 256 fixed, this is linear in n plus a fixed overhead.

General LSD radix with d digits and radix R needs O(d(n+R)) time and O(n+R) live workspace if buffers are reused. Increasing R reduces digit passes but increases zeroing, prefix work and counter memory. Huge R is not automatically faster. The code does not support arbitrary R or silently allocate 2^32 counters.

`sortedCopy` also creates a value output of length n. `stableOrder` returns one of its index buffers, not a view into the input. Trace retains two full lists for each of four passes plus final indices. With the fixed four passes its retained output is O(4 n), not quadratic in n. For a generalized variable-digit trace, count O(dn) retained output separately from O(n+R) live sort workspace. This API rejects n>64 before creating those snapshots. No snapshot is a reference to the mutable working buffers.

## Boundary checks and likely mistakes

- Empty/singleton and all-equal inputs still follow the byte algorithm's four passes. Equal-value output alone cannot verify stability; inspect original indices.
- A digit-sorted intermediate array is not necessarily signed-key sorted. State which processed digits are ordered.
- Forward scatter goes with exclusive starts. Backward scatter can work with inclusive ends, but mixing those conventions reverses ties.
- Clear old counts before every pass. Cursor values after scatter are ends, not the next pass's frequencies.
- Preserve original payloads. Sorting mapped keys and returning those keys does not solve a request for original values.
- Compare full-width arithmetic safely. A later problem's doubled threshold must widen before multiplication, even when sorting itself uses only bit operations.
- Do not infer speed from the absence of comparisons. Allocation, digit extraction, repeated scans and radix size still cost work.

## Practice and revision

The [verified practice route](../../problem-sets/radix-stable-digits-practice.md) starts with Easy 1051 mismatched heights, then Medium 2191 mapped values with stable payload order, then Hard 493 original-index pairs with a separate prefix-count structure. The last is O(n log n) overall. Optional 164 Maximum Gap is currently Medium and asks for linear time; it is not mislabeled Hard or counted as later Bucket Sort coverage.

Explain why the stable pass consumes the current order, why an unstable tens pass breaks 21/12/11/22, and why signed-byte transformation is not an absolute value. Derive d(n+R), show the sign-boundary demo, distinguish returned order from copied values and explain when a general comparator is a better fit. Read the scoped source ledger for source-specific caveats. This checkpoint does not complete the later sorting rows.
