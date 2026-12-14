# 940 Distinct Subsequences II

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

Given a string of 1 to 2000 lowercase letters, count the different non-empty subsequences, modulo 1000000007.

Example 1: abc gives 7, which are a, b, c, ab, ac, bc and abc.
Example 2: aba gives 6, which are a, b, ab, aa, ba and aba.
Example 3: aaa gives 3, which are a, aa and aaa.

![Diagram: 940 Distinct Subsequences II](../diagrams/generate-subsequences-solution-940.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read one character"] --> B
 B["Answers ending with it"] --> C
 C["Total plus one"] --> D
 D["Old endings are replaced"] --> E
 E["Total moves by the change"] --> F
 F["Answer modulo one billion seven"]
```

</details>

## Hints

<details>
<summary>Hint 1</summary>

The tree of the lesson keeps one answer per set of positions, so it counts 2 to the n answers with repeats.

</details>

<details>
<summary>Hint 2</summary>

Group the answers by the character they end with, and keep one number per letter.

</details>

<details>
<summary>Hint 3</summary>

When the next character is c, every answer that existed before can be extended by c, and the empty answer can become c.

</details>

<details>
<summary>Hint 4</summary>

So the answers ending with c become the old total plus one.

</details>

<details>
<summary>Hint 5</summary>

The answers that ended with c before are replaced, because the new ones already include them.

</details>

<details>
<summary>Hint 6</summary>

The total then moves by the new endings minus the old endings.

</details>

<details>
<summary>Hint 7</summary>

Take every step modulo 1000000007, and keep the difference positive by adding the modulus.

</details>

<details>
<summary>Hint 8</summary>

The empty answer is never counted, so the total starts at zero.

</details>

<details>
<summary>Hint 9</summary>

One pass over the string and 26 counters are enough, which is why 2000 characters are easy.

</details>

## The solution

```java
/** Exact judge adapter for LeetCode 940. */
class Solution {
    public int distinctSubseqII(String s) {
        final int mod = 1_000_000_007;
        long[] ending = new long[26];
        long total = 0;
        for (int i = 0; i < s.length(); i++) {
            int letter = s.charAt(i) - 'a';
            long previous = ending[letter];
            ending[letter] = (total + 1) % mod;
            total = ((total - previous + ending[letter]) % mod + mod) % mod;
        }
        return (int) total;
    }
}
```

## Why it is correct

After each character the counters say how many different non-empty answers end with each letter, and the total says how many different non-empty answers exist. When the next character is c, the answers that end with c become the old total plus one: every old answer can be extended by c, and the single character c is new. The old answers that ended with c are a subset of those, because extending an answer that ends with c by c again gives a different answer, and every old answer ending with c is the extension of its own prefix. So replacing the counter keeps it exact, and the total moves by the difference. A full argument by induction over the prefix shows the same.

## Cost

One pass over the string with 26 counters, so the time is the length and the space is constant. The subtraction is the part that keeps the count exact, because the answers that already ended with the character must not be counted twice.

## The honest edges

The test checks the class against a set of every subsequence on 200 random short strings and the three official examples, and runs one string of 2000 characters at the full size without an oracle, because a set of every subsequence is far too large. No online judge verdict is claimed.
