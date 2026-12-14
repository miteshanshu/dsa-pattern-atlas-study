# Group Anagrams practice

[Main lesson](../05-strings/notes/06-group-anagrams.md) | [Root](../README.md)

![Diagram: group practice](../05-strings/diagrams/group-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["49 asks for all groups"] --> B["Need a reusable key, not one boolean"]
 B --> C["Lowercase promise permits a count vector"]
 C --> D["Append each occurrence exactly once"]
 D --> E["Compare output as groups, unless library promises order"]
 E --> F["Three official examples checked locally"]
```

</details>

[Editable source](../05-strings/diagrams/group-practice.mmd).

## Medium

### 49. Group Anagrams

[Official statement](https://leetcode.com/problems/group-anagrams/). Current official metadata confirms Medium and not paid-only. The input contains 1 to 10000 Strings, each 0 to 100 lowercase English letters. The ordinary signature is `List<List<String>> groupAnagrams(String[] strs)`. The judge permits any ordering of groups and members. This original solution preserves first-group order and member arrival order as an additional deterministic behavior.

The concept is canonical grouping. Frequency counts fit the fixed alphabet. Sorted-copy keys are another valid strategy. Both must retain every original occurrence. This is not the previous 242 pair comparison, because a boolean does not locate a bucket among many classes.

Hint 1. What description remains equal after a word's characters are rearranged?

Hint 2. Keep each letter's multiplicity. A set loses repeated counts. Sorted letters or a 26-count vector can preserve the needed information.

Hint 3. Use an unambiguous key to find a list, then append the original word. If counts are encoded as text, separate the fields. Do not use only a numeric hash code.

## Original solution and proof

The count vector has exactly one coordinate per allowed letter. Equal vectors mean equal multiplicities, hence anagrams. Anagrams also have equal vectors, so equal classes cannot accidentally split. A # after each decimal count preserves field boundaries. The map retains the full String key, so numeric hash collisions still use equality.

After each input word, every processed occurrence appears once in the bucket with its exact vector. Constructing the next key and appending once preserves that statement. Therefore all groups are complete when the loop ends. LinkedHashMap inserts each class when first seen, and each ArrayList appends members in arrival order.

```java
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : strs) {
            int[] counts = new int[26];
            for (int i = 0; i < word.length(); i++) counts[word.charAt(i) - 'a']++;
            StringBuilder encoded = new StringBuilder();
            for (int count : counts) encoded.append(count).append('#');
            String key = encoded.toString();
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }
}
```

The standalone [Solution.java](../05-strings/judge/group-anagrams/Solution.java) compiles independently and passes all three current official examples locally. The first expected result is [[eat,tea,ate],[tan,nat],[bat]], which is equivalent to the official ordering because order is unrestricted. The second is one group containing one empty String. The third is one group containing a. No online acceptance is claimed.

## Complexity and contracts

Let N be word count, T total characters and G group count. Counting, encoding 26 delimited fields and ordinary well-dispersed map lookup cost O(T+26N) expected time. Counts are at most 100 under the statement, so each decimal field is bounded. Stored keys cost O(26G), output references cost O(N+G), and temporary counters cost O(26). The method does not mutate the input array.

The standalone judge source relies on the statement's lowercase and nonnull promises. The separately compiled [library](../05-strings/src/main/java/atlas/strings/AnagramGroups.java) adds validation, empty-array support and distinct raw-unit/decoded-value methods. Its private vector wrapper avoids textual serialization while keeping the same frequency-key theorem.

## Easy and Hard

No unrelated problem is added to fill difficulty headings. The previous pair-comparison row already has a separate Easy problem. Later substring and hashing rows remain planned until their own teaching is reviewed. This batch's practice is exactly 49.

## Checks worth keeping

The new library suite includes 19608 exhaustive ordered lists from a seven-word pool,1000 seeded lowercase lists with shuffled anagrams,1500 arbitrary-unit lists, malformed-surrogate contract disagreement, repeated empty Strings, null and alphabet errors, fresh-list ownership, deliberate String hash collisions, ambiguous raw-count prefixes, long repeated counts and 10000 identical words. The reference grouping uses representative matching rather than the optimized key. These checks prove local behavior, not online judge acceptance.
