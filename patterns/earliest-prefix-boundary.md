# Earliest prefix boundary

## Central idea and recognition

For a longest exact-sum contiguous range, a fixed ending boundary tells me the earlier prefix value I need. Among all earlier boundaries with that value, keep the earliest. It leaves the greatest distance to every future ending boundary. This is the longest-length use of the mapped Prefix Sum + HashMap pattern, not the earlier frequency-counting use.

Let P[r] be the sum of the first r items. Sum(left,right)=P[right]-P[left]. Target equality becomes P[left]=P[right]-target. The equation determines the key. The maximum-length objective determines the map value, an earliest boundary. Neither choice should be guessed from seeing a HashMap in another solution.

Look for contiguous ranges, additive equality and a longest-length objective, especially with arbitrary signs. A quadratic pair search is the starting correctness model. Negative values prevent the simple nonnegative overshoot rule, but they do not affect prefix cancellation. No sorting or positivity is required by this pattern.

## Contract and tested template

The [complete class](../04-arrays/src/main/java/atlas/arrays/LongestTargetRanges.java) accepts immutable int-array input and a long target, rejects null, returns (0,0) when no nonempty match exists, and breaks equal-length ties by earlier start. Range and better are named class dependencies, alongside HashMap, Map and Objects imports. This exact method is a template inside that compiled class, not a standalone judge solution.

```java
  public static Range byEarliestPrefix(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    Range best = new Range(0, 0);
    // Every int-array subarray sum lies in this bound. It also makes subtraction safe.
    long minimum = (long) values.length * Integer.MIN_VALUE;
    long maximum = (long) values.length * Integer.MAX_VALUE;
    if (target < minimum || target > maximum) return best;
    Map<Long, Integer> earliest = new HashMap<>();
    earliest.put(0L, 0);
    long prefix = 0;
    for (int i = 0; i < values.length; i++) {
      prefix += values[i];
      Integer start = earliest.get(prefix - target);
      if (start != null) best = better(best, start, i + 1);
      // Boundary indices, not element indices. A later equal prefix cannot improve length.
      earliest.putIfAbsent(prefix, i + 1);
    }
    return best;
  }
```

## Why it works

Immediately before reading item i, the map retains the earliest boundary for every prefix among P[0] through P[i]. Best contains the preferred longest matching range ending by boundary i. Prefix equals P[i]. The initialization puts only zero at boundary zero, so an answer may start at the first item without admitting an empty answer.

After consuming the next item, the new end is i+1. Every new match must use key P[i+1]-target. If there are several earlier boundaries with that key, their end is identical and the earliest start gives the greatest length. Querying it is enough. Compare with best, then putIfAbsent the current prefix. A later equal prefix cannot improve a future longest candidate, so retaining the old boundary is correct. This restores the invariant and covers every end once.


![Diagram: earliest prefix retention](diagrams/earliest-prefix-retention.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Prefix zero at boundaries 0, 2 and 4"] --> B["Current boundary 6 needs earlier prefix zero"]
 B --> C["Boundary 0 gives length 6"]
 C --> D["Boundary 2 gives length 4"]
 D --> E["Boundary 4 gives length 2"]
 E --> F["Keep first boundary: it dominates later equal values"]
```

</details>

[Editable diagram source](diagrams/earliest-prefix-retention.mmd).

The diagram uses equal prefix values at boundaries zero, two and four, followed by an ending boundary six that needs that value. Candidate lengths are six, four and two. The earliest boundary dominates. This is why overwriting is a correctness bug, not a harmless change in implementation style.

## Worked trace

For [1,-1,5,-2,3], target three, map starts {0:0}. Prefixes at boundaries one through five are one, zero, five, three and six. At boundary two, zero repeats, but boundary zero must stay its representative. At boundary four, needed prefix zero is found at boundary zero, giving length four. At boundary five, needed prefix three is at boundary four, giving length one. The final preferred range is [0,4).

For four zeros and target zero, prefix never changes. The seed at boundary zero stays, and candidate lengths grow one, two, three, four. A latest-position map would instead produce ones. A frequency map would compute ten matching ranges. These are different outputs from the same prefix equality.

## Costs and arithmetic

There is a bounded number of map operations per item, so expected time is O(n) with suitable hash dispersion. Auxiliary map storage is O(n), although repeated prefixes can use fewer keys. Do not rely on map iteration order. An impossible long target outside the conservative int-array sum bound is rejected in O(1); otherwise the scan visits all values.

All actual prefixes fit long for an int-sized array. The conservative target guard also makes prefix-target safe, with maximum possible magnitude `n*(2^32-1)<Long.MAX_VALUE`. Bounds prove arithmetic safety, not attainability. Range lengths fit int. Peak live result state is constant; replacing immutable records may still allocate during the scan.

## Variants, failure conditions and alternatives

For existence, membership can suffice. For counts, retain frequency. For a longest range, retain earliest position. For a shortest range under exact equality, a latest position may be useful, but its proof and nonempty handling are separate. Maximum-sum ranges query a minimum earlier prefix rather than one exact target key. Never swap these values just because the outer loop looks familiar.

Equal binary counts become exact transformed sum zero. The [Contiguous Array practice](../problem-sets/contiguous-array.md) interprets zero as minus one without mutating the input. Modular and XOR versions use different keys and arithmetic rules and remain their own later source work. A dense array may replace the map only with a proved key range and allocation policy.

For nonnegative exact sums, the [conditional window](monotone-valid-window.md) can reduce auxiliary space to constant. It is a different proof and must retain leading zeros on equality. Prefix cancellation does not directly encode a nonadditive predicate such as a distinct-item budget without changing the state.

## Mistakes, practice and revision

Seed boundary zero, not element index zero mixed with minus-one arithmetic. Query before recording. Keep the first equal prefix. Use long totals. Do not confuse returned length with number of matches. An empty input or impossible target returns the explicit no-answer record, not a made-up matching interval.

Practice [Contiguous Array, Medium 525](../problem-sets/contiguous-array.md), then explain why [Max Consecutive Ones III, Medium 1004](../problem-sets/max-consecutive-ones-iii.md) needs a different inequality state. [Source note](../04-arrays/notes/14-longest-subarray.md), [independent tests](../04-arrays/src/test/java/atlas/arrays/LongestRangesTest.java), [prefix-frequency guide](prefix-sum-frequency-map.md) and [decision comparison](../comparisons/longest-window-vs-earliest-prefix.md) connect the alternatives.

The Java 17 HashMap contract supports the qualified collection-cost statement. The [educational longest-sum derivation](https://www.geeksforgeeks.org/dsa/longest-sub-array-sum-k/) supports earliest-prefix reasoning, with its erroneous example sentence excluded. Implementations and proof wording here are independent.
