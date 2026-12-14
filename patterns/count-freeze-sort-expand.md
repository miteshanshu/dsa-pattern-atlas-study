# Count, freeze, sort, expand

[Frequency note](../07-sorting-algorithms/notes/10-sort-by-frequency.md) | [Repository](../README.md)

## The pattern

A ranking query often hides two different jobs. First compute a summary for each distinct key. Then rank those summaries. Frequency ordering is the simplest example: the summary contains a count, but it may also need first position or a recency snapshot. The summary must stop changing while a comparison sort uses it.

![Diagram: Independent stages of static ranking](../07-sorting-algorithms/diagrams/frequency-count-freeze.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["n occurrences<br/>May contain repeated keys"] --> B["Count into u groups<br/>Retain required tie metadata"]
 B --> C["Immutable rank fields<br/>Frequency plus explicit tie"]
 C --> D["Compare u groups<br/>Not n copies"]
 D --> E["Expand n output items<br/>Or return groups if requested"]
```

</details>

## Recognition and preconditions

Look for "most frequent", "least frequent", "group repeated values" or an ordering based on an aggregate over all occurrences. Ask what represents a key, whether all data is known now, and which tie rule the output requires. A full grouped output needs counts, not merely a set. An online stream with removals changes the rank and needs another strategy.

A map compresses n occurrences into u groups. If keys are from a small fixed domain, use an array to count directly. If equality is normalized, such as case-insensitive text, decide normalization before counting. Combining case variants later changes the counts and invalidates an earlier ranking.

## Template implementation and invariant

The compiled [FrequencyOrdering](../07-sorting-algorithms/src/main/java/atlas/sorting/FrequencyOrdering.java) is the full template with both frequency directions and three tie policies. Its immutable Group contains value, count and first index. Counting describes the processed prefix. Sorting never changes those records. Expansion appends each record's multiplicity exactly once.

```java
    public static Result measured(int[] values, Direction direction, Tie tie) {
        Objects.requireNonNull(values, "values");
        Comparator<Group> order = comparator(direction, tie);
        Map<Integer, Group> counts = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            Group old = counts.get(values[i]);
            counts.put(values[i], old == null ? new Group(values[i], 1, i)
                    : new Group(old.value(), old.count() + 1, old.firstIndex()));
        }
        List<Group> groups = new ArrayList<>(counts.values());
        long[] comparisons = {0};
        groups.sort((a, b) -> { comparisons[0]++; return order.compare(a, b); });
        int[] result = new int[values.length];
        int next = 0;
        for (Group group : groups)
            for (int i = 0; i < group.count(); i++) result[next++] = group.value();
        return new Result(result, groups, comparisons[0]);
    }
```

The stages inside measured are:

```text
for each occurrence: update count and retain first position
copy final groups out of the map
sort groups by frequency, then the explicit tie rule
for each ranked group: emit its value count times
```

For `[8,3,8,5,3,8]`, final groups are `(8,3,0)`, `(3,2,1)`, `(5,1,3)`. Increasing frequency gives 5, then 3, then 8, so output is `[5,3,3,8,8,8]`. The transformation is correct because each counting update preserves the processed multiset, sorting preserves the groups, and expansion reconstructs their exact multiplicities.

## Cost and variants

Expected O(n+u log u) time includes hashing, group sorting and writing the full output. Auxiliary retained space is O(u) plus O(n) output. Returning only distinct groups removes the expansion cost. Top k can use a heap over summaries. Frequency buckets use count as an index and can avoid comparing different counts, but deterministic numeric ties may still need sorting within buckets. The sum of those local tie-sort costs can reach O(u log u), especially if every count is equal.

First-appearance grouping is deterministic but not occurrence-level stability. A stable sort over original occurrences could preserve their interleaving under equal frequency, which differs from grouping by key. The output contract decides which one is correct.

## Failure conditions

A comparator that reads changing counts may stop being consistent during sorting. A queue built with such a comparator does not rearrange old entries when the map changes. Sorting a string's UTF-16 units also does not implement human-language character collation. Count code points or normalized grapheme units only when that is the actual requirement.

A comparator should compare a frozen tuple lexicographically and avoid subtraction. A total key tie is necessary when deterministic grouping is required. PriorityQueue iteration is not ranked traversal, and a set can drop different values if its comparator says they are equal.

## Practice and related patterns

Start with [1636](../07-sorting-algorithms/solutions/frequency-array-1636.md), change direction and text contract in [451](../07-sorting-algorithms/solutions/frequency-text-451.md), then study immutable dynamic priorities in [895](../07-sorting-algorithms/solutions/frequency-stack-895.md). See [contract comparison](../07-sorting-algorithms/comparisons/frequency-order-contracts.md) and [worked ledger](../07-sorting-algorithms/worked-examples/frequency-order-ledger.md). No additional PDF row is claimed by these links.
