# Signed Byte Radix Pass Ledger

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## Observe what is ordered at each boundary

This ledger comes from the compiled `DigitRadixDemo`, not a manually invented final-state trace. Keys are `[256,-1,0,-256,256,MIN_VALUE,MAX_VALUE]`. Their original indices 0 through 6 identify occurrences. The two 256 keys must stay in index order 0 before 4, even though their values look interchangeable.

![Diagram: radix-signed-byte-ledger](../07-sorting-algorithms/diagrams/radix-signed-byte-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original indices: 0, 1, 2, 3, 4, 5, 6"] --> B["Low byte: 0, 2, 3, 4, 5, 1, 6"]
 B --> C["Byte 8: 2, 5, 0, 4, 3, 1, 6"]
 C --> D["Byte 16: 2, 5, 0, 4, 3, 1, 6"]
 D --> E["Sign-adjusted byte 24: 5, 3, 1, 2, 0, 4, 6"]
 E --> F["Equal 256 records retain indices 0 before 4"]
```

</details>

## Byte 0

The low bytes are 0, 255, 0, 0, 0, 0, 255. Flipping the sign bit does not change this byte. Digit 0 has five occurrences and digit 255 has two. All other counts are zero. Exclusive starts put digit 0 at 0 and digit 255 at 5. The forward scatter consumes original indices and produces `[0,2,3,4,5,1,6]`.

Its values are `[256,0,-256,256,MIN_VALUE,-1,MAX_VALUE]`. They are not sorted as signed ints. They are correctly ordered by their lowest byte, with original order within tied byte values. Seeing MIN_VALUE in the middle is therefore not a failed pass.

## Byte 8

Read byte 8 from the current index sequence, not from the original sequence. The relevant digits are 1, 0, 255, 1, 0, 255, 255. Digit 0 has two records, digit 1 two and digit 255 three. Starts are 0, 2, 4 respectively. The output indices become `[2,5,0,4,3,1,6]`.

Inside digit 1, indices 0 and 4 remain in that order. Inside digit 255, the order from the units pass was 3, 1, 6 and remains so. The result is ordered on its lowest 16 bits. This is stronger than merely grouping by byte 8.

## Byte 16

The current low-valued words have byte 16 zero, while -256, -1 and MAX_VALUE have byte 16 255. The output happens to stay `[2,5,0,4,3,1,6]`. A pass with no visible change is still performed; its counts, prefixes and scatter are not skipped in this implementation. An unchanged pass does not prove the entire keys are ordered.

## Byte 24 and the sign boundary

The transformed top bytes are 0 for MIN_VALUE, 127 for -256 and -1, 128 for 0 and 256, 255 for MAX_VALUE. Their group order is therefore negative values first, then nonnegatives. Inside 127, lower-byte order puts -256 before -1. Inside 128, 0 precedes the equal 256 pair.

Final indices are `[5,3,1,2,0,4,6]`. Gathering original values gives `[MIN_VALUE,-256,-1,0,256,256,MAX_VALUE]`. Original indices 0 and 4 remain ordered. Nothing has mutated the caller's key array.

## Replay the real output

```java
package atlas.sorting;
import java.util.Arrays;
public final class DigitRadixDemo {
    private DigitRadixDemo() { }
    public static void main(String[] args) {
        int[] keys = {256, -1, 0, -256, 256, Integer.MIN_VALUE, Integer.MAX_VALUE};
        System.out.println("Input: " + Arrays.toString(keys));
        for (DigitRadix.Pass pass : DigitRadix.trace(keys).passes()) {
            System.out.println("Shift " + pass.shift() + ": " + pass.originalIndices() + " values " + pass.values());
        }
        System.out.println("Sorted: " + Arrays.toString(DigitRadix.sortedCopy(keys)));
        System.out.println("Decimal: " + Arrays.toString(DigitRadix.decimalCopy(new int[]{21, 12, 11, 22})));
    }
}
```

```text
Input: [256, -1, 0, -256, 256, -2147483648, 2147483647]
Shift 0: [0, 2, 3, 4, 5, 1, 6] values [256, 0, -256, 256, -2147483648, -1, 2147483647]
Shift 8: [2, 5, 0, 4, 3, 1, 6] values [0, -2147483648, 256, 256, -256, -1, 2147483647]
Shift 16: [2, 5, 0, 4, 3, 1, 6] values [0, -2147483648, 256, 256, -256, -1, 2147483647]
Shift 24: [5, 3, 1, 2, 0, 4, 6] values [-2147483648, -256, -1, 0, 256, 256, 2147483647]
Sorted: [-2147483648, -256, -1, 0, 256, 256, 2147483647]
Decimal: [11, 12, 21, 22]
```

Run the root Java 17 build, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.DigitRadixDemo`. The [JUnit trace checks](../07-sorting-algorithms/src/test/java/atlas/sorting/DigitRadixTest.java) independently sort original indices by the processed low-bit suffix after each pass. They also check detached immutable lists, null rejection and the 64-record trace bound.

## What the trace does and does not cost

There are exactly four full index/value snapshots. Retained output is linear in n for this fixed-width implementation, with a larger constant than ordinary sorting. It is not the quadratic all-comparisons trace used by some other lessons. Generalizing to d digits changes retained output to O(dn), while live sorting buffers remain O(n+R).

Changing the input after tracing must not rewrite a previous snapshot. Modifying a result index array from `stableOrder` must not affect a later call. The code copies list contents, not just outer containers. These ownership properties matter when a trace is used to explain intermediate states after the sort has returned.

For revision, reconstruct the byte 0 and byte 8 counts from the actual indices, then explain why byte 16 changes nothing but byte 24 still matters. Return to [the main note](../07-sorting-algorithms/notes/08-radix-sort.md) or [stable composition](../patterns/stable-digit-composition.md).
