# Recursive Binary Exponentiation

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Read the exponent bit by bit. When the exponent is even, square the base and halve the exponent, because `x` to the `2k` is `x * x` to the `k`. When it is odd, take one factor of the base out and the exponent becomes even. The exponent 0 returns the empty product, which is `1 % mod`. The method is correct by induction on the exponent: an odd call returns the base times the power at the exponent minus one, and an even call asks about the squared base at half the exponent, which is the same power. Every call has a smaller exponent, so the calls stop.

## Recognition clues, uses and preconditions

Choose this when the exponent is large and the work should follow its binary digits: powers modulo a prime, a count of ways that is 2 to the `n`, or the same product repeated. The preconditions are a base and a modulus below `2^31`, so each product is below `2^62` and fits in a `long`, a non-negative exponent, and a reduction after every product. A negative exponent needs an inverse and is not covered. The same idea also powers matrices, where the product is a matrix product.

## Implementation contract

The template returns the power by squaring the base, lists the returns of every call, gives the binary digits of the exponent, and counts the calls and the multiplications, for any exponent from 0 to `2^31 - 1`. It rejects a base or modulus out of range and a negative exponent with an `IllegalArgumentException`.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: binary exponentiation by recursion: an odd exponent takes one factor of the base out and an even exponent squares the base and halves the exponent, so the exponent loses one bit every two calls at most. */
public final class RecursiveBinaryExponentiationTemplate {
    private RecursiveBinaryExponentiationTemplate() { }

    /** The base to the power exponent modulo mod, for a base from 0 to 2^31 - 1, an exponent from 0 to 2^31 - 1 and a mod from 1 to 2^31 - 1. */
    public static long power(long base, int exponent, long mod) {
        check(base, exponent, mod);
        return powerFrom(base % mod, exponent, mod);
    }

    private static long powerFrom(long base, int exponent, long mod) {
        if (exponent == 0) return 1 % mod;
        if (exponent % 2 == 1) return base * powerFrom(base, exponent - 1, mod) % mod;
        return powerFrom(base * base % mod, exponent / 2, mod);
    }

    /** The returns of every call from the exponent 0 up, as "return base exponent value", where the base is the squared base of that call. */
    public static List<String> returnTrace(long base, int exponent, long mod) {
        check(base, exponent, mod);
        List<String> events = new ArrayList<>();
        trace(base % mod, exponent, mod, events);
        return events;
    }

    private static long trace(long base, int exponent, long mod, List<String> events) {
        long result;
        if (exponent == 0) result = 1 % mod;
        else if (exponent % 2 == 1) result = base * trace(base, exponent - 1, mod, events) % mod;
        else result = trace(base * base % mod, exponent / 2, mod, events);
        events.add("return " + base + " " + exponent + " " + result);
        return result;
    }

    /** The binary digits of the exponent, which decide which calls take a factor out. */
    public static String exponentBits(int exponent) {
        if (exponent < 0) throw new IllegalArgumentException("exponent out of range: " + exponent);
        return Integer.toBinaryString(exponent);
    }

    /** The calls made, which is the number of binary digits plus the number of ones, and 1 for the exponent 0. */
    public static int callCount(int exponent) {
        if (exponent < 0) throw new IllegalArgumentException("exponent out of range: " + exponent);
        return exponent == 0 ? 1 : (32 - Integer.numberOfLeadingZeros(exponent)) + Integer.bitCount(exponent);
    }

    /** The multiplications made, which is callCount - 1 for an exponent above 0 and 0 for the exponent 0. */
    public static int multiplicationCount(int exponent) {
        return exponent == 0 ? 0 : callCount(exponent) - 1;
    }

    private static void check(long base, int exponent, long mod) {
        if (base < 0 || base > Integer.MAX_VALUE) throw new IllegalArgumentException("base out of range: " + base);
        if (mod < 1 || mod > Integer.MAX_VALUE) throw new IllegalArgumentException("mod out of range: " + mod);
        if (exponent < 0) throw new IllegalArgumentException("exponent out of range: " + exponent);
    }
}
```

## Cost and limits

The calls number the binary digits of the exponent plus the ones, and one for the exponent 0, so the largest exponent `2^31 - 1` makes 62 calls. The multiplications are one fewer than the calls for an exponent above 0. The stack is as deep as the calls, so it never passes 62. The loop form over the bits does the same multiplications with no stack.

![Diagram: the pattern](../12-recursion/diagrams/power-calculation-be-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Exponent 0 returns 1 mod m"] --> B
 B["Odd: take out one factor of x"] --> C
 C["Even: square x, halve e"] --> D
 D["Reduce after each product"] --> E
 E["The digits of e drive the calls"]
```

</details>

## Where it is used

The lesson [Power Calculation](../12-recursion/notes/08-power-calculation.md) walks the proof, the contract and the mistakes, and practices the template on problems 326, 2550 and 891. The earlier guide [Binary exponentiation](binary-exponentiation.md) treats the loop form over the exponent bits, and the sibling guide [Divide and Conquer Power](divide-and-conquer-power.md) shows the half-exponent form of the same power.
