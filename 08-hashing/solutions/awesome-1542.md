# 1542: exact parity and ten neighboring masks

[Hashing](../README.md) | [Repository](../../README.md)

[Find Longest Awesome Substring](https://leetcode.com/problems/find-longest-awesome-substring/) is Hard 1542. The official input is a digit string of length 1 through 100000. A substring is awesome when its characters can be rearranged into a palindrome. It need not already be a palindrome.

A direct baseline extends every left boundary, updates ten digit counts and checks how many are odd. Its O(10 n squared) time is quadratic for this fixed alphabet, and O(10) auxiliary space is constant. A rearranged palindrome pairs equal characters on both sides. At most one unpaired character can occupy the centre. Therefore the condition is at most one odd frequency, not exact equality of all digit counts.


![Diagram: exact boundary-state reasoning](../diagrams/awesome-1542.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Flip the current digit bit
at right boundary j"] --> B["Check same earlier mask
zero odd counts"]
 B --> C["Also check ten one-bit neighbors
one odd count"]
 C --> D["Take earliest matching boundary
maximise j minus i"]
 D --> E["Record current mask
only when unseen"]
```

</details>

[Editable diagram](../diagrams/awesome-1542.mmd).

## Derive the small state neighborhood

Use bit d to store whether digit d occurred an odd number of times in the prefix. Reading d flips that bit. XOR of two prefix masks gives parity inside their intervening range. Zero XOR means all counts are even. A one-bit XOR means exactly one digit has an odd count. For the current mask, test the identical earlier mask and all ten masks formed by flipping one bit.

Keep the earliest boundary for every mask, because the task asks for maximum length. The array has 1024 entries. Fill them with -1 for unseen, then put mask 0 at boundary 0. Positions are boundary counts, so 0 is not confused with unseen. For every new character, query the exact mask and ten neighbors before storing its first boundary. A one-character string finds the initial mask through its one-bit neighbor and returns 1. Equality alone would miss it.

## Dry run with 3242415

After the first 3, mask is bit 3 and the one-bit neighbor 0 gives length 1. After 32 the mask has bits 3 and 2, so it cannot use initial boundary 0. At boundary 6, the prefix 324241 has odd digits 3 and 1. Earlier boundary 1, after the first 3, has only bit 3. Their XOR is bit 1, so substring 24241 of length 5 is valid. No length 6 or 7 span qualifies, giving result 5. The official inputs 12345678 and 213123 give 1 and 6. All three fixtures run in both packaged and native checks.

## Proof, cost and failure modes

Every valid range has zero or one odd digit, so its earlier prefix mask is in exactly the queried set. Every queried match has the required parity, so it can form a palindrome after rearrangement. Earliest positions maximise each eligible length. Taking the largest over all right boundaries gives the global answer.

Time is O(10 n+1024) including initialisation. Auxiliary space is O(1024), independent of input length, because the alphabet is fixed to ten ASCII digits. This is not a generic constant bound for arbitrary Unicode alphabets. The implementation rejects non-ASCII digits even if they are described as digits by another character API. Null is rejected and empty input returns 0 as an extension. No mutable map or string copy is retained across calls.

Do not test only mask 0 at the current prefix. A valid substring can start anywhere. Do not overwrite earliest positions, shift by a raw character code, use count equality when only parity matters, or claim the original substring must already be a palindrome. Exact parity deliberately forgets order. It cannot answer longest palindromic substring without rearrangement.

Thirty thousand local random cases compare against independent count-array enumeration. The native class independently passes another 30000 queries, the official examples and a 100000-character repeated digit stress. Local success is not an online acceptance verdict.


## Exact native Java class

[Standalone source](../judge/awesome-1542/Solution.java). Compile this separately from other Solution classes.

```java
import java.util.Arrays;
import java.util.Objects;

class Solution {
    public int longestAwesome(String s) {
        Objects.requireNonNull(s, "s");
        int[] first = new int[1 << 10];
        Arrays.fill(first, -1); // -1 means unseen, boundary zero is a real position.
        first[0] = 0;
        int mask = 0, best = 0;
        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            if (digit < 0 || digit > 9) throw new IllegalArgumentException("ASCII digits required");
            mask ^= 1 << digit;
            int boundary = i + 1;
            if (first[mask] >= 0) best = Math.max(best, boundary - first[mask]);
            for (int bit = 0; bit < 10; bit++) {
                int neighbor = mask ^ (1 << bit);
                if (first[neighbor] >= 0) best = Math.max(best, boundary - first[neighbor]);
            }
            if (first[mask] < 0) first[mask] = boundary;
        }
        return best;
    }
}
```


[Main lesson](../notes/19-count-equal-prefix-states.md) | [Practice route](../problem-sets/equal-state-practice.md)
