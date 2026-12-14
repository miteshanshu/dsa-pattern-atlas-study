# Solution: Find the Closest Palindrome (564)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 564](../diagrams/palindrome-solution-564.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the left half of the number"] --> B
 B["Change it by minus one, zero and plus one"] --> C
 C["Mirror each half onto the right"] --> D
 D["Add 9s one shorter and 1 0s 1 longer"] --> E
 E["Take the closest, the smaller on a tie"]
```

</details>

## Problem and contract

[Problem 564](https://leetcode.com/problems/find-the-closest-palindrome/) gives a string `n` for an integer, and asks for the closest integer, not including itself, that is a palindrome, with the smaller one on a tie. Official examples: `123` gives `121`, and `1` gives `0`. Official constraints: `1 <= n.length <= 18`, `n` has only digits with no leading zero, and its value is in the range from 1 to `10^18 - 1`.

## Approach

A palindrome of the same length is decided by its left half, so the closest ones come from the left half as it is, one less and one more. Each is written onto the right half by a recursion on the two ends: the right item copies the left item, then the call moves inward. A half that changes its number of digits is dropped. Two more candidates cover the change of length: the all-nines number one digit shorter, and `1`, zeros and `1` with one digit more. The number itself is dropped, and the closest of the rest is returned, the smaller one on a tie.

## Native code

```java
/** Standalone solution: the closest palindrome is one of five candidates. Three come from the left half, which is mirrored onto the right half by a recursion on the two ends, after changing the half by minus one, zero and plus one. The other two are the all-nines number one digit shorter and the number one followed by zeros and a one that is one digit longer. */
public final class ClosestPalindrome {
    public String nearestPalindromic(String n) {
        int len = n.length();
        long value = Long.parseLong(n);
        long half = Long.parseLong(n.substring(0, (len + 1) / 2));
        long[] candidates = {
            pow10(len - 1) - 1,
            pow10(len) + 1,
            mirror(half - 1, len),
            mirror(half, len),
            mirror(half + 1, len)
        };
        long best = -1;
        for (long c : candidates) {
            if (c == value || c < 0) continue;
            if (best < 0 || Math.abs(c - value) < Math.abs(best - value)
                || (Math.abs(c - value) == Math.abs(best - value) && c < best)) best = c;
        }
        return Long.toString(best);
    }

    private long pow10(int e) {
        long r = 1;
        for (int i = 0; i < e; i++) r *= 10;
        return r;
    }

    private long mirror(long half, int len) {
        if (half <= 0) return -1;
        char[] a = new char[len];
        String h = Long.toString(half);
        if (h.length() != (len + 1) / 2) return -1;
        for (int i = 0; i < h.length(); i++) a[i] = h.charAt(i);
        fill(a, 0, len - 1);
        return Long.parseLong(new String(a));
    }

    private void fill(char[] a, int left, int right) {
        if (left >= right) return;
        a[right] = a[left];
        fill(a, left + 1, right - 1);
    }
}
```

## Complexity

Time O(L^2) for a number of L digits, at most 18, so it is constant in practice. Space O(L), with at most 9 calls waiting in each mirror. The recursion only writes the mirror, so this is a weak fit for the technique.

## What was tested

The official examples above, `99` giving `101`, `100` giving `99`, `1000` giving `999`, every number from 1 to 30000 against an outward scan, and the largest input, in the module tests, plus 30000 random cases from a separate harness (seed 1044). In that harness the large values are checked by a different formulation, the next palindrome above and below by moving the half by one with a carry. It shares the idea of the left half with the solution, so it is not independent of that idea. Numbers up to seven digits are also checked by an outward scan.

## Mistakes to avoid

- Forgetting the two candidates of another length, such as 99 for 100 and 101 for 99.
- Returning the number itself when it is a palindrome. The problem excludes it.
- Taking the larger palindrome on a tie. The smaller one is right.
- Letting a half gain a digit. Drop that candidate, because the longer number covers it.
