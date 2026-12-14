# Equal prefix states count the ranges between them

[Hashing](../README.md) | [Repository](../../README.md)

I do not need to remember every earlier subarray. I need to remember how many earlier boundaries had the state I need now. When the current state repeats, every earlier matching boundary gives a different nonempty range ending here.

Use the [repository roadmap](../../README.md) for prefix-sum prerequisites, then read [frequency counting](03-frequency-counting.md) and [composite keys](18-custom-hashing.md). This lesson connects those ideas. The older [sum-equals-K](07-subarray-sum-equals-k.md), [longest sum-K span](08-longest-subarray-with-sum-k.md) and [XOR count](09-subarray-xor-equals-k.md) remain their own source rows. A link to them is not extra completion here.

## Boundaries make the proof smaller

For an array of length n, boundary j means the first j elements have been read. P(0)=0 and P(j) is the sum of elements before j. The half-open range [i,j) has sum P(j)-P(i). It has sum zero exactly when P(j)=P(i). The empty prefix is a boundary, not an empty range that should be counted. Restrict i<j so every answer is nonempty.

This is cancellation, not magic attached to a map. XOR also cancels because X xor X is zero. A prefix minimum does not have an inverse. Equal prefix minima do not imply a useful zero contribution between them. A rolling fingerprint can collide and needs verification; the exact long sums and immutable difference pairs here are the actual states, not approximate hashes.


