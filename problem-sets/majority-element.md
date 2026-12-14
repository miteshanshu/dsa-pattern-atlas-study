# Majority Element

Official practice 169, Easy. The verified Java entry is `int majorityElement(int[] nums)`. The input has one through 50,000 positions, values range from minus one billion through one billion, and a strict majority is guaranteed to exist. A strict majority occurs more than floor(n/2) times. The follow-up asks for linear time and constant auxiliary space.

The official examples return three for `[3,2,3]` and two for `[2,2,1,1,1,2,2]`. The guarantee matters as much as those examples. A candidate-only voting return can be valid under that promise, but not for an arbitrary array that might have no majority. The reusable implementation below verifies instead of quietly depending on the promise.

## State the helper contract

The shared MajorityVotes class accepts arbitrary signed ints, rejects null and leaves input unchanged. Its OptionalInt return distinguishes no result from every legal int value. An empty array has no majority. The practice wrapper returns an int and throws IllegalArgumentException if the shared helper reports no majority. Empty input, wider signed values and absent majorities are labelled helper behavior outside the official promised domain.

No sentinel value is available. Zero, minus one and Integer.MIN_VALUE can each be the actual answer in the general helper. Do not return one of them to mean missing. The official int signature works because the problem guarantees a result, not because some integer is reserved.

## Hints in increasing detail

1. If I propose an input value, what full scan would certify that it owns more than half the positions?
2. A map can retain those counts instead of rescanning for each proposed value. Which length belongs in the threshold check?
3. Remove one occurrence of each of two different values. Can a genuine majority lose its lead?
4. Represent the uncancelled equal copies with a candidate and balance. After all cancellations, recount the candidate in the original input unless existence is guaranteed.

## Baseline with repeated counts

Propose each input value, count its complete frequency with another traversal, and return it if that count exceeds n/2. Any genuine majority is among the proposed values, and a returned value passed the actual threshold. That establishes completeness and soundness.

Repeated equal candidates can cause repeated scans. The worst case takes O(n squared) time and O(1) auxiliary words. A majority proposed first can settle the result after one O(n) scan. Do not report that favorable path as the worst case. The baseline is useful for reasoning and small independent checks, not the follow-up's requested linear bound.

## Exact frequency map

Read each value and increase its map count. After a processed prefix, the map contains exact prefix multiplicities. Once a count exceeds the original complete n/2, that value already owns enough original copies to be the answer. Unseen positions cannot erase them.

On `[1,1,2,2,2]`, the threshold is two throughout. The two initial ones do not qualify. The third two eventually raises its count to three and qualifies. Using the processed-prefix length would accept one too early.

With suitable hash dispersion, map operations give expected O(n) time and O(d) auxiliary storage for d encountered distinct values. It meets the linear-time goal under that expected model but not the constant-space follow-up. The backing table and boxed entries still occupy memory.

## Voting without the map

Unequal pairs cannot destroy an existing majority. A pair removes at most one majority occurrence and one other occurrence. Repeating that cancellation leaves the real majority, if present, among the unpaired residue.

The algorithm keeps candidate and balance. If balance is zero, adopt the new value with balance one. If the next value matches, add one. Otherwise cancel it with one residual copy and subtract one. The input array itself is not edited.

The processed-prefix invariant is a partition into removed unequal pairs and balance copies of one live candidate. It holds initially and each of the three branches preserves it. Under the existence promise, the final live candidate must equal the majority. Without that promise, it is merely the only possible majority.

## Full dry run

For `[2,2,1,1,1,2,2]`, start with no live candidate. Read two and set candidate two, balance one. Read another two and raise balance to two. Read one and reduce balance to one. Read another one and reduce it to zero. The first four positions have been paired away.

Read the fifth value one and start candidate one with balance one. The next two cancels it and returns balance to zero. The last two starts candidate two with balance one. The final balance is one, not four. It counts only uncancelled copies.

