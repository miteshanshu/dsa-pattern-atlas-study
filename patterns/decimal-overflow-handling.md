# Decimal Overflow Handling

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

## Check before the operation that can lose information

For an int accumulator, computing `value * 10 + digit` and checking afterward is too late. Overflow has already replaced the mathematical result with a fixed-width value. Java's integer operators do not signal overflow automatically. The sign can change, but it can also remain plausible. A sign check is not a general proof of safety.

The required response belongs to the problem contract. Atoi saturates to Integer.MIN_VALUE or Integer.MAX_VALUE. Reverse Integer returns zero. A strict library parser throws for an out-of-range token. Detecting the same numeric event does not make those policies interchangeable.

![Diagram: protect multiplication then digit subtraction](../05-strings/diagrams/decimal-overflow-guards.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Negative accumulator result and next digit d"] --> B{"result less than limit divided by 10?"}
    B -->|Yes| X["Return sign-specific clamp"]
    B -->|No| C["Multiply result by 10"]
    C --> D{"result less than limit plus d?"}
    D -->|Yes| X
    D -->|No| E["Subtract d safely"]
    E --> F["Continue digit prefix"]
```

</details>

## Signed asymmetry explains the representation

Java int spans -2147483648 through 2147483647. The negative side has one extra magnitude. A positive int accumulator cannot hold 2147483648 before applying a minus sign. Taking the absolute value of Integer.MIN_VALUE does not create that missing positive value.

Instead, maintain `result = -magnitude` throughout digit conversion. For a negative result the lower limit is Integer.MIN_VALUE. For a positive result it is -Integer.MAX_VALUE, because the final answer will negate it. The invariant is `limit <= result <= 0` after every accepted digit.

For a next decimal digit d in 0 through 9, the update is `10 * result - d`. Protect it in two steps. First require `result >= limit / 10`. Java divides negative integers toward zero, so this threshold is the ceiling of the mathematical lower bound. If result is smaller, multiplying by ten cannot remain within the selected range. Once multiplication is safe, require `10 * result >= limit + d`. Subtracting d then stays at least limit. Both comparisons happen before the operation they protect.

At the negative boundary prefix -214748364 followed by digit 8, multiplication gives -2147483640 and the second threshold is also -2147483640. Equality is allowed, so subtracting eight produces Integer.MIN_VALUE. For the positive sign, the lower limit is -2147483647. The same final digit eight fails the second check and clamps to Integer.MAX_VALUE. The [state-machine code](integer-parser-state-tracking.md) keeps these exact checks separate.

## A bounded long baseline is also valid

The indexed parser stores a nonnegative long magnitude and selects a maximum of either 2147483647 or 2147483648. It requires `magnitude <= (limit - digit) / 10` before `magnitude * 10 + digit`. Passing proves the new magnitude is at most limit. The accumulator never grows beyond that small limit, even for ten thousand input digits.

Merely changing int to long and checking at the end is not enough. An arbitrary-length decimal string can overflow long too. BigInteger is useful as an independent test oracle here, not as the manual-conversion production solution required by the official task.

## Implementation reasoning

Reverse Integer forbids a 64-bit stored value in its environment. Keep the signed input and take `value % 10`; negative inputs produce negative remainder digits. Division by ten truncates toward zero, so the input moves to zero without taking an absolute value.

## Template implementation

```java
    public static int reverseChecked(int value) {
        int reversed = 0;
        while (value != 0) {
            int digit = value % 10;
            value /= 10;
            if (reversed > Integer.MAX_VALUE / 10
                    || (reversed == Integer.MAX_VALUE / 10 && digit > 7)
                    || reversed < Integer.MIN_VALUE / 10
                    || (reversed == Integer.MIN_VALUE / 10 && digit < -8)) return 0;
            reversed = reversed * 10 + digit;
        }
        return reversed;
    }
```

Before appending a signed digit, a reversed prefix above 214748364 is unsafe to multiply by ten. At equality, a digit above seven is unsafe. The lower boundary is -214748364, with final digit no smaller than -8. The current prefix and next digit have a consistent sign, so these guards cover both multiplication and addition. The result is zero on overflow, not a clamp.

For -123, the successive digits are -3, -2 and -1. The reversed prefixes are -3, -32 and -321. No positive magnitude or long temporary is needed. For an input whose reversed mathematical value is outside int, the guard returns zero before corrupting the accumulator.

## Complexity and boundaries

Atoi is O(n) worst-case time and O(1) auxiliary space for input length n. It may return early after saturation. Reverse processes one decimal digit per iteration, so it takes O(d) time and O(1) space for d digits. A signed Java int has at most ten decimal digits, making that loop fixed-bounded in the Java model. Do not confuse the number of digits with the numeric value.

Boundary tests must straddle both limits, not just test one very large positive string. Include -2147483648, -2147483649, 2147483647 and 2147483648, leading zeros and trailing junk. Reverse tests should include both signed extrema and large values whose reversal still fits. The [worked boundary trace](../worked-examples/integer-parser-boundaries.md) and [verified practice](../problem-sets/integer-parsing-practice.md) connect each guard to its contract.
