# Sort Characters By Frequency

[Official statement](https://leetcode.com/problems/sort-characters-by-frequency/) | [Main note](../notes/10-sort-by-frequency.md) | [Chapter](../README.md)

Native difficulty: Medium. Original local implementation, no online submission claim.

![Diagram: Native text groups](../diagrams/frequency-text-451.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: tree"] --> B["Counts: e:2, r:1, t:1"]
 B --> C["Higher count first<br/>e group before r and t"]
 C --> D["Chosen tie: character ascending<br/>r precedes t, not required"]
 D --> E["Output: eert<br/>eetr is also valid"]
```

</details>

## Group characters, but do not invent a required tie

The statement wants decreasing frequency and permits any order for tied characters. It still requires each character's copies together. For `tree`, counts aree:2,r:1,t:1. The deterministic character tie used here produces`eert`;`eetr`would also be valid. For`cccaaa`,either`aaaccc`or`cccaaa`works, but`cacaca`does not group each character.

Count the whole string, sort distinct characters by decreasing count then ascending character, and append count copies of each. The ascending tie makes local output repeatable. It is a permitted choice, not a statement requirement. Character.compare compares UTF-16 code units; the native input is restricted to uppercase/lowercase English letters and digits, so one char represents one allowed character. This is not a general Unicode grapheme sorter.

## Correctness and alternatives

The map contains exactly each character's multiplicity. Sorting changes only group order. The comparator places higher-frequency groups earlier; tied groups can use any order. Appending one complete group at a time reconstructs the same multiset without interleaving groups. Those facts give every part of the requested output.

A repeated-scan reference can count each newly seen character and repeatedly choose the next group, but wastes work. Counting the fixed ASCII alphabet in an array is also valid. Frequency buckets can avoid sorting unequal counts, at the cost of an input-length bucket structure unless represented sparsely. The generic map solution takes expected O(n+u log u) time and O(u) summary/sort space plus O(n) output. Since this native alphabet has at most 62 keys, u is bounded and output dominates asymptotically. Do not report O(1) total space while returning a new length-n String.

## Edge cases and tests

`A`and`a`are different keys. All equal input returns that full group. All distinct permits any permutation, and this implementation chooses ascending characters. StringBuilder starts with input capacity and avoids quadratic repeated string concatenation. Tests validate multiset, nonincreasing group counts and no reopened groups, so they accept every legal tie arrangement. They cover 3 official examples, 14000 seeded strings and the 500000 character boundary. Local verification is not an online submission claim.

## Hints and revision

Count once, sort unique keys, emit whole groups. Tests should not reject a correct answer only because it differs from one example's arbitrary tie. [Main note](../notes/10-sort-by-frequency.md) separates grouping from occurrence-level stability. [Dynamic extension](frequency-stack-895.md) adds changing counts and recency.

## Runnable native class

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < s.length(); i++) counts.merge(s.charAt(i), 1, Integer::sum);
        List<Character> keys = new ArrayList<>(counts.keySet());
        keys.sort((a, b) -> {
            int byCount = Integer.compare(counts.get(b), counts.get(a));
            return byCount != 0 ? byCount : Character.compare(a, b);
        });
        StringBuilder result = new StringBuilder(s.length());
        for (char key : keys)
            for (int i = 0; i < counts.get(key); i++) result.append(key);
        return result.toString();
    }
}
```

The [standalone source](../judge/frequency-text-451/Solution.java) and compiled adapter have the same method bodies.
