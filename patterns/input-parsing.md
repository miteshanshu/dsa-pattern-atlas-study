# Parsing a declared token grammar

## Central idea

Translate bytes into values according to an explicit grammar. EOF, malformed data and numeric zero are different outcomes.

## Why it works

The parser advances through whitespace, an optional sign and one or more digits. Range checks preserve the invariant that the accumulated value stays inside the permitted signed-int representation.

## Recognition clues

Textual judge input, signed integer tokens, declared counts and a need to reject incomplete input.

## Preconditions

This parser accepts ASCII whitespace and decimal signed integers only. It borrows an InputStream and does not close it.

## Typical problem types

Integer token streams and count-prefixed arrays or test cases.

## Template implementation

```java
  public Integer nextInt() throws IOException {
    int c;
    do {
      c = read();
    } while (c != -1 && whitespace(c));
    if (c == -1) return null;
    boolean negative = c == '-';
    if (c == '-' || c == '+') c = read();
    if (c < '0' || c > '9') throw new IllegalArgumentException("Expected integer digit");
    // Accumulate negatively because MIN_VALUE has no positive int counterpart.
    int bound = negative ? Integer.MIN_VALUE : -Integer.MAX_VALUE;
    int multiplyBound = bound / 10, result = 0;
    while (c != -1 && !whitespace(c)) {
      if (c < '0' || c > '9') throw new IllegalArgumentException("Invalid integer character");
      int digit = c - '0';
      if (result < multiplyBound) throw new IllegalArgumentException("Integer overflow");
      result *= 10;
      if (result < bound + digit) throw new IllegalArgumentException("Integer overflow");
      result -= digit;
      c = read();
    }
    return negative ? result : -result;
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/FastInput.java). This class provides `FastInput.nextInt`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

The token -2147483648 is valid. The token -2147483649 is rejected. EOF before a token returns null.

## Step-by-step dry run

For token `-2147483648`, the sign selects bound -2147483648. Successive accumulated states are -2, -21, -214, -2147, -21474, -214748, -2147483, -21474836, -214748364 and -2147483648. At each digit, check the multiplication threshold before multiplying and the final bound before subtracting. For positive `2147483648`, the bound is -2147483647, so the final digit 8 is rejected rather than negating an unrepresentable positive int.

## Pattern-specific diagram

![Diagram: input parsing](diagrams/input-parsing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["skip ASCII whitespace"] --> B{"EOF before token?"}
 B -->|yes| C["return null"]
 B -->|no| D["read optional sign, require digit"]
 D --> E["checked negative accumulation"]
 E --> F["return int or reject malformed range"]
```

</details>

[Editable source](diagrams/input-parsing.mmd).

## Complexity

O(C) time for C consumed bytes under the fixed decimal grammar, with a constant 8192-byte buffer and fixed numeric state.

## Common variants

Required-token wrappers, line-oriented text parsing, locale-aware Scanner and arbitrary-precision token conversion.

## Common mistakes

Treating EOF as zero, allowing a sign without a digit, accepting partial tokens such as 12x or building an overflowing positive value before negation.

## Failure conditions

The ASCII grammar is not a general Unicode or locale-aware number parser. A line-sensitive format also cannot be reconstructed from integer tokens alone.

## Alternative patterns

Use Scanner or a line parser when its richer accepted language matches the input contract.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/running-sum.md). 

## Related patterns

[Buffered input without changing parsing semantics](buffered-input.md) | [Independent test cases with state reset](independent-cases.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
