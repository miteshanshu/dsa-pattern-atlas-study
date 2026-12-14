# String to Integer Conversion

[Strings chapter](../README.md) | [Repository root](../../README.md)

## First decide what text belongs to the number

Converting a string is not the same as collecting its digits. For `"  -042tail7"`, the atoi contract reads a signed decimal prefix and returns -42. It stops at the first letter and never resumes at the final 7. Before writing arithmetic, I need the rules for leading space, signs, digits, trailing text, an empty prefix and an out-of-range result.

This source row maps three techniques: Parsing, State Tracking and Overflow Handling. They solve different parts of the same problem. Parsing defines which prefix belongs to a number. State tracking remembers whether a sign or leading space is still allowed. Overflow handling proves the next multiply-and-append operation is representable before performing it.

## Prerequisites and exact contract

Read [String Traversal](01-string-traversal.md) for Java string access and the earlier [character processing material](../../patterns/string-character-processing.md) for the difference between explicit alphabets and broader text assumptions. The learning roadmap links the earlier conditions, loops and numeric types. The implementation below reads UTF-16 code units, but its grammar is deliberately ASCII.

The library rejects null. It accepts an empty string or a string of any length and returns zero if it reads no digits. Skip only U+0020 spaces at the beginning. Consume at most one optional ASCII plus or minus. Then read contiguous ASCII digits 0 through 9. The first other character ends conversion. Clamp the mathematical result to the signed int interval. A tab is not a leading space in this grammar, and a full-width digit is not an ASCII digit.

The checked official adapter separately validates length at most 200 and the problem's complete ASCII alphabet, including letters, digits, spaces, signs and a period. The wider library can receive other characters, which terminate its numeric prefix rather than being interpreted as digits. Neither implementation modifies its input. Sorting, duplicate collection values and an empty array are not relevant to this scalar result.

