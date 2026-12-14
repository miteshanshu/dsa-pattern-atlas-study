# Complement Lookup

![Diagram: complement prefix invariant](../08-hashing/diagrams/complement-prefix-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map contains only earlier indices"] --> B["Compute long complement"]
 B --> C["If complement fits int<br/>look for its first earlier index"]
 C --> D["Match: return distinct indices<br/>No match: keep current first index<br/>then advance right"]
```

</details>

A repeated pair search often hides a simpler question. Once the current value is fixed, the other value is determined. For addition, needed = target - current. Remember searchable earlier values instead of scanning the same prefix again.

[Two Sum](../08-hashing/notes/05-two-sum.md) | [Hashing](../08-hashing/README.md) | [Repository](../README.md)

## Recognition and preconditions

Look for two selections related by an invertible equation and an exact lookup key. Decide what the output needs before choosing the map value. Existence can use membership. One original-index witness needs an index. Counting index pairs needs frequencies. Returning every witness may need a list of earlier positions and output-proportional work. Those are separate contracts, not interchangeable return types.

Two Sum uses one array and forbids selecting one index twice. The lookup structure must contain only the earlier prefix while the current position is queried. A split-across-two-arrays problem has a different boundary: building one side completely can be valid because the two choices come from different sources. Do not copy the insertion order without identifying that distinction.

Subtraction must preserve mathematical meaning. Widen target before subtracting an int input. If the long complement is outside the input domain, it cannot match an int element. Rejecting such a lookup is not truncating a real candidate. Equality of hash codes is not equality of values; HashMap resolves the actual key relation.

## Template and invariant

The compiled TwoSum.byComplement method is the template for one witness. Before position right, firstIndex maps each distinct earlier value to its smallest earlier index. Query needed, return a found index with right, otherwise insert the current value with putIfAbsent. A found index is smaller than right. Every valid pair is discovered at its later position. Retaining the first index makes equal-value ties stable.

On [4,1,1,5], target 6, the first three states are empty, {4:0}, then {4:0,1:1}. The second 1 does not replace index 1. At right 3, needed is 1 and the answer is (1,3). No map traversal order participates in this choice. HashMap iteration order is therefore irrelevant to the output.

## When it fails or changes

A single stored index cannot count multiplicity. A set cannot return original positions. Inserting before lookup allows [3] with target 6 to reuse its only element. Filtering current values greater than target fails when a negative partner is valid. Widening an already computed int complement does not repair overflow.

Not every equation has a unique inverse. Products with zeros, inequalities, ranges and nearest-value questions require their own reasoning. A hash table answers exact equality, not ordering. A sliding window needs a contiguous interval and a sound update rule, neither of which follows from a generic pair-sum statement.

## Expected cost and alternatives

For n positions and d distinct keys, expected time is O(n) under well-dispersed hashing and retained map state is O(d). The map can grow geometrically; individual allocation steps do not make every operation worst-case constant. A nested scan is O(n^2) worst-case with O(1) state. A sorted value/index copy costs O(n log n) time and O(n) space, but supports a monotone two-pointer proof. The three approaches are alternatives.

## A harder transfer: complementary subset states

Problem 805, Split Array With Same Average, is a Hard practice transfer, not ordinary Two Sum. If total sum is S and length is n, a selected subset of k elements has the full-array average exactly when n*subsetSum = S*k. Transform every value to n*x-S. Now a valid side is a nonempty proper subset with transformed sum zero.

Split the array into two halves. Enumerate transformed subset sums independently. A left sum needs its negation on the right. That is complement lookup over subset states instead of single elements. The right lookup retains a bitset of attainable subset sizes for each sum. Size matters because choosing neither side and choosing every element both have sum zero but are invalid partitions.

A left empty mask excludes the right empty size. A left complete mask excludes the right complete size. Other size bits remain available, including when several subsets share one sum. This is why storing just one arbitrary right witness could discard the only permitted combination. The native implementation stores all attainable right sizes compactly, not just a Boolean sum flag.

Each half has at most 15 elements under the current n<=30 statement. The subset recurrence removes its lowest set bit and adds one transformed value to an already computed sum. It takes O(2^ceil(n/2)) expected lookup work and space, with O(n) work for the original total. No floating-point average comparison is used. This introduces a practice transfer only; later meet-in-the-middle source rows still need their own full teaching.

## Revision and practice

Start with [Easy 1](../08-hashing/solutions/pair-indices-1.md), then [Medium 167](../08-hashing/solutions/sorted-indices-167.md) to see when sorted order removes the map. Use [Hard 805](../08-hashing/solutions/equal-average-805.md) only after subset masks and the two forbidden partition cases are clear. For each, write the exact state stored by the lookup and the proof that a found complement represents an allowed answer. The [practice route](../08-hashing/problem-sets/two-sum-practice.md) gives ordered hints. Native Java implementations, independent tests, separate solution notes and diagrams are ready locally. Publication remains a separate gate.

## Template implementation

This method uses the Pair record and imports in the linked compiled TwoSum class.

```java
    public static Optional<Pair> byComplement(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> firstIndex = new HashMap<>();
        for (int right = 0; right < values.length; right++) {
            long needed = (long) target - values[right];
            if (needed >= Integer.MIN_VALUE && needed <= Integer.MAX_VALUE) {
                Integer left = firstIndex.get((int) needed);
                if (left != null) return Optional.of(new Pair(left, right));
            }
            firstIndex.putIfAbsent(values[right], right);
        }
        return Optional.empty();
    }
```
