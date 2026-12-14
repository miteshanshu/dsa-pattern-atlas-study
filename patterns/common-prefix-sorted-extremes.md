# Common Prefix from Sorted Extremes

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Let the minimum and maximum bound every word

Sorting is useful when ordered words are already needed for another step, or when an existing sorted collection exposes its extremes. For one common-prefix query alone, [scanning](common-prefix-vertical-scanning.md) avoids sorting work. This pattern is a choice, not an automatic optimization.

Assume strings are ordered by the same lexicographic code-unit order used to compare the answer. Let a be the smallest word, z the largest, and P their shared prefix. Any middle word x lies between a and z. If x differed within P, its first different unit would put x below both extremes or above both extremes. If x ended before P ended, x would be below a. Each case contradicts its position. Thus every middle word starts with P. The whole collection cannot have a prefix longer than P because its two extremes already disagree or one ends there.

![Diagram: Common Prefix from Sorted Extremes](../05-strings/diagrams/common-prefix-sorted-extremes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original: flower, flow, flight"] --> B["Clone, then lexically sort"]
 B --> C["flight <= flow <= flower"]
 C --> D["Compare flight with flower"]
 D --> E["Both begin fl; column 2 differs"]
 E --> F["Every middle word must also begin fl"]
```

</details>

[Editable source](../05-strings/diagrams/common-prefix-sorted-extremes.mmd).

## Template implementation

```java
    public static String sortedExtremes(String[] words) {
        validate(words);
        if (words.length == 0) return "";
        String[] ordered = words.clone();
        Arrays.sort(ordered);
        String first = ordered[0], last = ordered[ordered.length - 1];
        int common = 0, limit = Math.min(first.length(), last.length());
        while (common < limit && first.charAt(common) == last.charAt(common)) common++;
        return first.substring(0, common);
    }
```

[The owning class](../05-strings/src/main/java/atlas/strings/CommonPrefixes.java) validates first and sorts only a clone. Java String natural order and this library's UTF-16 comparisons agree. A locale-aware comparator, case folding or a length-based comparator does not automatically satisfy this proof. For example, sorting only by length does not put lexical extremes at the ends.

The example sorts to `flight`, `flow`, `flower`. Comparing the first and last gives f, l, then i versus o. That gives `fl` for all three. Simply comparing the first and last words before sorting is wrong: `[flower, flight, flow]` would suggest `flow`, overlooking the middle `flight`.

For N >= 2, sorting takes O(N log N) comparisons, each costing up to O(L) code-unit reads. Include O(N) validation and copying, and O(L) final comparison. A safe worst-case bound is O(N + NL log N + L). The clone and object-sort workspace use O(N) references, plus O(p) output storage. Strings themselves are shared immutable objects, not copied character arrays by cloning the outer array.

Common mistakes are changing caller order, treating comparisons as constant-time for arbitrarily long strings, using a different collation, or forgetting that a shorter word can itself be the answer. With `[ab, abc]`, the first word ends after two matching units and the answer is `ab`.

Can sorting beat scanning if input is already ordered? Reading two known extremes can reduce the answer comparison work, but our validating array API still checks every element for nulls. A trusted sorted index with different validation rules is a separate API. See [the comparison](../comparisons/common-prefix-scan-sort-trie.md) and [practice](../problem-sets/longest-common-prefix-practice.md).