![Diagram: grammar and numeric policy are separate checks](../diagrams/18-string-to-integer-conversion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Input text"] --> B["Parsing: identify signed digit prefix"]
    B --> C["State tracking: never reopen leading space or sign"]
    C --> D["Overflow handling: check next decimal update first"]
    D --> E["Return parsed int or sign-specific clamp"]
```

</details>

## A phased baseline that I can trace

The [indexed parser](../../patterns/decimal-prefix-parsing.md) advances through spaces, a possible sign and digits in separate phases. It stores a nonnegative long magnitude, but never lets it exceed 2147483648. Before appending a digit, it checks the sign-specific limit. Long is a bounded temporary here, not a way to postpone overflow until the end.

For `" -042"`, the cursor skips the space, consumes the minus, and processes 0, 4 and 2. Magnitudes are 0, 4 and 42. Applying the negative sign gives -42. A value beyond 2147483648 would clamp before the update. A thousand digits cannot overflow the temporary because the guard already returns at the first excessive prefix.

This is O(n) worst-case time and O(1) auxiliary space. A long string of spaces or zeros forces a full scan. A first nonspace letter can stop immediately. The parser does not copy the digit substring. It is already asymptotically efficient; changing the control flow is not a claim of a faster Big-O bound.

## One loop with explicit state

The [State Tracking guide](../../patterns/integer-parser-state-tracking.md) implements LEADING and NUMBER states. Returning represents the terminal state. In LEADING, an ASCII space keeps the same state. A sign enters NUMBER and consumes that sign. A digit enters NUMBER but must still be processed in the same iteration. Continuing unconditionally after the state change would drop the first digit.

Once NUMBER begins, neither spaces nor signs are accepted again. This is why `"+ 12"` returns zero and `"0-1"` returns zero rather than -1. The state machine makes those permission changes explicit, while the phased parser expresses them through sequential blocks. Both preserve one contiguous digit run and use constant storage.

The tested [IntegerParsing library](../src/main/java/atlas/strings/IntegerParsing.java) includes both methods. Its [demo](../src/main/java/atlas/strings/IntegerParsingDemo.java), [checked adapter](../src/main/java/atlas/strings/IntegerParsingJudge.java), [core tests](../src/test/java/atlas/strings/IntegerParsingTest.java) and [adapter tests](../src/test/java/atlas/strings/IntegerParsingJudgeTest.java) are separate files. The pattern guides contain exact excerpts from that compiled library, not an unrelated template.

## Exact int-only implementation

This excerpt comes from the tested library. The surrounding class imports `java.util.Objects`. Keep the enum with the method, because it records the grammar permission rather than the numeric value.

```java
    private enum State { LEADING, NUMBER }

    /** State-machine parser using only int arithmetic and negative accumulation. */
    public static int atoiStateMachine(String text) {
        Objects.requireNonNull(text, "text");
        State state = State.LEADING;
        boolean negative = false;
        int result = 0;
        int limit = -Integer.MAX_VALUE;
        for (int index = 0; index < text.length(); index++) {
            char current = text.charAt(index);
            if (state == State.LEADING) {
                if (current == ' ') continue;
                state = State.NUMBER;
                if (current == '+' || current == '-') {
                    negative = current == '-';
                    limit = negative ? Integer.MIN_VALUE : -Integer.MAX_VALUE;
                    continue;
                }
            }
            if (current < '0' || current > '9') break;
            int digit = current - '0';
            if (result < limit / 10) {
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            result *= 10;
            if (result < limit + digit) {
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            result -= digit;
        }
        return negative ? result : -result;
    }
```

## Negative accumulation handles the asymmetric boundary

The signed minimum is -2147483648, but the signed maximum is 2147483647. A positive int magnitude cannot first hold 2147483648 and negate it. Instead, the int-only parser stores the negative magnitude at every step. The allowed lower limit is Integer.MIN_VALUE for a negative sign and -Integer.MAX_VALUE for a positive sign.

Before multiplying, require the current result to be at least `limit / 10`. Then multiply by ten. Before subtracting digit d, require the multiplied result to be at least `limit + d`. Java division truncates toward zero, which gives the needed lower-bound threshold. Passing both checks preserves `limit <= result <= 0`. The positive final result negates only a value no smaller than -Integer.MAX_VALUE. The [Overflow Handling guide](../../patterns/decimal-overflow-handling.md) gives the exact code and proof.

Checking the sign after overflow is not sufficient. Java fixed-width integer operations do not automatically throw on overflow. An incorrect result can still have a plausible sign. Detecting the invalid update before it happens is the point of these guards.

## Dry run at the last digit

For `"-2147483648x"`, the sign selects -2147483648 as the lower limit. Before the last digit, result is -214748364. Multiplication by ten gives -2147483640. The digit is eight, and `limit + 8` is -2147483640. Equality passes. Subtract eight and obtain Integer.MIN_VALUE. The following x ends conversion.

For `"2147483648"`, the same prefix has lower limit -2147483647 because the final answer would be positive. At the last digit, -2147483640 is smaller than `limit + 8`, which is -2147483639. The parser returns Integer.MAX_VALUE before subtracting. See the [worked trace](../../worked-examples/integer-parser-boundaries.md) for ordinary digits, no-digit cases and reverse-digit bounds.

## Correctness, progress and costs

The grammar invariant says that LEADING has consumed only spaces, while NUMBER has used the one sign opportunity and consumed a contiguous digit prefix. The numeric invariant says the negative accumulator equals the mathematical negative value of that prefix and remains within its selected limit. Every safe digit preserves both. A first nondigit returns the value of the maximal permitted prefix. If a prefix exceeds the range, more digits cannot make its magnitude smaller, so returning the clamp immediately is safe for this result-only contract.

The cursor advances at most once over each UTF-16 code unit. Time is O(n) in the worst case and auxiliary space is O(1). Empty input and an immediate invalid character are constant-time cases. These bounds use fixed-width Java arithmetic. Returning an arbitrary-precision value would need growing storage and a different arithmetic model. The checked adapter scans the full input alphabet first, so it has O(n) time even when the core parser could stop early.

## Choosing an alternative without changing the question

Java Integer.parseInt is a strict whole-token parser. It does not silently skip leading spaces, stop at trailing text or clamp out-of-range input. The official atoi problem also explicitly prohibits built-in string-to-number conversion. The [comparison guide](../../comparisons/prefix-parser-vs-java-integer.md) explains the contract difference without suggesting a built-in shortcut for that task.

Reverse Integer exercises the same pre-operation bound reasoning but returns zero on overflow and does not parse text. Its ordinary solution uses signed remainders and division without storing a 64-bit integer. Do not substitute its overflow policy for atoi. Likewise, adding a regex or a cache does not improve a single linear numeric-prefix scan.

## Boundaries, mistakes and revision

Trace empty text, only spaces, a bare sign, two signs, spaces after a sign, leading zeros, both signed limits and one beyond each limit. A negative sign with zero still returns numeric zero. A suffix after valid digits terminates conversion and never restarts it. Non-ASCII space and digits follow the stated library rule rather than an unstated locale rule.

Do not take abs of the signed minimum, accumulate into an unchecked long, use Character.isDigit with ASCII subtraction, or trim the entire string and assume the grammar stayed unchanged. A strict parser and a prefix parser can both be correct for different tasks. The result policy must be selected before the arithmetic code.

The [practice guide](../../problem-sets/integer-parsing-practice.md) contains verified Medium problems 8 and 7, increasing hints and separate original solutions. There is no invented Easy or Hard label. The tests compare both parsers with an independent regex-plus-BigInteger oracle, including exhaustive small inputs and long digit runs. These are local checks, not an online acceptance claim.

## Questions to answer from the contract

1. Why does a second sign terminate instead of changing the sign?
2. Why must the first digit be processed after leaving LEADING?
3. Why can the negative accumulator represent the signed minimum safely?
4. What does each of the two overflow guards protect?
5. Why does an early clamp remain correct without scanning every later digit?
6. Which cases would require a digit-seen flag or an ending cursor in the result?
7. Why is Integer.parseInt not an interchangeable implementation of this prefix grammar?
