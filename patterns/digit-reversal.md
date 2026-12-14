# Reversing a signed number with a checked accumulator

## Central idea

Append each consumed trailing digit to a new number. The update is result * 10 + digit. Unlike extraction into an array, this numeric result cannot retain leading zeroes.

## Why it works

After each successful append, the accumulator represents exactly the consumed digits in reversed order. Division removes one source digit. The signed remainder and accumulator share the input sign, so there is no later cancellation that could rescue an overflowing intermediate. Checked multiply and add reject the update before a wrapped result is returned.

## Recognition clues

The output is the decimal digits in reverse order, often with a required overflow rule. Read that rule before selecting the accumulator type: throwing, returning zero and returning a wider answer are different APIs.

## Preconditions

Every signed long is accepted as input, but a reversed result outside long throws ArithmeticException. Zero returns zero. This is not the no-64-bit LeetCode 7 adapter; that separate implementation checks int boundaries before arithmetic.

## Typical problem types

Signed numeric reversal, arithmetic digit transformations and full-reversal baselines for palindrome checks. A textual reversal with retained formatting is a different contract.

## Template implementation

```java
  public static long reverseChecked(long value) {
    long reversed = 0;
    long remaining = value;
    while (remaining != 0) {
      reversed = Math.addExact(Math.multiplyExact(reversed, 10), remaining % 10);
      remaining /= 10;
    }
    return reversed;
  }
```

This is an exact method excerpt from [DigitPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/DigitPatterns.java). Keep the owning class and its helpers, including the threshold table where used. Run `mvn -pl 03-basic-mathematics -am test` from the root. The excerpt alone is not a standalone class.

## Worked example

-1200 reverses to -21. The first two extracted zeroes do not create a numeric prefix. Long.MIN_VALUE reverses to -8085774586302733229, which is representable; a minimum input is not automatically an overflow case.

## Step-by-step dry run

Start remaining=-1200 and result=0. Remainders 0,0,-2,-1 produce results 0,0,-2,-21. The quotient sequence is -120,-12,-1,0. Each transition consumes one decimal digit.

## Pattern-specific diagram

![Diagram: digit reversal](diagrams/digit-reversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["input -1200; result 0"] --> B["consume 0, then 0<br/>result remains 0"]
 B --> C["checked append of -2<br/>result -2"]
 C --> D["checked append of -1<br/>result -21"]
 D --> E["quotient zero<br/>return -21"]
```

</details>

[Editable source](diagrams/digit-reversal.mmd).

## Complexity

O(d) checked arithmetic operations consume d input digits. Only the accumulator, quotient and current remainder are retained, so auxiliary space is O(1). Returning a numeric value does not allocate O(d) output.

## Common variants

Use int-only prechecks and a zero sentinel for LeetCode 7. Use an explicit success/result type when zero is a valid answer and a failure must be distinguishable. A string variant retains formatting but allocates digit storage.

## Common mistakes

Checking after overflow is too late. Negating a minimum signed value is not a safe way to remove its sign. Widening the implementation also violates a judge that explicitly forbids 64-bit state.

## Failure conditions

A mathematically valid reversed integer need not fit the selected primitive type. The API must define that failure. The numeric representation also deliberately discards trailing input zeroes from the new leading position.

## Alternative patterns

For a yes/no palindrome question, compare only half the number instead of building the full reversal. For preserved leading zeroes or separators, use validated characters.

## Practice problems

[Reverse Integer, Medium](../problem-sets/reverse-integer.md) uses an int-only guard and returns zero. [Palindrome Number, Easy](../problem-sets/palindrome-number.md) can avoid full reversal.

## Related patterns

[Half-reversal comparison](reverse-number-palindrome.md) | [Checked arithmetic](checked-arithmetic.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
