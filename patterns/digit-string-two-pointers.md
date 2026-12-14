# Checking decimal symmetry with two character indices

## Central idea

Convert the nonnegative value to decimal text and compare the outer characters. Move both indices inward only after their equality has been checked.

## Why it works

Before each comparison, every pair outside [left,right] has matched. A mismatching pair proves the representation is not a palindrome. Otherwise moving inward preserves the invariant. When the indices meet or cross, every required pair has been checked; a middle character can match itself.

## Recognition clues

The question asks for symmetry in a sequence and allows reading both ends. If the input is already text, this avoids numeric reversal and its overflow concerns.

## Preconditions

The public template takes int and rejects negatives before conversion. Integer.toString produces a canonical decimal representation without leading zeroes. This is a strict character comparison, not filtering punctuation or ignoring case.

## Typical problem types

Numeric palindrome after conversion and exact character palindromes. Later general string problems may need different normalisation rules; those are not assumed here.

## Template implementation

```java
  public static boolean palindromeString(int value) {
    if (value < 0) return false;
    String digits = Integer.toString(value);
    int left = 0;
    int right = digits.length() - 1;
    while (left < right) {
      if (digits.charAt(left) != digits.charAt(right)) return false;
      left++;
      right--;
    }
    return true;
  }
```

This is an exact method excerpt from [DigitPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/DigitPatterns.java). Keep the owning class and its helpers, including the threshold table where used. Run `mvn -pl 03-basic-mathematics -am test` from the root. The excerpt alone is not a standalone class.

## Worked example

1221 gives text positions 0..3. Compare positions 0 and 3, both 1. Then compare 1 and 2, both 2. The indices cross, so return true. In 1231 the second pair mismatches.

## Step-by-step dry run

For 1231: (left=0,right=3) compares 1 with 1 and moves to (1,2). That pair compares 2 with 3 and returns false immediately. No characters need to be reversed.

## Pattern-specific diagram

![Diagram: digit string two pointers](diagrams/digit-string-two-pointers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["text 1 2 3 1<br/>left 0; right 3"] --> B["outer pair: 1 equals 1<br/>move both indices inward"]
 B --> C["left 1; right 2<br/>compare 2 with 3"]
 C --> D["mismatch proves false<br/>do not inspect a smaller interval"]
```

</details>

[Editable source](diagrams/digit-string-two-pointers.mmd).

## Complexity

Worst-case comparisons are O(d). The indices use O(1) workspace, but converting the numeric input allocates O(d) character storage; total extra space is O(d). When a caller supplies a pre-existing string, the comparison alone needs O(1) extra state.

## Common variants

Stop early on a mismatch, compare a supplied validated digit string without numeric parsing, or adapt the equality predicate for another explicitly stated text contract.

## Common mistakes

Calling this numeric-input method O(1) space ignores the newly allocated string. Comparing only the first and last characters is insufficient. Removing the minus sign silently would make negative numeric inputs pass against the official contract.

## Failure conditions

If conversion is forbidden, this approach is not allowed even though its answer would be correct. Canonical numeric conversion also cannot restore leading zeroes from an original input string.

## Alternative patterns

Half numeric reversal avoids digit storage. Full string reversal is another baseline but builds an additional representation rather than comparing in place.

## Practice problems

[Palindrome Number, Easy](../problem-sets/palindrome-number.md). Seeded full-int tests compare this string baseline with the arithmetic half-reversal implementation.

## Related patterns

[Half numeric reversal](reverse-number-palindrome.md) | [Two-pointer elimination](two-pointers.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
