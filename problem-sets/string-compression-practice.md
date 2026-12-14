# String Compression Practice

[String chapter](../05-strings/README.md) | [Repository root](../README.md)

## Easy: 1446 Consecutive Characters

[Official problem](https://leetcode.com/problems/consecutive-characters/). The current statement asks for the maximum length of a nonempty substring containing one unique character. It permits 1 through 500 lowercase English letters. Official examples are `leetcode` giving 2 and `abbcccddddeeeeedcba` giving 5.

The recognition clue is consecutive equal characters, but the output is one length, not an encoding. First hint: an unequal next character ends a run. Second hint: retain the current equal-run length and a best length. Third hint: reset current to 1 on a changed character, otherwise increment it, then update best.

```java
class Solution {
    public int maxPower(String s) {
        int longest = 0;
        int current = 0;
        for (int i = 0; i < s.length(); i++) {
            current = i > 0 && s.charAt(i) == s.charAt(i - 1) ? current + 1 : 1;
            longest = Math.max(longest, current);
        }
        return longest;
    }
}
```

After each position, current is the length of the equal-character suffix ending there and longest is the maximum over all processed positions. The recurrence either extends that suffix or starts a new one. This gives O(n) time and O(1) extra space under the nonempty official contract. The [library](../05-strings/src/main/java/atlas/strings/RunLengthCompression.java) additionally defines empty input power 0; its [checked adapter](../05-strings/src/main/java/atlas/strings/CompressionJudge.java) enforces official bounds and lowercase input.

## Medium: 443 String Compression

[Official problem](https://leetcode.com/problems/string-compression/). The current statement supplies 1 through 2000 characters, including letters, digits or symbols. Every consecutive run contributes its symbol, followed by decimal count digits only when its count exceeds 1. Store the result in the original char array with constant extra space and return the new logical length. Characters after that length are ignored.

First hint: find a complete run before editing it. Second hint: use separate read and write positions. Third hint: a run of c units emits at most c units, so writing behind the consumed boundary is safe. For a multidigit count, begin with its highest decimal divisor and write one digit at a time.

```java
class Solution {
    public int compress(char[] chars) {
        int read = 0;
        int write = 0;
        while (read < chars.length) {
            char value = chars[read];
            int end = read + 1;
            while (end < chars.length && chars[end] == value) end++;
            int count = end - read;
            read = end;
            chars[write++] = value;
            if (count > 1) {
                int divisor = 1;
                while (count / divisor >= 10) divisor *= 10;
                for (; divisor > 0; divisor /= 10)
                    chars[write++] = (char) ('0' + count / divisor % 10);
            }
        }
        return write;
    }
}
```

The [run invariant](../patterns/run-compression-read-write.md) proves safe mutation and completeness. Its total time is O(n) and auxiliary space is O(1) for the official nonempty input. The three official examples are `aabbccc` giving prefix `a2b2c3` length 6, `a` giving length 1, and one a followed by twelve b's giving `ab12` length 4. Return the prefix length, not the unchanged chars.length.

## Practice boundaries

No Hard problem is assigned merely to fill a heading. Optimal compression after deletions needs a separate optimisation state and is not this two-pointer template. The official 443 format does not promise unique decoding for arbitrary literal digits. Its a12 collision is explained in [structured RLE](../patterns/structured-run-length-encoding.md).

Both snippets are ordinary standalone Solution files with the verified Java signatures. Separately compiled official-example runners are a local check, not an online acceptance claim. No personal solved-history claim is made. The original library tests compare exhaustive and random inputs with explicit independent groups, verify structured round trips, decimal thresholds, null and mutation contracts, surrogate units and official maximum lengths. See the [main lesson](../05-strings/notes/16-string-compression.md), [trace](../worked-examples/compression-read-write-trace.md) and [output comparison](../comparisons/run-compression-output-contracts.md).

![Diagram: String Compression Practice](../05-strings/diagrams/compression-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Read the requested result] --> B[Easy 1446: longest equal consecutive run]
 B --> C[Track current length and best length]
 C --> D[Medium 443: write each run in the input array]
 D --> E[Discover run before writes and emit decimal digits]
 E --> F[Return only the logical prefix length]
```

</details>

[Editable source](../05-strings/diagrams/compression-practice.mmd).
