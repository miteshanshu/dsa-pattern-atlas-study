# Solution: Find Kth Bit in Nth Binary String (1545)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1545](../diagrams/basic-recursion-solution-1545.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Base case: S(1) is 0"] --> B
 B["Middle position holds 1"] --> C
 C["Left half: same bit in S(n-1)"] --> D
 D["Right half: mirrored bit, flipped"]
```

</details>

## Problem and contract

[Problem 1545](https://leetcode.com/problems/find-kth-bit-in-nth-binary-string/) defines `S(1) = "0"` and `S(i) = S(i - 1) + "1" + reverse(invert(S(i - 1)))` for `i > 1`, and asks for the k-th bit of `S(n)`. Official examples: `n = 3, k = 1` gives `"0"`, and `n = 4, k = 11` gives `"1"`. Official constraints: `1 <= n <= 20` and `1 <= k <= 2^n - 1`.

## Approach

Do not build the string. The length of `S(n)` is `2^n - 1` and its middle position is `2^(n - 1)`. If `n == 1`, return `'0'`. If `k` is the middle, return `'1'`. If `k` is before the middle, the bit is the k-th bit of `S(n - 1)`. If `k` is after the middle, the bit is the opposite of the bit at position `length - k + 1` of `S(n - 1)`, because the right half is the reversed and inverted left half. Each call makes exactly one call with `n - 1`, so the depth is at most 20.

## Native code

```java
/** Standalone solution: the middle bit is 1, the left half is the previous string, and the right half is its reverse with every bit flipped. */
public final class KthBit {
    public char findKthBit(int n, int k) {
        if (n == 1) return '0';
        int length = (1 << n) - 1;
        int middle = 1 << (n - 1);
        if (k == middle) return '1';
        if (k < middle) return findKthBit(n - 1, k);
        return findKthBit(n - 1, length - k + 1) == '0' ? '1' : '0';
    }
}
```

## Complexity

O(n) time and O(n) stack depth, with no string built. The method name `findKthBit` returns a `char`, and the official answer is the same digit as a string.

## What was tested

The official examples above, every pair of `n` from 1 to 12 and `k` from 1 to `2^n - 1` against a built string, and `n = 20` at the middle position, in the module tests, plus 30000 random cases from a separate harness (seed 1039).

## Mistakes to avoid

- Mirroring with `length - k` instead of `length - k + 1`: positions are 1-indexed.
- Forgetting to flip on the right half.
- Flipping on the left half.
- Using `n` instead of `n - 1` for the length of the half.
- Building the whole string for `n = 20`, which has over a million characters and is not needed.
