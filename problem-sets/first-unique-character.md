# First unique character practice

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Easy, First Unique Character in a String, 387

[Official problem](https://leetcode.com/problems/first-unique-character-in-a-string/). Current official metadata identifies 387 as Easy and not paid-only. Return the index of the first non-repeating character, or -1 if none exists. The current input is a nonempty lowercase English string of length at most 100000. All three official examples and the Java firstUniqChar signature were inspected.

This is the direct Frequency Counting + Second Pass exercise. Its alphabet makes a 26-slot array valid. Its firstness requirement refers to original positions, so choosing the first count-array slot equal to one would be wrong. The repository library also supports empty input and separately named arbitrary-unit and decoded contracts. Those are extensions, not claims about the official statement.

## Increasing hints

1. Separate the word first from the phrase non-repeating. One is an order condition and one is a multiplicity condition.
2. Determine final counts before selecting a position. A later occurrence can invalidate a prefix singleton.
3. Keep counts in 26 slots under this exact alphabet contract. A count of one identifies an eligible value.
4. Scan s from index zero upward and return the first index whose value has final count one. If the scan finishes, return -1.

The [main lesson](../05-strings/notes/08-first-non-repeating-character.md) proves why these conditions are sufficient. The [order comparison](../comparisons/unique-order-vs-frequency.md) gives a case where alphabet order and input order disagree.

![Diagram: Lowercase problem 387 uses two passes and a missing sentinel](../05-strings/diagrams/first-unique-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[387 lowercase English] --> B[Count all positions]
 B --> C[Scan original positions]
 C --> D{Position remains?}
 D -->|No| G[Return minus one]
 D -->|Yes| E{Its count is one?}
 E -->|Yes| F[Return its index]
 E -->|No| H[Advance one position]
 H --> D
```

</details>

[Editable source](../05-strings/diagrams/first-unique-practice.mmd).

## Original Java solution

```java
class Solution {
    public int firstUniqChar(String s) {
        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) counts[s.charAt(i) - 'a']++;
        for (int i = 0; i < s.length(); i++) {
            if (counts[s.charAt(i) - 'a'] == 1) return i;
        }
        return -1;
    }
}
```

The first loop reads every occurrence. The second loop returns only after global uniqueness has been established. Counts never change during selection. The method uses Theta(n) time and 26 int slots, so O(1) auxiliary space under the problem's fixed alphabet. The int result is the original index. No input copy or sorting is needed.

## Official example checks

For `leetcode`, l occurs once and is already at the first position, so the result is 0. For `loveleetcode`, l and o repeat, while v occurs once at index 2, so the result is 2. For `aabb`, both values repeat and the result is -1. The standalone assembly is compiled separately from the library and all three expected results are checked locally.

The repository tests go further with exhaustive ternary strings through length eight, seeded arbitrary-unit and surrogate-heavy strings, null and invalid lowercase input, all UTF-16 unit values, late singletons and large repeated counts. Those tests support the reusable library contracts. They do not constitute an online judge acceptance claim.

## Mistakes to catch before submitting

Return -1 for no singleton, not zero. Do not toggle presence and confuse odd frequency with count one. Do not select by alphabet order. Do not return a character code when the signature asks for an index. Under the official lowercase guarantee, s.charAt(i) minus 'a' is a valid array offset. That indexing is not valid for arbitrary Java Strings.

No unrelated Medium or Hard problem is included simply to fill a difficulty heading. Later substring and duplicate-removal source rows require different invariants and remain separate. Continue with the [pattern](../patterns/frequency-counting-second-pass.md) and [trace](../worked-examples/first-unique-trace.md).
