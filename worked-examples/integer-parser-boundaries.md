# Integer Parser Boundary Traces

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

## Meaning first, arithmetic second

The parser state describes what may be consumed next. The negative accumulator describes the numeric prefix already consumed. Those are different facts. For `" -042tail7"`, a minus is allowed after the space, digits are allowed after the sign, and the t ends conversion. The final 7 is never considered as part of a new number.

![Diagram: trace space sign digits and stopping suffix](../05-strings/diagrams/integer-parser-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Space: remain LEADING"] --> B["Minus: NUMBER and negative sign"]
    B --> C["Zero: result 0"]
    C --> D["Four: result -4"]
    D --> E["Two: result -42"]
    E --> F["Letter t: return -42 and stop"]
```

</details>

|Character|State after step|Negative result|
|---|---|---|
|space|LEADING|0|
|-|NUMBER|0|
|0|NUMBER|0|
|4|NUMBER|-4|
|2|NUMBER|-42|
|t|return|-42|

There is no arithmetic operation for the sign and no reason to scan tail 7 after the result is settled. Leading zeros are consumed but leave the value unchanged. Input `"+ 12"` enters NUMBER at plus and terminates at the space with zero. It does not go back to LEADING. Input `"42"` must process its first 4 in the same iteration that changes the state.

## Exact minimum versus one below it

With a minus sign, the lower limit is -2147483648. Before appending the last digit of -2147483648, the current result is -214748364. The first check compares it with -214748364, so multiplication is allowed. The multiplied value is -2147483640. For digit eight, `limit + digit` is -2147483640, so equality passes. Subtraction gives the exact minimum.

For -2147483649, the multiplied prefix is the same, but digit nine gives threshold -2147483639. The prefix is smaller than that threshold, so the parser clamps before subtraction. It does not first calculate an unrepresentable -2147483649. The sign-specific return is Integer.MIN_VALUE.

## Exact maximum versus one above it

For a positive sign, keep the accumulator negative but choose limit -2147483647. The final digit seven of 2147483647 passes because both multiplied prefix and `limit + 7` are -2147483640. The final negative result is -2147483647, and negating it gives Integer.MAX_VALUE.

The final digit eight makes `limit + 8` equal -2147483639, so the same prefix fails. Returning Integer.MAX_VALUE is the requested clamp. Negating Integer.MIN_VALUE is never needed on the positive path. This is why sharing the negative limit for both signs would be an off-by-one bug.

## A longer prefix fails before multiplication

Suppose the accumulator is -214748365 and another digit is about to arrive. It is already smaller than either permitted `limit / 10` threshold. The first guard returns the clamp before multiplying by ten. The second guard is for a different boundary, a safe multiplication followed by an unsafe digit subtraction. Both are needed.

A string of ten thousand nines therefore does not overflow int or long in either parser. The result clamps as soon as its digit prefix is too large. A string of ten thousand zeros followed by 42 does need the full scan, but its accumulator remains bounded at every step.

## Reverse Integer has a different result policy

For -123, `value % 10` gives -3, then -2, then -1 as `value /= 10` moves through -12, -1 and zero. The output prefixes are -3, -32 and -321. There is no absolute-value conversion and no long temporary. This uses Java's signed remainder and truncating division rules.

At reversed prefix 214748364, a next digit seven fits and eight does not. At -214748364, a next digit -8 fits and -9 does not. A prefix already beyond those thresholds is rejected before multiplication. Reverse Integer returns zero for that failure, not a saturated boundary. Follow the [overflow guide](../patterns/decimal-overflow-handling.md) for the exact implementation.

## Reproduce the final results

Run the [demo](../05-strings/src/main/java/atlas/strings/IntegerParsingDemo.java) after `mvn -pl 05-strings -am clean verify`. From the repository root, use `java -cp 05-strings/target/classes atlas.strings.IntegerParsingDemo`. It prints -42, 2147483647, 0 and -321 on separate lines. The [core tests](../05-strings/src/test/java/atlas/strings/IntegerParsingTest.java) compare both parsers with an independent regex-and-BigInteger oracle. They do not use one parser's answer as proof of the other.

Return to the [main note](../05-strings/notes/18-string-to-integer-conversion.md) for the full contract, [state tracking](../patterns/integer-parser-state-tracking.md) for permission changes, and [practice](../problem-sets/integer-parsing-practice.md) for the independent judge classes.
