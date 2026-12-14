# 443: read the complete run before emitting its shorter encoding

[Two pointers chapter](../README.md) | [Repository](../../README.md)

[String Compression](https://leetcode.com/problems/string-compression/) is Medium 443. The input is a mutable char array of length 1 through 2000. For each maximal group of equal consecutive characters, write its character and its decimal count when the count exceeds 1. Return the new prefix length. The tail is ignored. The solution must use constant extra space. Letters, digits and symbols are allowed.

## Why the read position gets ahead

Building a StringBuilder encoding then copying it back is an O(n)-time baseline using O(n) auxiliary space. It does not satisfy the constant-extra-space requirement. Instead let read consume an entire run before write emits anything. Save the run character and start index. Scan to the first different character or the end. count=read-start is the run length.

Emit the saved character. For count>1, emit the decimal remainders and reverse that digit segment. For 12, the remainders are 2 then 1, and reversing yields 1 then 2. No count string, char helper array or recursion is allocated. Reverse only the digits, not the run character or previously committed output.

## Safety and correctness proof

At a run boundary, the prefix before write encodes all completed original runs, and input from read onward is unchanged. A length 1 run emits one cell. For k>=2, one character plus decimalDigits(k) uses at most k cells. Thus this run's output fits within its fully consumed input. The writes cannot overtake the run end, and later unread runs remain intact. The saved character remains available even if its original cell is overwritten.

After emission, the prefix encodes one more complete maximal run. Repeating covers all runs exactly once. read strictly advances by each positive run length, so termination follows. Every input cell is scanned once; the number of emitted digits and reversed digit cells is O(n), giving O(n) total time and O(1) auxiliary space. The output remains inside the same char array. This is code-unit run encoding, not a claim about Unicode graphemes or a uniquely decodable general-purpose format.

## Official examples and a boundary

For aabbccc, consume aa then emit a2; consume bb then emit b2; consume ccc then emit c3. Return 6 with a2b2c3. For a, return 1 with a and no 1. For a followed by twelve b values, emit a then b12, return 4. A run of ten becomes x10, not x followed by one numeric char 10. At digit boundaries 9 to 10 and 99 to 100, the number of output cells increases but still does not exceed the consumed run length.

An empty array returns 0 as a safe extension. The native judge supplies nonnull input; the core rejects null explicitly. Tail cells are unspecified. Rerunning compression over the full physical array would include stale input and is not a valid chaining operation. Use the returned prefix length.

## Checks and revision

The native assembly passes 30000 independent run-builder queries plus all three official examples, digit boundaries and a200000-cell run. The packaged adapter and core additionally test digit input, nul code units, all short three-code-unit arrays and supplementary-character caveats. These are local checks, not online verdicts.

Common mistakes are emitting 1, forgetting the last run, scanning after overwriting unread cells, writing multi-digit counts backward, and claiming Integer.toString(count).toCharArray() uses no allocation. Explain the nonexpansion inequality before writing code. Compare the [read-write pattern](../patterns/read-write-commit.md), then revisit the [practice route](../problem-sets/forward-practice.md).

## Visual contract

![Diagram: compress-443](../diagrams/compress-443.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Save run character and start] --> B[Advance read across full run]
 B --> C[Write saved character]
 C --> D{Run count above one?}
 D -->|No| G[Completed output fits consumed input]
 D -->|Yes| E[Emit decimal remainders]
 E --> F[Reverse only emitted digits]
 F --> G
 G --> H{Unread input remains?}
 H -->|Yes| A
 H -->|No| I[Return encoded prefix length]
```

</details>

[Editable diagram file](../diagrams/compress-443.mmd)

## Exact native Java 17 class

```java
class Solution {
    public int compress(char[] chars) {
        int read = 0, write = 0;
        while (read < chars.length) {
            int start = read;
            char value = chars[read];
            while (read < chars.length && chars[read] == value) read++;
            chars[write++] = value;
            int count = read - start;
            if (count > 1) {
                int begin = write;
                while (count > 0) {
                    chars[write++] = (char) ('0' + count % 10);
                    count /= 10;
                }
                for (int left = begin, right = write - 1; left < right; left++, right--) {
                    char old = chars[left]; chars[left] = chars[right]; chars[right] = old;
                }
            }
        }
        return write;
    }
}
```
