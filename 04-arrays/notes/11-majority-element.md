# Majority Element

A repeated value is not necessarily a majority. In `[1,1,2,3,4]`, one is the most frequent value, but it occupies only two of five positions. A strict majority must occupy more positions than all other values combined. Here that would require at least three copies. There is no majority.

This distinction decides what information I need to keep. If I need every exact frequency, I can count each distinct value. If I only need the possible strict majority, I can cancel unequal pairs and keep one candidate. That smaller summary has a condition: a surviving candidate is not proof that a majority exists. Unless existence is promised, I must count the candidate in the original input.

## Original source and prerequisites

The original row maps **Boyer-Moore Voting Algorithm** and **Frequency Counting** to Majority Element. Both are explained here and in their separate guides. This row does not silently promise that a majority exists, that values are positive, or that values fit a small direct-address array.

Read [Array Traversal](01-array-traversal.md) for processed-prefix reasoning and the [space analysis](../../02-time-and-space-complexity/notes/14-space-complexity.md) before comparing a map with a few scalar variables. [Duplicate Numbers](10-duplicate-numbers.md) asks a different question: two copies suffice for duplication but may be far short of a majority. [HashSet membership](../../patterns/hash-set-membership.md) remembers whether a value appeared, not how often.

## Choose the threshold and output

For input length n, a strict majority has count greater than floor(n/2). At most one value can meet that condition. If two different values each occupied more than half the positions, their combined counts would exceed n.

A mode is a value with maximum frequency. A mode can exist without a majority, and several values can tie for mode. The one-candidate voting algorithm does not solve the mode problem. On `[1,1,2,3,4]`, our voting pass can finish with candidate four even though one is the unique mode.

Our general helper returns OptionalInt: present for a genuine strict majority, empty otherwise. Zero, minus one and Integer.MIN_VALUE remain ordinary possible answers, so none can serve as a missing-result sentinel. Null is rejected. Empty input has no strict majority. Inputs remain unchanged. The official Easy practice guarantees a majority and uses an int return; its wrapper rejects a missing answer outside that guaranteed domain.

The Medium extension changes the threshold to more than floor(n/3). It can have zero, one or two answers. One candidate no longer suffices. That extension uses two live candidates and cancellation of three distinct values. It is explained separately rather than treated as a cosmetic change to division by two.

