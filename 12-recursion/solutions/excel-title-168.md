# Solution: Excel Sheet Column Title (168)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 168](../diagrams/print-order-solution-168.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Column 0 has an empty title"] --> B
 B["Take index = column - 1"] --> C
 C["Call on index / 26 for the leading part"] --> D
 D["Add the letter for index % 26 after it"] --> E
 E["Return the title"]
```

</details>

## Problem and contract

[Problem 168](https://leetcode.com/problems/excel-sheet-column-title/) asks for the column title, as it appears in an Excel sheet, of a given `columnNumber`: `A` is 1, `Z` is 26, `AA` is 27 and `AB` is 28. Official examples: `1` gives `"A"`, `28` gives `"AB"`, and `701` gives `"ZY"`. Official constraint: `1 <= columnNumber <= 2^31 - 1`.

## Approach

The title is a base 26 number with no zero digit, so subtract 1 first. With `index = columnNumber - 1`, the last letter is `index % 26` counted from `A`, and the rest of the title is the title of column `index / 26`. The call on the rest runs first, which is the post-order step, and the letter is added to the end of what it returns. A call on `0` returns the empty string, which stops the chain. The largest title has seven letters, so at most eight calls are waiting.

## Native code

```java
/** Standalone solution: the title of column n is the title of column (n - 1) / 26 followed by the letter for (n - 1) % 26, so the call on the leading part runs first and the letter is written after it returns. */
public final class ExcelTitle {
    public String convertToTitle(int columnNumber) {
        if (columnNumber == 0) return "";
        int index = columnNumber - 1;
        return convertToTitle(index / 26) + (char) ('A' + index % 26);
    }
}
```

## Complexity

Time O(log n) base 26, which is at most 8 calls, and space the same for the calls and the strings. For `2^31 - 1` the title is `FXSHRXW`.

## What was tested

The official examples above, the boundaries 26, 27, 702 and 703, the title of `2^31 - 1`, and every column from 1 to 20000 against a loop that divides and against the inverse conversion, in the module tests, plus 30000 random cases against an independent loop from a separate harness (seed 1042).

## Mistakes to avoid

- Not subtracting 1. Then `26` would give `"AA"` instead of `"Z"`.
- Adding the letter before the call. The title would come out reversed.
- Treating `0` as a digit. Title digits go from 1 to 26, which is why the shift by 1 is needed.
- Using a base case at 1. The call on `0` must return an empty string, or the leading letter would be missed.
