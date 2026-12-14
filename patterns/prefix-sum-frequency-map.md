# Prefix Sum + HashMap

## Central idea

Turn a contiguous range sum into a difference of prefix boundaries. Then retrieve the number of earlier boundaries with the exact value needed by the current ending boundary. For exact target counting, the map stores frequencies. It does not store only the first position or only a Boolean.

If P[r] is the sum before boundary r, sum(left,right)=P[right]-P[left]. Rearranging equality with target gives P[left]=P[right]-target. One query can account for many earlier starts that share the same prefix value.

## Recognition and preconditions

Look for a count of contiguous nonempty ranges with a specified sum, particularly when negative and zero entries rule out a simple monotone window. The output word count matters. An existence question can retain less metadata; a longest-range question needs positions instead. This guide is specifically the frequency-counting instance of the mapped source label.

The tested implementation accepts an int array and any long target. It rejects null, returns zero for empty input, and leaves the input unchanged. It returns long. Prefixes and the answer are wide values. It does not enumerate or return all matching ranges, and it does not choose a winning interval.

The map represents earlier boundaries only. Seed the boundary before the array with prefix zero and frequency one. Query after consuming the next item, then record its prefix. This enforces left<right without special cases for every range starting at zero.

## Template implementation

```java
  public static long byPrefixFrequencies(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    // Besides rejecting impossible targets, this bound makes prefix - target safe.
    long minimum = (long) values.length * Integer.MIN_VALUE;
    long maximum = (long) values.length * Integer.MAX_VALUE;
    if (target < minimum || target > maximum) return 0;
    Map<Long, Long> earlier = new HashMap<>();
    earlier.put(0L, 1L);
    long prefix = 0;
    long count = 0;
    for (int value : values) {
      prefix += value;
      // Query first: the current boundary cannot start a nonempty range ending here.
      count += earlier.getOrDefault(prefix - target, 0L);
      earlier.put(prefix, earlier.getOrDefault(prefix, 0L) + 1);
    }
    return count;
  }
```

This exact compiled method belongs to TargetSubarrays and uses standard HashMap, Map and Objects imports. The complete class is linked in the implementation section. This is a method template with named dependencies, not a standalone judge submission.

## Invariant and proof

Before index i, prefix equals P[i], earlier stores frequencies for boundaries zero through i, and count includes every target-sum range whose right boundary is at most i. Initially there is just the zero boundary and no nonempty completed range.

Consume values[i] to obtain P[i+1]. A newly completed range ends at i+1. Its sum equals target exactly when its earlier prefix is P[i+1]-target. The stored frequency counts every such start once. Add that frequency. No previous range is counted again because all newly counted ranges have a new right boundary.

Insert the current prefix only after the query. The map now represents boundaries through i+1, reestablishing the invariant. Each loop consumes one item, so after n steps every possible right boundary has been processed. The final count is correct.

Insertion order within the map is irrelevant; temporal eligibility of boundaries is not. A map printed in a different order can represent exactly the same correct state. A current prefix inserted too early represents an ineligible boundary even if its key is correct.

## Worked example and dry run

Use `[1,-1,0]`, target zero. The starting map is `{0:1}`. At boundary one, prefix one needs earlier one, absent. Count remains zero, then one is recorded once.

At boundary two, prefix zero needs zero. Its earlier frequency is one, producing range `[0,2)`. Record zero again, so its frequency becomes two. At boundary three, prefix remains zero and now has two earlier matches. They produce `[0,3)` and `[2,3)`. Count becomes three.

A set would see zero as present at the last two boundaries and contribute only one each, returning two. Frequency preserves both positions sharing zero. An earliest-index map would retain enough information for one longest range but not this count.

