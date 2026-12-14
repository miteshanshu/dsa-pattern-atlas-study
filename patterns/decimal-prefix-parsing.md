# Decimal Prefix Parsing

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

## A parser reads a grammar, not every digit it can find

A string-to-integer question is incomplete until I know which characters belong to the number. Here the accepted prefix consists of zero or more ASCII spaces, an optional single sign and a contiguous run of ASCII digits. The first other character ends conversion. Later digits do not restart it. This is the grammar used by the verified atoi task, not a universal definition of integer parsing.

For `"  -042tail7"`, spaces are ignored, the sign is negative and the digit run is 042. The result is -42. The final 7 is not part of the prefix. For `"words42"`, the first nonspace character cannot begin a number, so no digit is read and the result is zero. Extracting every digit would answer a different question.

![Diagram: read only the permitted decimal prefix](../05-strings/diagrams/integer-prefix-parsing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Current position starts at zero"] --> B["Skip ASCII spaces only"]
    B --> C["Read at most one optional sign"]
    C --> D{"Next character is ASCII digit?"}
    D -->|Yes| E["Check bound then append digit"]
    E --> D
    D -->|No or end| F["Return signed accumulated prefix"]
```

</details>

## Recognition and preconditions

This pattern fits a prefix-conversion contract with a known alphabet, sign rule and stopping condition. A configuration-file parser that must reject trailing text needs whole-token validation instead. A floating-point token has a different grammar. Hexadecimal prefixes, thousands separators, exponent notation and Unicode number characters are not silently supported by this decimal routine.

The educational library rejects null, accepts empty text and returns zero when no digits are consumed. Only U+0020 is skipped as leading space. A tab at the beginning stops conversion with zero. Full-width digits and Arabic-Indic digits are not ASCII 0 through 9. A Unicode character after an already valid digit run ends that run. The separate checked adapter rejects inputs outside the official problem's entire ASCII alphabet and length limit. That adapter validation is not hidden inside the prefix rule.

## Implementation reasoning

Three consecutive phases are enough. Advance over spaces, consume one optional sign, then process digits. The position never moves backward. The following implementation uses a long magnitude only as a small bounded container. It does not wait for a large long to overflow.

## Template implementation

```java
    public static int atoiIndexed(String text) {
        Objects.requireNonNull(text, "text");
        int index = 0;
        while (index < text.length() && text.charAt(index) == ' ') index++;
        boolean negative = false;
        if (index < text.length() && (text.charAt(index) == '+' || text.charAt(index) == '-')) {
            negative = text.charAt(index++) == '-';
        }
        long limit = negative ? 2147483648L : Integer.MAX_VALUE;
        long magnitude = 0;
        while (index < text.length()) {
            char current = text.charAt(index++);
            if (current < '0' || current > '9') break;
            int digit = current - '0';
            if (magnitude > (limit - digit) / 10) {
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            magnitude = magnitude * 10 + digit;
        }
        return negative ? (int) -magnitude : (int) magnitude;
    }
```

The limit is 2147483647 for a positive result and 2147483648 for a negative result. Before appending digit d, require `magnitude <= (limit - d) / 10`. The subtraction is safe in long and the threshold is nonnegative. Passing this check proves that multiplication and addition stay within the chosen limit. At the negative boundary, negating the long magnitude before narrowing preserves -2147483648.

Once the magnitude would exceed the limit, the answer can return the saturation boundary immediately. More decimal digits cannot reduce its mathematical magnitude. A later nondigit would only end the same already-too-large prefix. This early return is valid for the saturated result contract. It would not be valid if the caller also needed the ending position or a report of malformed trailing text.

## Why each phase is correct

After the space phase, the position is at the first nonspace or the end. The sign phase changes the sign at most once. It never skips spaces after a sign. During digit conversion, the magnitude equals the value of every digit consumed so far and stays inside its signed limit. Each accepted digit preserves that invariant. At termination, either the string ended or the next character cannot extend the grammar. No skipped suffix belongs to the requested number.

The parser uses O(n) worst-case time for n UTF-16 code units and O(1) auxiliary space. It scans a string of zeros or spaces fully. A first invalid character can stop in constant time. The input is immutable and no digit substring is copied. Java int and long arithmetic are fixed-width operations here; arbitrary-precision output would need a different cost model.

## Failure cases worth tracing

`"+-12"` and `"+ 12"` return zero. A second sign or a space after the sign is not a digit. `"0-1"` returns zero after reading its first zero; it does not become negative one. `"12 34"` returns 12, not 1234. Leading zeros still count as consumed digits even though their numeric effect is zero.

Do not use a broad whitespace helper or Unicode digit helper merely because it sounds helpful. Broader acceptance changes the grammar. Do not use exception handling around a strict parser and assume that reproduces prefix conversion or saturation. Compare [the int-only state machine](integer-parser-state-tracking.md), [overflow bounds](decimal-overflow-handling.md) and [library parsing contracts](../comparisons/prefix-parser-vs-java-integer.md).

The [practice guide](../problem-sets/integer-parsing-practice.md) links verified problem 8 and its independent judge class. The [worked trace](../worked-examples/integer-parser-boundaries.md) follows the exact character and boundary decisions. A short template is useful only when these contract choices remain visible.
