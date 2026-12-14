[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 08. Power of Two

## The problem in one line

One less than a power of two turns its single one into a zero and every zero below it into a one, so and-ing the value with one less than itself answers zero for a power and something non-zero for everything else.

## Why it works

Sixteen is `10000`. Fifteen is `01111`. Every position that holds a one in sixteen holds a zero in fifteen, so the and is `00000`. A value with two or more ones keeps at least one of them through the and, because only the lowest one is turned off by the subtraction. That is the whole check: `n & (n-1) == 0` and `n > 0`.

The two guards matter. Zero passes the and test, because `0 & -1` is zero, and zero is not a power of two. A negative value has its sign bit set, so it never passes the positive guard.

## The three ways to count

- [Clearing the lowest set bit](../explanations/pw-clearing.md) costs one step per one, which is one step for a power.
- Shifting and counting costs one step per bit of the value, which is the width.
- [Asking the machine](../explanations/pw-check.md) for the count costs no steps at all.

All three answer the same number. The [comparison](../comparisons/pw-forms.md) puts their costs side by side, and the [worked ledger](../worked-examples/pw-ledger.md) counts sixteen three ways.

## The code

```java
    /** And-ing with one less clears the lowest set bit, so one step is all a power takes. */
    public static PowStats byClearing(int n) {
        require(n);
        int steps = 0;
        int value = n;
        while (value != 0) {
            value = value & (value - 1);
            steps++;
        }
        return new PowStats(steps, steps, steps == 1);
    }
```

## Where it goes wrong

- Testing `n & (n-1) == 0` without `n > 0`, which calls zero a power.
- Writing the subtraction as a negation of the value.
- Clearing the highest one instead of the lowest, which is a different number.
- Reading a shift loop's steps as the number of ones, when its steps are the width.

![Diagram: value, the two guards, the and](../diagrams/08-power-of-two.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Value n] --> B{n greater than zero}
  B -->|no| C[Not a power]
  B -->|yes| D[And n with n minus one]
  D --> E{Result zero}
  E -->|yes| F[Power of two]
  E -->|no| C
```

</details>
