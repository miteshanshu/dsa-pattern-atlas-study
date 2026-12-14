# Group Anagrams 49: Preserve Full Keys

[Hashing](../README.md) | [Repository root](../../README.md)

![Diagram: Group Anagrams 49: Preserve Full Keys](../diagrams/canonical-groups-49.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read original word"] --> B["Count a through z"]
 B --> C["Encode every count with a separator"]
 C --> D["Lookup full immutable String key"]
 D --> E["Append original word, including repeats"]
 E --> F["Return every class list"]
```

</details>

## Current statement and reuse

[Group Anagrams 49](https://leetcode.com/problems/group-anagrams/) is Medium and allows any output order. There are 1 through 10000 strings, each 0 through 100 characters, all lowercase English. Empty words must therefore work. The ordinary `Solution.groupAnagrams` implementation below is the existing [Strings judge class](../../05-strings/judge/group-anagrams/Solution.java), reused byte-for-byte. Its earlier [full explanation](../../05-strings/notes/06-group-anagrams.md) remains intact.

The new hashing-specific library returns indices to make occurrence identity explicit. This judge method returns original String references, as the statement asks. Both preserve first-group and within-group arrival order, a stronger choice than the official statement requires.

## Why the signature works

Each word produces 26 counts. Equal multisets have equal counts and therefore equal delimited encodings. Conversely, equal encodings can be parsed into the same 26 counts because every count ends with `#`; equal counts imply anagrams. Both directions matter. Concatenating counts without separators would merge counts 1,11 with 11,1.

After each word, every processed occurrence sits once in its full-key bucket. The next word computes its exact signature and appends to that bucket, creating it only if absent. The key theorem prevents false merges and false splits. Finite input iteration terminates, leaving exactly the requested groups. Hash collisions between different encoded Strings do not change this argument because a HashMap uses full String equality.

## Dry run

For `[eat,tea,tan,ate,nat,bat]`, eat, tea and ate have equal signatures; tan and nat share another; bat is alone. Stable output is `[[eat,tea,ate],[tan,nat],[bat]]`, which is equivalent to the official example's different ordering. One empty word gives one group with one empty member. Two empty words give two occurrences in the same group, not an empty result.

## Baseline, costs and mistakes

A direct representative matching baseline can require `O(N^2*(1+L^2))` time, with L maximum length. Sorted-copy signatures give expected `O(N+sum(L_i log(L_i+1)))` time. This frequency encoding gives expected `O(T+26N+N)` time for T total characters, since per-count decimal lengths are bounded by the official maximum 100. Retained keys need at most `O(26G)` bounded-size count fields for G groups, while returned original references and list structures need `O(N+G)`. Existing String characters are shared, not copied as output. Generalizing beyond the official length bound requires accounting for decimal digits or using fixed integer vectors.

Do not use a set for group members, a raw array with identity equality for the key, or only a numeric digest. Do not return sorted letters instead of the original word. The native method assumes the official nonnull lowercase contract and returns mutable lists. The index library's immutable output is a separate API choice.

The current official examples and starter were checked. There is no online acceptance claim. Use the [canonical-key proof](../patterns/canonical-equivalence-partition.md) and [collision ledger](../worked-examples/canonical-bucket-ledger.md) to explain why the container alone is not the algorithm.

## Compiled Java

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