![Diagram: 11 majority element](../diagrams/11-majority-element.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input [1, 1, 2, 3, 4]"] --> B["Mode is 1, with two copies"]
 B --> C["Strict majority needs more than 5 / 2"]
 C --> D["Two is not more than two: no majority"]
 D --> E["Voting survivor can be 4"]
 E --> F["Recount original input before accepting"]
```

</details>

[Editable diagram source](../diagrams/11-majority-element.mmd).

## Baseline: count a proposed value by scanning again

For each input value, traverse the complete input and count equal values. If its count exceeds n/2, return it. If every proposed value fails, return no majority. Equal values may trigger repeated work, but that does not affect correctness.

Why is the baseline complete? Any majority is one of the input values. Eventually an occurrence of it is proposed, and the complete scan sees all its copies. Why is it sound? A returned value passed the actual full-input threshold, not a prefix approximation.

The worst case takes n candidate scans of n positions, or O(n squared) time. There is only a candidate value and a counter in addition to loop state, so auxiliary storage is O(1). If the first proposed value is a majority, one complete scan settles the answer in O(n). That favorable case is not the worst-case bound. Empty input returns without proposing a candidate.

This is a useful reference implementation and an independent way to explain the request. It is not the desired large-input method when a majority may be absent.

## Frequency Counting: keep the work instead of repeating it

A map stores a counter for each distinct value seen so far. Before processing a position, counts[v] equals the number of v occurrences in the already-processed prefix. Read one value, add one to its old count, and store the new count. This accounts for exactly one new occurrence.

A count greater than the complete input's n/2 is enough to return immediately. Future positions cannot remove already-seen copies. But compare against the original n, never the prefix length. On `[1,1,2,2,2]`, the first two ones form a majority of that short prefix, not of the whole input. The full threshold is two, and two is not greater than two. The final two reaches three and qualifies.

If no counter crosses the full threshold by the end, every value's complete frequency is at most n/2. Returning empty is then correct. The map stores exact prefix information, unlike voting balance.

A HashMap accepts arbitrary signed integer keys, so no value-range offset or enormous direct-address array is needed. With suitable hash dispersion, basic operations have expected constant cost. The helper therefore takes expected O(n) time and O(d) auxiliary live entries for d distinct values encountered before return. Boxed keys, boxed counts and table capacity are real storage. Expected is not an unconditional worst-case hashing guarantee.

A [frequency array](../../patterns/frequency-array.md) can be preferable for a small explicitly bounded dense domain. Its O(D) allocation and initialization for domain width D still count. The original row gives no such domain. Do not infer one merely because the sample uses one, two and three.

![Diagram: 11 majority frequency](../diagrams/11-majority-frequency.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original input [1, 1, 2, 2, 2], threshold 2"] --> B["Read first 1: count 1 is one"]
 B --> C["Read next 1: count 1 is two, not enough"]
 C --> D["Read 2, 2: count 2 is two, not enough"]
 D --> E["Read final 2: count 2 is three"]
 E --> F["3 > original 5 / 2, return 2"]
```

</details>

[Editable diagram source](../diagrams/11-majority-frequency.mmd).

## Boyer-Moore: remove unequal pairs conceptually

Imagine removing two occurrences with different values. If a strict majority existed before removal, it still dominates the remaining bag. The pair removes at most one copy of that majority and exactly two total items. Its lead over all other values cannot disappear.

This implication goes in one direction. Removing one and two from `[1,2,3]` leaves `[3]`, whose only value is a majority of the residual bag. Three was not a majority of the original input. Pair cancellation preserves a real answer but can manufacture an apparent residual winner when the original had none.

The algorithm does not actually delete array elements. It represents the uncancelled bag with a candidate and a balance. While balance is positive, all remaining conceptual copies have the candidate value. A matching new value adds one. A different value cancels one candidate copy and itself, decreasing balance. At balance zero, there is no active candidate, so the next value starts a new candidate with balance one.

The old candidate variable can still contain a number when its balance reaches zero. That number has no active meaning. Treating it as a sentinel or rejecting future occurrences of it would break the algorithm. Every int is legal.

## The prefix invariant and proof

After processing any prefix, its occurrences can be partitioned into unequal-value pairs plus balance unpaired copies of the current candidate. If balance is zero, no unpaired occurrence remains and the stored candidate value is irrelevant.

The empty prefix establishes the invariant. Starting a candidate at zero balance adds one unpaired occurrence. A match adds another identical occurrence. A mismatch pairs the new occurrence with one unpaired candidate and removes both from the residual summary. Each case preserves the partition.

Suppose a strict majority M exists in the full input. Repeated removal of unequal pairs cannot eliminate its lead. The final residual must therefore be nonempty and contain M. Since the residual contains only candidate copies, the final candidate must be M. Equivalently, no value other than that candidate can occupy more than half of the original positions: every unequal pair contributes at most one occurrence of any other value, and the residual contributes none.

This proves candidate sufficiency under the existence promise. It does not prove that the candidate qualifies when the promise is absent. Balance is the number of uncancelled copies, not the candidate's frequency in the original input. A final balance of one can accompany four actual copies or just one.

![Diagram: 11 majority pairs](../diagrams/11-majority-pairs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["[2, 2, 1, 1, 1, 2, 2]"] --> B["Read 2, 2: candidate 2, balance 2"]
 B --> C["Read 1, 1: remove two unequal pairs"]
 C --> D["Balance zero: old candidate is inactive"]
 D --> E["Read 1: candidate 1, balance 1"]
 E --> F["Read 2: remove unequal pair, balance 0"]
 F --> G["Read final 2: candidate 2, balance 1"]
 G --> H["Recount: four original 2s, 4 > 7 / 2"]
```

</details>

[Editable diagram source](../diagrams/11-majority-pairs.mmd).

## Dry run: cancellation and verification are different work

Use `[2,2,1,1,1,2,2]`. The first two values choose candidate two and raise balance to two. The next one consumes one candidate copy, leaving balance one. The next one consumes the other, leaving zero. Four positions have been partitioned into two unequal pairs.

The fifth value is one. With no active residual, it becomes candidate one with balance one. The sixth value is two, which cancels it and returns balance to zero. The last two starts candidate two with balance one. Only one conceptual copy remains, but the original input contains four twos.

A second pass counts those four original copies. Four is greater than floor(7/2), so two is the verified answer. The input array was never changed; cancellation was a proof model for the summary.

On `[1,2,3]`, one and two cancel, then three survives with balance one. The second pass finds only one original three. One is not greater than floor(3/2), so the helper returns empty. This is the case that catches a one-pass return with no existence promise.

If final balance is zero, the complete input consists of unequal pairs. No value can own more than one occurrence per pair, so none can exceed half. Our implementation can return empty without a recount in that case. All other nonempty residuals are verified.

## Cost and boundaries

The voting pass visits each position once and the verification pass visits it at most once more. Total worst-case time is O(n), with O(1) auxiliary words. Two passes are still linear. The input array is existing caller storage, not a new allocation made by the method.

Balance and original frequency never exceed the int-valued array length. The threshold check uses count > n/2, avoiding multiplication such as 2*count that could overflow on a large array. This bound is about Java array input, not an unbounded event stream with arbitrary-duration counts.

Verification requires access to the original occurrences again. An array supports that replay. A one-shot stream with no majority promise cannot simply rewind. Storing all values would change the storage model. Name that limitation before calling a candidate-only stream summary a complete detector.

## From one candidate to two

For more than n/3, at most two values qualify. Three qualifying counts would exceed n. Removing three distinct values preserves every genuine qualifying value, because it removes at most one copy of each while the total length falls by three.

Keep two distinct live candidate values and their residual balances. Match a live value before filling an empty slot. Only when the new value matches neither live candidate and both slots are occupied do we remove one copy from each slot along with the new occurrence. Those are three distinct values.

Every true qualifying value must survive among the at most two final live candidates. Both still need fresh original counts. Compare each count with the original n/3, not the reduced residual size. The helper returns each qualifying value once and sorts at most two output values for a deterministic ascending course contract. That ordering is a helper choice, not a claim that residual order carries meaning.

## Mistakes and edge cases

A set loses frequency. A maximum-frequency guess confuses mode with majority. A candidate-only return assumes existence without saying so. Checking balance > n/2 confuses residual copies with original frequency. Using >= accepts exactly-half input such as `[1,1,2,2]`.

Test empty input, one value, an exact tie, a late-changing candidate, zero, negative values and both signed extrema. Test `[1,1,2,3,4]` as a unique-mode counterexample and `[1,2,3]` as a false residual winner. For n/3, test `[1,2]` with two valid answers and `[1,2,3]` with none. Test vacancy-before-match bugs and repeated calls with independently mutable result lists.

## Practice and revision

[Majority Element, Easy 169](../../problem-sets/majority-element.md) has a guaranteed strict majority. Compare rescanning, frequency counting and verified voting, then explain which pass the promise would allow a minimal judge-only implementation to omit. [Majority Element II, Medium 229](../../problem-sets/majority-element-ii.md) changes the candidate bound and cancellation size. Each page gives increasing hints, complete original Java, proof, dry runs and local official-example checks. No Hard problem is added merely to fill a difficulty heading.

For revision, state the threshold before choosing state. Exact counts keep all distinct frequencies. Voting keeps only a sufficient candidate set and a cancellation invariant. Candidate survival and original qualification are separate claims. Preserve arbitrary int values and read-only ownership. Verify against the original denominator.

**Can the balance be the frequency?** No. On the seven-item trace, balance is one and original frequency is four.

**Why does a real majority survive?** An unequal pair removes at most one copy of it and one competing copy, preserving its strict lead.

**Why does a survivor need verification?** Cancellation can leave a value even when the original has no majority.

**Why not change the divisor to three in the one-candidate loop?** Two different values can both exceed n/3. The state and cancellation proof must change too.

## Complete tested Java

The first class contains all strict-majority approaches. The official int-return wrapper is separate and shown with its practice. The two-candidate class appears in the Medium practice and its pattern guide.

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

[Compiled source](../src/main/java/atlas/arrays/MajorityVotes.java) | [Voting pattern](../../patterns/boyer-moore-voting.md) | [Frequency Counting](../../patterns/frequency-counting.md) | [Comparison](../../comparisons/majority-frequency-vs-voting.md) | [Arrays](../README.md) | [Repository root](../../README.md)

## Sources

- https://www.cs.utexas.edu/~moore/best-ideas/mjrty/
- https://www.cs.utexas.edu/~misra/Notes.dir/HeavyHitters.pdf
- https://www.cs.rug.nl/~wim/pub/whh348.pdf
- https://learning.tlapl.us/specs/Majority/
- https://leetcode.com/problems/majority-element/description/
- https://leetcode.com/problems/majority-element-ii/description/
- https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashMap.html
- https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/OptionalInt.html