![Diagram: exact boundary-state reasoning](../diagrams/19-count-equal-prefix-states.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Boundary 0: state 0
frequency 1, answer 0"] --> B["Read 2: state 2
0 earlier matches, answer 0"]
 B --> C["Read -2: state 0
1 earlier match, answer 1"]
 C --> D["Read 0: state 0
2 earlier matches, answer 3"]
 D --> E["Read 2: state 2
1 earlier match, answer 4"]
 E --> F["Read -2: state 0
3 earlier matches, answer 7"]
 F --> G["At each step: query first
then record this boundary"]
```

</details>

[Editable source](../diagrams/19-count-equal-prefix-states.mmd).

## Start with direct enumeration

Choose a left endpoint, extend the right endpoint, and update a long sum. Each extension tests one range. There are n (n+1)/2 ranges, so the implementation takes Theta(n squared) time even when all values are zero. It needs O(1) auxiliary space. It is a useful independent baseline and works with negative values. Recomputing each range sum from scratch would instead take Theta(n cubed).

## Count earlier states, then insert

Seed the map with state 0 frequency 1. Start answer 0 and prefix 0. For each element, add it to prefix. Read the old frequency for that prefix and add it to the answer. Only then increase the frequency. If I insert first, the current boundary matches itself and I add one empty range on every step.

Before processing boundary j, the map contains exactly P(0) through P(j -1), with their multiplicities. Its lookup therefore counts precisely the eligible left boundaries. Recording P(j) restores the invariant for the next step. Each valid range has one right boundary and is counted once. This is the correctness proof for both map implementations.

A HashMap gives expected O(n) total time when hashes disperse well, O(n) auxiliary entries, and no worst-case constant-time promise from this explanation. An ordered TreeMap gives O(n log (n+1)) worst-case time and O(n) entries. Each uses fixed-width long keys. All-zero input keeps one entry, but distinct running sums can need n+1 entries. The quadratic method can be simpler for a tiny input. The ordered method is useful when a deterministic comparison-based bound matters more than expected linear work.

## Derive the state from the constraint

For equal zeros and ones, map 0 to -1 and 1 to +1. Equal boundary balances imply equal counts inside the range. Do not change the caller's array. The binary helper rejects any value outside 0/1. For three symbols, one difference is insufficient. Retain (count 1-count 0, count 2-count 0). If both differences repeat, both changes equal the change in count 0, so all three range counts are equal. Conversely equal range counts leave both differences unchanged. A record gives content equality for this exact pair.

The ternary helper validates 0/1/2 and uses expected O(n) time, O(n) entries. Its two signed differences are between -n and n, so they fit int. Neither the raw three counts nor the total prefix length is the right equivalence class. Two balanced prefixes of different lengths must be allowed to match.

## Numeric and ownership contract

All helpers reject null, accept empty input with answer 0, keep their state local, and never mutate input. For a Java int array, even the largest mathematical sum magnitude is less than 2^62 because both its length and each value are int-bounded. A long running sum is therefore enough without modular wraparound. The maximum range count n (n+1)/2 is also below Long.MAX_VALUE; multiply in long if calculating that formula. An int answer fails for 100000 zeros, which have 5000050000 valid ranges. Using int for the sum can create fake equal states after wraparound.

## Read the worked states, then change the question

The diagram traces [2,-2,0,2,-2]. States at boundaries 0..5 are 0,2,0,0,2,0. Earlier match counts are 0,1,2,1,3. The answer is 7. Offline, state 0 appears 4 times and state 2 appears 2 times, giving choose(4,2)+choose(2,2)=7. The offline formula works because every unordered pair of distinct boundary positions has one chronological order. The streaming version avoids needing all final groups first. [The output ledger](../worked-examples/equal-state-ledger.md) connects this to actual compiled output.

[Prefix hashing](../patterns/equal-state-prefix-hashing.md) chooses a cancellable exact state. [Frequency mapping](../patterns/earlier-state-frequency.md) chooses how much history the answer needs. The [comparison](../comparisons/count-longest-and-cuts.md) shows why a frequency is wrong when the question asks for the longest span, and why counting all overlaps is not maximum disjoint partitioning.

## Mistakes and recognition

A contiguous range with a neutral total or equal category counts is a strong clue. First derive a relation between its two boundary states. Check that equal states are sufficient and necessary. Then ask whether to count, maximise a length, or partition. Negative values make a monotone shrink rule unreliable, so a generic sliding window is not justified. Do not keep only a set when each earlier occurrence must count. Do not replace a frequency with the latest index, omit the empty boundary, insert before querying or pack a composite state into a lossy integer.

## Practice and revision

The [practice route](../problem-sets/equal-state-practice.md) has three separate original solutions and nine progressive hints. Easy 1221 counts disjoint balanced pieces, Medium 525 finds the longest balanced binary span, and Hard 1542 allows equal digit parity or one-bit differences. They deliberately separate nearby tasks instead of pretending every state problem needs the same map. These local tests are not online verdicts.

## Revision check

I should be able to derive the state before writing the map loop. Seed exactly one empty boundary, query earlier frequencies before insertion, and keep the answer in long. An empty array gives zero, a single zero gives one, and repeated zero states add several distinct ranges rather than one. Changing the goal to longest distance or disjoint pieces changes the stored history, even when the state stays the same.

## Interview questions with reasoning

**Why does one repeated state contribute more than one answer?** Each earlier occurrence is a different left boundary. Their ranges end together but start differently, so they are distinct.

**Why is frequency 0 seeded with 1?** The boundary before the first element is a real candidate. Without it, a valid range starting at element 0 has no recorded left boundary.

**Can a set replace the map?** Only for existence. A set loses multiplicity, so it cannot count all ranges. A first-index map solves a different maximum-length question.

**Is the hash itself the state?** No. HashMap uses hash codes to locate candidate keys and equality to distinguish them. We store exact long sums or immutable pairs. Treating a rolling fingerprint as proof of equality changes correctness.

**What would invalidate equal-state reasoning?** A non-invertible aggregate such as minimum does not supply the same cancellation proof. For parity-palindrome ranges, equality alone is too strict because one odd count is also allowed. State the relation before choosing storage.


## Exact Java 17 implementation

[Compiled source](../src/main/java/atlas/hashing/EqualPrefixStates.java)

```java
package atlas.hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/** Counts nonempty contiguous ranges. Inputs are never changed. */
public final class EqualPrefixStates {
    private EqualPrefixStates() {}

    public record Difference(int onesMinusZeros, int twosMinusZeros) {}

    public static long zeroSumByExtending(int[] values) {
        Objects.requireNonNull(values, "values");
        long answer = 0;
        for (int left = 0; left < values.length; left++) {
            long sum = 0;
            for (int right = left; right < values.length; right++) {
                sum += values[right];
                if (sum == 0) answer++;
            }
        }
        return answer;
    }

    public static long zeroSumByHashFrequency(int[] values) {
        return zeroSumByFrequency(values, new HashMap<>());
    }

    public static long zeroSumByOrderedFrequency(int[] values) {
        return zeroSumByFrequency(values, new TreeMap<>());
    }

    private static long zeroSumByFrequency(int[] values, Map<Long, Long> earlier) {
        Objects.requireNonNull(values, "values");
        earlier.put(0L, 1L); // Boundary zero is the empty prefix, not an empty answer.
        long prefix = 0;
        long answer = 0;
        for (int value : values) {
            prefix += value;
            long matches = earlier.getOrDefault(prefix, 0L);
            answer += matches; // Only earlier boundaries are eligible.
            earlier.put(prefix, matches + 1);
        }
        return answer;
    }

    public static long equalBinaryCounts(int[] values) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Long> earlier = new HashMap<>();
        earlier.put(0, 1L);
        int balance = 0;
        long answer = 0;
        for (int value : values) {
            if (value != 0 && value != 1) throw new IllegalArgumentException("binary values required");
            balance += value == 0 ? -1 : 1;
            long matches = earlier.getOrDefault(balance, 0L);
            answer += matches;
            earlier.put(balance, matches + 1);
        }
        return answer;
    }

    public static long equalTernaryCounts(int[] values) {
        Objects.requireNonNull(values, "values");
        Map<Difference, Long> earlier = new HashMap<>();
        earlier.put(new Difference(0, 0), 1L);
        int zeros = 0, ones = 0, twos = 0;
        long answer = 0;
        for (int value : values) {
            switch (value) {
                case 0 -> zeros++;
                case 1 -> ones++;
                case 2 -> twos++;
                default -> throw new IllegalArgumentException("only 0, 1 and 2 are allowed");
            }
            Difference state = new Difference(ones - zeros, twos - zeros);
            long matches = earlier.getOrDefault(state, 0L);
            answer += matches;
            earlier.put(state, matches + 1);
        }
        return answer;
    }
}
```
