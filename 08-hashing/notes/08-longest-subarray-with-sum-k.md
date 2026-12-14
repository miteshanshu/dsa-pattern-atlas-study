# Longest Subarray With Sum K

[Hashing](../README.md) | [Repository](../../README.md) | Source coverage

![Diagram: Longest Subarray With Sum K](../diagrams/08-longest-subarray-with-sum-k.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values 1, -1, 5, -2, 3<br/>Target sum 3"] --> B["Prefix zero at boundaries 0 and 2<br/>Retain first boundary 0"]
 B --> C["End boundary 4 has prefix 3<br/>Needed earlier prefix is zero"]
 C --> D["Boundary 0 gives length 4<br/>Boundary 2 gives only length 2"]
 D --> E["Keep range 0 through 4 exclusive<br/>Later singleton cannot improve it"]
```

</details>

I need the longest nonempty contiguous range whose sum is exactly the target. I do not need the number of matching ranges. The same prefix equation supports both questions, but their map values mean different things. For longest length, an earlier matching start is always at least as useful as a later one.

This is source row 08.08 on page 6, mapped to Prefix Sum + First Occurrence Map. The earlier [Arrays note](../../04-arrays/notes/14-longest-subarray.md) and [compiled LongestTargetRanges](../../04-arrays/src/main/java/atlas/arrays/LongestTargetRanges.java) already provide the general algorithms. They stay unchanged. This Hashing note develops the representative stored for each key and proves why later equal prefixes can be discarded. Later XOR and equal-state source rows are not completed by their appearance in practice here.

## The equation decides the key

Read [prefix counting](07-subarray-sum-equals-k.md), [HashMap basics](01-hashmap-basics.md) and the [earliest-prefix guide](../../patterns/earliest-prefix-boundary.md). A boundary is between elements, not an element index. P [0]=0. P [r] is the sum of the first r values. The half-open range [l, r) sums to P [r]-P [l]. To obtain target k, query the earlier prefix P [l]=P [r]-k.

At the current end r, all eligible starts have l<r. Among starts with that required key, minimizing l maximizes r-l. This is the first-occurrence rule. The stored integer is a boundary position, not a frequency, element value or length so far. A HashMap only implements the lookup; the objective supplies its meaning.

For [1,-1, 5,-2, 3] and target 3, prefixes are [0, 1, 0, 5, 3, 6]. At boundary 4, the required prefix is zero. It occurred at boundaries 0 and 2. They give lengths 4 and 2. Keep boundary 0. Replacing it with 2 loses the better answer.

## Begin with every candidate range

For every start, extend the end and keep a long running sum. On equality, compare the range with the best so far. This visits every nonempty range exactly once, so it is correct. There are n(n+1)/2 extensions. Worst-case and full-enumeration time are Theta(n squared), with O(1) auxiliary state. Recomputing each range from scratch adds another factor of n.

A prepared prefix array answers one range-sum query in constant time. If every pair is still tested, the whole method remains quadratic and uses O(n) extra storage. The map removes the repeated search for a compatible earlier boundary. The [comparison](../comparisons/prefix-first-last-and-frequency.md) separates this change from merely replacing additions with subtraction.

## The online invariant and proof

Before reading item i, prefix=P [i]. For each prefix value seen among boundaries 0 through i, first stores its smallest boundary. Best contains the preferred longest target range ending no later than i. Initialize first = {0:0} and best=(0, 0). That pair is the helper's no-match result, not a counted empty range.

Read values [i], obtaining P [i+1]. Look up P [i+1]-k. If present at l, [l, i+1) has the target sum by cancellation. Every other eligible boundary with that key is no earlier, so none gives a longer range ending here. Compare this candidate with best. Record the current prefix only if absent. Keeping its earlier representative preserves every future maximum-length opportunity. This restores the invariant.

The loop consumes one item each time. Every possible right boundary is processed once. The invariant therefore proves the final answer is longest over the whole array. The helper breaks equal-length ties by smaller start. This is an explicit library contract, not a requirement inferred from a length-only problem. Its immutable Range contains startInclusive and endExclusive.

Query before recording. This keeps a start strictly earlier than the end. With k=0, recording first can expose the empty [r, r) candidate. In a correctly seeded earliest map it cannot improve a positive best, but relying on that accidental harmlessness makes later shortest-range or latest-position adaptations unsafe. Teach the nonempty invariant directly.

## Detailed trace and a repeated zero

Start {0:0}, prefix 0, best(0, 0). Read 1: end 1, prefix 1, need -2 absent; store 1:1. Read -1: end 2, prefix 0, need -3 absent; preserve 0:0. Read 5: end 3, prefix 5, need 2 absent; store 5:3. Read -2: end 4, prefix 3, need 0 found at 0; best becomes [0, 4), length 4. Store 3:4. Read 3: end 5, prefix 6, need 3 found at 4, length 1; best stays [0, 4).

On [0, 0, 0], target 0, first stays {0:0}. Candidate lengths grow 1, 2, 3. The final length is 3. A frequency map would instead count 6 ranges. A latest-boundary map would report only length 1. The [worked ledger](../worked-examples/earliest-prefix-ledger.md) keeps these outputs separate.

## Runnable Java and packaging

Run `mvn -pl 04-arrays,08-hashing -am clean verify` from the root, then `java -cp 04-arrays/target/classes atlas.arrays.LongestRangesDemo`. The reusable class supplies running-sum enumeration, prefix-pair enumeration, earliest-prefix lookup and the restricted nonnegative window. Reuse it rather than maintain another general algorithm copy.

The following method is extracted verbatim from the compiled class. It depends on that class's Range and better method, plus HashMap, Map and Objects. It is not a self-contained judge submission.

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

The new [525 native class](../native/earliest-balance-525/Solution.java) is independently compilable using the official findMaxLength signature. Its [packaged adapter](../src/main/java/atlas/hashing/nativeadapters/EarliestBalance525.java) differs only in package/class naming. The [practice page](../problem-sets/earliest-prefix-practice.md) identifies this transformation, the easier pivot boundary exercise and a harder finite parity-state extension. None is an online acceptance claim.

## Arithmetic, costs and helper boundaries

Null is rejected. Empty input returns Range(0, 0). Negative values and targets are accepted by the signed methods. Input is never sorted or changed. Every actual int-array prefix fits long: at most n int values are added, with n at most Integer.MAX_VALUE. The method rejects targets outside [n times Integer.MIN_VALUE, n times Integer.MAX_VALUE] before computing prefix-target. For targets inside that bound, the magnitude of a subtraction is at most n times (2^32-1), below Long.MAX_VALUE. Casting after an int sum overflow would not repair it.

At each feasible item, only a bounded number of HashMap operations occur. Expected time is Theta(n) under suitable hash dispersion, not an unconditional worst-case promise. There are at most n+1 different keys and O(n) auxiliary map space. Repeated zeros use one key but still require a scan. The impossible-target guard returns in O(1). Range result storage is constant, although replacing immutable best records can allocate during the scan.

## Choosing and rejecting similar patterns

For nonnegative values, expanding cannot decrease a sum and removing from the left cannot increase it. That can justify shrinking while sum>target. Keep leading zeros when equality is reached, or the longest match may shrink. The implementation validates the whole nonnegative domain first, even if the target is negative.

Signed input breaks that proof. On [3,-2], target 1, discarding 3 immediately after an overshoot loses the full answer when -2 arrives. Sorting changes adjacency. Kadane maximizes sum rather than length at one exact sum. A set can tell whether a required prefix exists but cannot return its earliest boundary. Keeping all positions is unnecessary for one longest answer; it becomes relevant when all matching ranges must be returned, whose output may be quadratic.

An inequality such as sum at least k does not reduce to one required key. A latest-position map can help shortest exact equality, but it needs its own update and nonempty proof. Do not swap map metadata without changing the invariant.

## Edge cases, mistakes and revision

Check no match, a matching singleton, a full-range answer, repeated zero prefixes, negative target, ties at different starts and sums outside int. [1,-1, 1] with target 1 has length 3, not the first singleton found. An early return on the first match is wrong. Do not overwrite a first occurrence, confuse end boundaries with element indices, or add frequencies to a length answer.

For revision, derive P [l]=P [r]-k and then explain why earliest dominates. Prove the seed handles starts at zero. Explain why frequency and latest metadata answer different questions on three zeros. Describe why the signed window counterexample fails before reaching for a different data structure.

## Interview questions with answers

Why does keeping one boundary suffice? For a fixed key and every future end, the smallest boundary gives the greatest distance. Does the first matching range settle the answer? No. Later ends may create longer matches. Does a repeated prefix mean the current value is zero? No. The intervening whole range sums to zero. Why use long keys? Different mathematical prefixes must not collide through int overflow. Does a HashMap's iteration order matter? No. The algorithm only performs direct key lookups and first insertion.

Can I use this for arbitrary sum inequalities? Not unchanged. One equality key becomes a range of eligible prefix values. Can I count matches from the earliest boundary? Not all of them. Frequency retains multiplicity, which first occurrence deliberately discards.

Sources and specific disagreements are recorded in the research ledger. Original reasoning here follows the PDF mapping, independently tested prefix arithmetic and Java's actual collection contract.
