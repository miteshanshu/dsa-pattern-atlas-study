# Divide and Conquer Power

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Split the exponent in two: `x` to the `n` is `x` to the `n / 2` times `x` to the `n - n / 2`. Asking the two halves as two calls repeats the same work and makes `2n - 1` calls. Asking the half once and using the answer twice makes one call for each halving, which is about `log n` calls. The method is correct by induction on the exponent: the call for the half returns the right power, squaring it gives the power for an even exponent, and one more factor of `x` gives the power for an odd exponent. The exponent 0 returns the empty product, which is `1 % mod`. The calls stop because every exponent is smaller than its caller's.

## Recognition clues, uses and preconditions

Choose this when an answer is a power with a huge exponent, such as 2 to the `n` for `n` up to a billion, or when many powers of the same base are needed and the exponent can be split. The preconditions are a base and a modulus whose products fit in a `long`, which means both are below `2^31`, a non-negative exponent, and a base case for the exponent 0 that takes a modulus of 1 into account. If the exponent is small and the same power is needed for every index, a table of powers built from the one before is cheaper.

## Implementation contract

The template computes the power by one call for the exponent minus one, by two calls for the two halves, and by one call for the half used twice. It lists the returns of the last form and counts the calls of each form. The linear and two-call forms accept an exponent up to 2000, and the reuse form accepts any exponent up to `2^31 - 1`. It rejects other inputs with an `IllegalArgumentException`.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: divide and conquer power: x to the power n is x to the power n / 2 times x to the power n - n / 2. Asking the two halves as two calls repeats work and makes 2n - 1 calls, while solving one half and using it twice makes about log n calls. */
public final class DivideAndConquerPowerTemplate {
    /** The largest exponent accepted by the linear and two-call forms, so the call chain and the call count stay small. */
    public static final int MAX_LINEAR = 2000;

    private DivideAndConquerPowerTemplate() { }

    /** The power by one call for the exponent minus one, with n + 1 calls. */
    public static long linear(long base, int exponent, long mod) {
        check(base, exponent, mod, MAX_LINEAR);
        return linearFrom(base % mod, exponent, mod);
    }

    private static long linearFrom(long base, int exponent, long mod) {
        if (exponent == 0) return 1 % mod;
        return base * linearFrom(base, exponent - 1, mod) % mod;
    }

    /** The power by two separate calls for the two halves of the exponent, with 2n - 1 calls. */
    public static long twoCalls(long base, int exponent, long mod) {
        check(base, exponent, mod, MAX_LINEAR);
        return twoCallsFrom(base % mod, exponent, mod);
    }

    private static long twoCallsFrom(long base, int exponent, long mod) {
        if (exponent == 0) return 1 % mod;
        if (exponent == 1) return base % mod;
        long left = twoCallsFrom(base, exponent / 2, mod);
        long right = twoCallsFrom(base, exponent - exponent / 2, mod);
        return left * right % mod;
    }

    /** The power by one call for the half exponent, used twice, with about log n calls. */
    public static long reuse(long base, int exponent, long mod) {
        check(base, exponent, mod, Integer.MAX_VALUE);
        return reuseFrom(base % mod, exponent, mod);
    }

    private static long reuseFrom(long base, int exponent, long mod) {
        if (exponent == 0) return 1 % mod;
        long half = reuseFrom(base, exponent / 2, mod);
        long result = half * half % mod;
        if (exponent % 2 == 1) result = result * base % mod;
        return result;
    }

    /** The returns of the reuse form from the smallest exponent to the largest, as "return e value". */
    public static List<String> returnTrace(long base, int exponent, long mod) {
        check(base, exponent, mod, Integer.MAX_VALUE);
        List<String> events = new ArrayList<>();
        trace(base % mod, exponent, mod, events);
        return events;
    }

    private static long trace(long base, int exponent, long mod, List<String> events) {
        long result;
        if (exponent == 0) {
            result = 1 % mod;
        } else {
            long half = trace(base, exponent / 2, mod, events);
            result = half * half % mod;
            if (exponent % 2 == 1) result = result * base % mod;
        }
        events.add("return " + exponent + " " + result);
        return result;
    }

    /** The calls the linear form makes. */
    public static int linearCallCount(int exponent) {
        checkExponent(exponent, MAX_LINEAR);
        return exponent + 1;
    }

    /** The calls the two-call form makes. */
    public static int twoCallsCallCount(int exponent) {
        checkExponent(exponent, MAX_LINEAR);
        return exponent == 0 ? 1 : 2 * exponent - 1;
    }

    /** The calls the reuse form makes. */
    public static int reuseCallCount(int exponent) {
        checkExponent(exponent, Integer.MAX_VALUE);
        return 1 + bitLength(exponent);
    }

    private static int bitLength(int exponent) {
        return exponent == 0 ? 0 : 32 - Integer.numberOfLeadingZeros(exponent);
    }

    private static void checkExponent(int exponent, int limit) {
        if (exponent < 0 || exponent > limit) throw new IllegalArgumentException("exponent out of range: " + exponent);
    }

    private static void check(long base, int exponent, long mod, int limit) {
        if (base < 0 || base > Integer.MAX_VALUE) throw new IllegalArgumentException("base out of range: " + base);
        if (mod < 1 || mod > Integer.MAX_VALUE) throw new IllegalArgumentException("mod out of range: " + mod);
        checkExponent(exponent, limit);
    }
}
```

## Cost and limits

The reuse form makes the number of binary digits of the exponent plus one calls, so time is O(log n) and the stack is as deep. The two-call form makes `2n - 1` calls and the linear form `n + 1`, so both are O(n) in time. The two-call form is the lesson that splitting is not enough: the recurrence `T(n) = 2T(n / 2) + 1` grows like `n`, and `T(n) = T(n / 2) + 1` grows like `log n`. A loop over the exponent costs O(n) time with no stack.

![Diagram: the pattern](../12-recursion/diagrams/power-calculation-dc-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Exponent 0 returns 1 mod m"] --> B
 B["Split e into e / 2 and the rest"] --> C
 C["Ask for the half once"] --> D
 D["Use the half twice"] --> E
 E["Add a factor when e is odd"]
```

</details>

## Where it is used

The lesson [Power Calculation](../12-recursion/notes/08-power-calculation.md) walks the proof, the contract and the mistakes, and practices the template on problems 326, 2550 and 891. The general guide [Divide and Conquer](divide-and-conquer-analysis.md) covers how the combine step decides the cost, and the sibling guide [Recursive Binary Exponentiation](recursive-binary-exponentiation.md) shows the squaring form of the same power.