![Diagram: prefix query before insert](diagrams/prefix-query-before-insert.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Single zero; target zero"] --> B["Seed earlier zero count 1"]
 B --> C["Consume item; current prefix zero"]
 C --> D["Correct order: query count 1"]
 D --> E["Count range 0..1, then record boundary 1"]
 E --> F["Contrast: inserting first makes query count 2"]
 F --> G["That extra match is an empty range, start equals end"]
```

</details>

[Editable diagram source](diagrams/prefix-query-before-insert.mmd).

![Diagram: prefix frequency multiplicity](diagrams/prefix-frequency-multiplicity.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three zeros; target zero"] --> B["First ending boundary: 1 earlier zero; add 1"]
 B --> C["Second ending boundary: 2 earlier zeros; add 2"]
 C --> D["Third ending boundary: 3 earlier zeros; add 3"]
 D --> E["Frequency total 6: all nonempty ranges"]
 E --> F["Membership alone adds 1 each time: wrong total 3"]
```

</details>

[Editable diagram source](diagrams/prefix-frequency-multiplicity.mmd).

## Complexity and arithmetic

The scan performs a bounded number of map lookups and updates per item. Expected time is Theta(n) under suitable hash dispersion, not an unconditional worst-case linear promise. Peak auxiliary map storage is O(n), with at most n+1 keys. The returned long has constant size. A triangular answer does not require triangular execution because frequencies aggregate many starts.

For int-array length n, every prefix and range sum has magnitude below 2^62. Counts are at most n(n+1)/2, below 2^61. Long is sufficient for these quantities. The method rejects a target outside [`n * Integer.MIN_VALUE`,`n * Integer.MAX_VALUE`] before scanning. Inside that broad feasible interval, prefix-target has magnitude at most `n * (2^32 - 1)`, below Long.MAX_VALUE for int-sized n. This makes subtraction safe even though the input target type permits all long values.

The impossible-target guard permits an O(1) return after checking null and length. For targets not rejected by that guard, all items are consumed. No claim is made that every target inside the bound is attainable. For example, `[2,2]` cannot make three even though three lies inside the conservative interval.

## Variants

An existence variant stores membership because it only needs to know if any earlier matching boundary exists. A count variant stores frequency. A longest-length variant stores the earliest position. A shortest-length variant may require the latest position. These variants share the cancellation equation but not interchangeable map values or initialization policies.

Modulo counts group prefix residues instead of exact sums and need a normalized remainder rule for negatives. XOR counts use a different cancellation operation. Two-dimensional submatrix counting can compress one dimension and apply this one-dimensional idea, but that adds its own complexity. Those later original rows remain unfinished; mentioning a relationship does not complete them.

For binary values, a dense frequency array can replace hashing because prefix values lie in [0,n]. The counting invariant is unchanged. For a separately validated nonnegative domain, exact counts can also come from atMost(target)-atMost(target-1), using a different monotone-window proof.

## Mistakes, failure conditions and alternatives

Do not query after inserting the current prefix, especially at target zero. Do not omit the initial zero boundary. Do not collapse repeated prefixes into a set. Do not increment the answer only once on key presence. Do not replace a frequency with one. Do not reset a negative prefix as in Kadane; it is still the complete original prefix.

Sorting changes original contiguous ranges. Kadane keeps only an extremum and cannot preserve counts for one exact target. A simple expand/shrink sum window can discard a start that a later negative value would make valid. Prefix pairs remain a correct deterministic quadratic fallback, while running sums use constant extra space with quadratic time.

Hashing is not needed just because the word subarray appears. Fixed-length sums have a simpler rolling-sum contract. Maximum sums fit ending-here or minimum-prefix summaries. Range queries can use a prefix table without any frequency map. Choose the equation and retained metadata before the data structure name.

## Practice and implementation

The full original implementation is [TargetSubarrays](../04-arrays/src/main/java/atlas/arrays/TargetSubarrays.java), with [tests](../04-arrays/src/test/java/atlas/arrays/TargetSubarraysTest.java). [Subarray Sum Equals K](../problem-sets/subarray-sum-equals-k.md), Medium560, is the direct signed practice. [Binary Subarrays With Sum](../problem-sets/binary-subarrays-with-sum.md), Medium930, adds dense and conditional-window comparisons.

The independent generic oracle sums each range using BigInteger. Exhaustive signed arrays, seeded full-int values, long extreme targets, large zero counts and official maxima are checked. Ordinary-instance adapters explicitly depend on compiled production classes and pass official examples locally. No standalone or online acceptance claim is made.

## Revision questions

Why does each earlier occurrence count separately? What exactly is represented before the first item? Which empty range appears if update order is reversed? Why does an earliest-index map answer a different output question? What property allows dense storage for binary prefixes? What assumption qualifies expected HashMap time?

The answer should start with the boundary equation and the map meaning, not with a memorized code sequence. Trace `[1,-1,0]` and three zeros before trying a new variant.

## Related patterns

See [Prefix Sum](prefix-sum.md), [Kadane](kadane.md), [prefix-minimum versus frequency comparison](../comparisons/prefix-minimum-vs-prefix-frequency.md), [source note](../04-arrays/notes/13-subarray-sum-equals-k.md), [pattern recognition](../PATTERN-RECOGNITION.md), [Arrays](../04-arrays/README.md) and [repository root](../README.md).
