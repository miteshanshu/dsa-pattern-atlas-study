# Solution: Integer to English Words (273)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 273](../diagrams/print-order-solution-273.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Zero is a special answer"] --> B
 B["Below 20, 100 or 1000: direct words"] --> C
 C["Find the largest unit that fits"] --> D
 D["Words of leading part, then the unit"] --> E
 E["Then the call on the remainder"]
```

</details>

## Problem and contract

[Problem 273](https://leetcode.com/problems/integer-to-english-words/) asks for the English words of a non-negative integer `num`. Official examples: `123` gives `"One Hundred Twenty Three"`, `12345` gives `"Twelve Thousand Three Hundred Forty Five"`, and `1234567` gives `"One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven"`. Official constraint: `0 <= num <= 2^31 - 1`.

## Approach

Zero is the one number whose answer is not built from pieces, so it is handled first. For other numbers a helper returns the words, and an empty string for `0`, so a zero group adds nothing. Below 20 it returns a word from a table. Below 100 it joins a tens word with the words of the last digit. Below 1000 it joins a digit word, the word Hundred and the words of the rest. From a thousand up it finds the largest unit that fits, joins the words of the leading part with the unit name, and then adds the call on the remainder. The leading part is written before the call on the rest, so the output comes out from the largest group to the smallest. A single space joins the pieces, and an empty piece is skipped.

## Native code

```java
/** Standalone solution: the words of the leading group are written first, then the unit name, then the call on the remainder, so the output comes out from the largest group to the smallest. */
public final class IntegerWords {
    private static final String[] SMALL = {"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
        "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    private static final String[] TENS = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    private static final int[] UNIT = {1_000_000_000, 1_000_000, 1_000};
    private static final String[] UNIT_NAME = {"Billion", "Million", "Thousand"};

    public String numberToWords(int num) {
        if (num == 0) return SMALL[0];
        return words(num);
    }

    private String words(int n) {
        if (n == 0) return "";
        if (n < 20) return SMALL[n];
        if (n < 100) return join(TENS[n / 10], words(n % 10));
        if (n < 1000) return join(SMALL[n / 100] + " Hundred", words(n % 100));
        for (int i = 0; i < UNIT.length; i++) {
            if (n >= UNIT[i]) return join(words(n / UNIT[i]) + " " + UNIT_NAME[i], words(n % UNIT[i]));
        }
        throw new AssertionError("unreachable");
    }

    private static String join(String head, String rest) {
        return rest.isEmpty() ? head : head + " " + rest;
    }
}
```

## Complexity

Time O(1) for the bounded input, since a number has at most 10 digits and the chain is a few calls long. Space is the same.

## What was tested

The official examples above, the boundaries 0, 10, 1000, 1000000000, 1000010 and `2^31 - 1`, every number from 0 to 5000, and a spread of larger values against a loop over groups of three digits, in the module tests, plus 30000 random cases against an independent loop from a separate harness (seed 1042).

## Mistakes to avoid

- Printing `Zero` for a zero group. A group of zeros adds nothing, so only `0` itself is `Zero`.
- Leaving a double space or a trailing space. Skip the empty piece when joining.
- Writing the words of the remainder before the leading part. The words would come out in the wrong order.
- Using `And`. The official examples have none.
- Stopping at Million. The largest input, `2^31 - 1`, is above `10^9`, so Billion is needed.
