# 205. Isomorphic Strings

[Hashing](../README.md) | [Repository root](../../README.md)

## Contract and baseline

[Official problem](https://leetcode.com/problems/isomorphic-strings/), Easy. The two strings are nonempty, have equal length at most 50000 and contain ASCII symbols. Every occurrence of one source character must use one target, and two sources cannot share a target. Self-mapping is allowed. The native method follows this judge contract; the [general library](../notes/14-check-isomorphic-strings.md) separately handles unequal lengths, emptiness and other symbol domains.

![Diagram: 205. Isomorphic Strings](../diagrams/isomorphic-205.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["egg versus add"] --> B["e:a and a:e"]
 B --> C["g:d and d:g"]
 C --> D["Repeated g,d agrees<br/>accept"]
 E["ab versus xx"] --> F["x already belongs to a<br/>b cannot claim x, reject"]
 D ~~~ E
```

</details>

[Editable source](../diagrams/isomorphic-205.mmd).

The pairwise baseline checks all earlier positions for matching equality relations. It is O(n²) time, O(1) auxiliary space and useful for tests. For the maximum input, retain the already-established constraints rather than rescanning the prefix.

## Two inverse maps

Before index i, the maps are inverses explaining all previous positions. For current chars a,b, reject if a already has a different target or b has a different source. Otherwise record both. This preserves the invariant. Finishing gives a bijection over observed characters. Any rejection contradicts a fixed earlier pair, so it is necessary.

For egg/add, record e:a, then g:d. The final g:d repeats consistently. For current official example f11/b23, the second occurrence of 1 asks for 3 after 1 already mapped to 2, so reject. For ab/xx, only the reverse check catches the conflict. These are two distinct reasons for failure.

## Ordinary Java 17

```java
import java.util.HashMap;
import java.util.Map;
class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map<Character, Character> forward = new HashMap<>();
        Map<Character, Character> reverse = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i), b = t.charAt(i);
            Character to = forward.get(a), from = reverse.get(b);
            if (to != null && to.charValue() != b) return false;
            if (from != null && from.charValue() != a) return false;
            forward.put(a, b);
            reverse.put(b, a);
        }
        return true;
    }
}
```

[Native source](../native/isomorphic-205/Solution.java) and [compiled adapter](../src/main/java/atlas/hashing/Isomorphic205.java) differ only by package and class declaration. Character values are explicitly unboxed before numerical comparison. No map entry stores null, so a null lookup means absence. Maps are fresh per invocation.

## Costs and checks

The scan takes expected O(n) time and O(d) map state, where d is the number of observed characters. Under the fixed ASCII contract that storage is bounded by the alphabet, but the reasoning remains about d. Hash dispersion assumptions still apply to map lookup. Inputs are immutable Strings; no output witness is returned.

Tests compare an independent pairwise equality oracle on 20000 random pairs, all official examples, one-to-many and many-to-one failures, self-mapping, NUL and a 50000-character sequence containing the full ASCII range. No online acceptance is claimed. Do not generalize this native method into grapheme-aware text matching without changing its contract. Continue to [890](pattern-890.md) for independent candidate resets.