Recount the original input: two appears four times. Original floor(7/2) is three. Four is greater than three, so the shared helper returns a present two and the practice wrapper extracts it.

![Diagram: majority 169 promise](diagrams/majority-169-promise.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Official [3, 2, 3], strict majority promised"] --> B["3 starts, 2 cancels it, 3 starts again"]
 B --> C["Candidate 3, residual balance one"]
 C --> D["Reusable helper recounts two original 3s"]
 D --> E["2 > original 3 / 2, return int 3"]
```

</details>

[Editable diagram source](diagrams/majority-169-promise.mmd).

## Why verification remains in the reusable method

On `[1,2,3]`, one and two cancel, leaving candidate three. Three appears once, so it does not exceed original floor(3/2). Returning three without the problem's guarantee would be wrong. The reusable method recounts and returns empty; the int wrapper rejects the missing answer.

A final zero balance already excludes a majority: every occurrence belongs to an unequal pair, so no value can own more than one occurrence per pair. The implementation returns empty immediately in that case. Any nonzero residual is verified with a fresh original-frequency counter.

Official 169 permits a minimal guaranteed-majority implementation to return the final candidate after one pass. Our extra verification is a deliberate broader contract, not a claim that the official problem lacks its guarantee. Two passes still satisfy O(n) time and O(1) auxiliary space.

![Diagram: majority 169 absence](diagrams/majority-169-absence.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Helper extension [1, 1, 2, 2]"] --> B["Two 1s then two cancellations"]
 B --> C["Residual balance zero"]
 C --> D["Unequal pairs exclude strict majority"]
 D --> E["General helper returns empty"]
 E --> F["169 int wrapper rejects missing answer"]
```

</details>

[Editable diagram source](diagrams/majority-169-absence.mmd).

## Cost and integer safety

The voting pass visits n values. Verification visits at most n more. Total worst-case time is O(n), and auxiliary storage is a fixed number of machine words plus a bounded OptionalInt result. No map, copied array or mutation is hidden in that claim.

Balance and copies are bounded by Java array length, so they fit int. The comparison copies > values.length/2 avoids an unnecessary multiplication that could overflow on a larger int-sized array. A one-shot unbounded stream would need a different replay and numeric contract.

## Common wrong answers

A set records distinct values but loses copies. Returning the most frequent-looking value confuses mode with strict majority. On `[1,1,2,3,4]`, one is the unique mode but no value exceeds half. Voting may finish with four, which is fine as a candidate but wrong as an unverified answer.

Do not reset candidate on every mismatch. A mismatch consumes one residual copy; only zero balance makes the slot inactive. Do not adopt a value at zero and then count it again through an independent matching branch. Do not compare final balance with n/2 or use >= to accept exact halves.

Keep original n for all thresholds. Do not use the residual length, which can make a lone false survivor look unanimous. Keep the input unchanged if the documented helper is read-only. Sorting the original array is a different ownership contract.

## Verification evidence

All three strict-majority approaches are checked against an independent sorted-run oracle on all 87,381 arrays of length zero through eight over four values, including both signed extrema. Two thousand seeded full-int collections add random arrays and forced-majority permutations when nonempty. Tests include nulls, exact-half ties, false survivors, mode counterexamples, late candidate changes, zero and nonmutation.

The official 50,000-position shape tests the map and voting methods without running a deliberately quadratic baseline over a huge diverse input. It checks a real majority among many distinct competitors. The complete atlas Java 17 clean verify passes 577 JUnit methods, 307 Arrays and 22 new, with zero failures, errors or skips.

Three ordinary-instance local adapters, one per approach, pass both official examples, six checks total. Those adapters retain the separately compiled original MajorityVotes helper dependency; the wrapper alone is not represented as a paste-ready standalone judge solution. The two full classes below make that dependency visible. There is no online submission or accepted-result claim.

## Interview checks and revision

**What does balance count?** Only unpaired candidate copies in the conceptual prefix partition, not original frequency.

**What does the majority promise buy?** It turns the final candidate from the only possible answer into the guaranteed answer. Without it, verification is necessary.

**Why not sort?** Sorting a copy can expose a candidate but changes the time/storage tradeoff. Sorting the original input would violate this helper's read-only contract.

**Why can a mode fail?** Maximum frequency can still be at most half, so mode and strict majority are different requests.

Start with the actual threshold, show why unequal-pair removal preserves a genuine winner, and show a false survivor to justify verification. Then explain the storage saved compared with exact counts.

## Complete Java implementation

The reusable implementation is followed by the official int-return course wrapper. Keep both when running this repository version.

```java
package atlas.arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalInt;

/** Read-only strict-majority searches over arbitrary ints. Empty input has no majority. */
public final class MajorityVotes {
  private MajorityVotes() {}

  /** O(n squared) worst-case time, O(1) auxiliary storage. */
  public static OptionalInt byRescanning(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int value : values) {
      int copies = 0;
      for (int item : values) if (item == value) copies++;
      if (copies > values.length / 2) return OptionalInt.of(value);
    }
    return OptionalInt.empty();
  }

  /** Expected O(n) time under suitable hash dispersion, O(d) distinct-key storage. */
  public static OptionalInt byFrequency(int[] values) {
    Objects.requireNonNull(values, "values");
    Map<Integer, Integer> counts = new HashMap<>();
    for (int value : values) {
      int copies = counts.getOrDefault(value, 0) + 1;
      counts.put(value, copies);
      // The denominator is the complete input length, not the prefix length.
      if (copies > values.length / 2) return OptionalInt.of(value);
    }
    return OptionalInt.empty();
  }

  /** O(n) time, O(1) auxiliary storage; verifies existence in a second pass. */
  public static OptionalInt byVoting(int[] values) {
    Objects.requireNonNull(values, "values");
    int candidate = 0;
    int balance = 0;
    for (int value : values) {
      if (balance == 0) {
        candidate = value;
        balance = 1;
      } else if (value == candidate) {
        balance++;
      } else {
        balance--;
      }
    }
    // A zero residual proves that every occurrence was paired with a different one.
    if (balance == 0) return OptionalInt.empty();
    int copies = 0;
    for (int value : values) if (value == candidate) copies++;
    return copies > values.length / 2 ? OptionalInt.of(candidate) : OptionalInt.empty();
  }
}
```

```java
package atlas.arrays;

/** Official 169 guarantees a strict majority. These wrappers reject a missing answer. */
public final class MajorityElementPractice {
  private MajorityElementPractice() {}

  public static int byRescanning(int[] values) {
    return MajorityVotes.byRescanning(values)
        .orElseThrow(() -> new IllegalArgumentException("no strict majority"));
  }

  public static int byFrequency(int[] values) {
    return MajorityVotes.byFrequency(values)
        .orElseThrow(() -> new IllegalArgumentException("no strict majority"));
  }

  public static int majorityElement(int[] values) {
    return MajorityVotes.byVoting(values)
        .orElseThrow(() -> new IllegalArgumentException("no strict majority"));
  }
}
```

[Reusable compiled source](../04-arrays/src/main/java/atlas/arrays/MajorityVotes.java) | [Wrapper compiled source](../04-arrays/src/main/java/atlas/arrays/MajorityElementPractice.java) | [Source note](../04-arrays/notes/11-majority-element.md) | [Voting pattern](../patterns/boyer-moore-voting.md) | [Frequency Counting](../patterns/frequency-counting.md) | [Medium extension](majority-element-ii.md) | [Repository root](../README.md)

## Sources

- https://leetcode.com/problems/majority-element/description/
- https://www.cs.utexas.edu/~moore/best-ideas/mjrty/
- https://www.cs.utexas.edu/~misra/Notes.dir/HeavyHitters.pdf
- https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashMap.html
- https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/OptionalInt.html
