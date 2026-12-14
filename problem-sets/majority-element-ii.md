# Majority Element II

Official practice 229, Medium. The verified Java entry is `List<Integer> majorityElement(int[] nums)`. Given n integer positions, return every value occurring strictly more than floor(n/3) times. The input has one through 50,000 values, each between minus one billion and one billion. Unlike the strict-majority exercise, a qualifying value need not exist.

The official examples return `[3]` for `[3,2,3]`, `[1]` for `[1]`, and `[1,2]` for `[1,2]`. The last example is important: when n is two, floor(n/3) is zero, so both values qualify. Reusing a single candidate from the n/2 problem cannot collect both answers.

## Output and helper contract

At most two values can exceed n/3. Three different qualifying counts would sum to more than n, which is impossible. The helper returns each qualifying value once in ascending order. That ordering makes tests and demos deterministic; it is not a property of the voting residue.

All three approaches reject null and preserve the original input. They accept arbitrary signed ints and an empty array as labelled course extensions beyond the official domain. Empty input returns a fresh mutable empty list. Every returned list is independently mutable, including empty results. Values are not used as sentinels.

## Hints in increasing detail

1. How many distinct values can each occupy strictly more than one third of all positions?
2. Exact counts are a direct baseline. Which counts must be compared with the original complete length?
3. For the constant-space method, remove one occurrence of each of three distinct values. Can any true qualifier disappear?
4. Keep two distinct live candidates, match them before filling vacancies, and recount surviving candidates with fresh counters before returning anything.

## Repeated rescanning baseline

For every proposed input value, count its copies with a complete scan. Add it if the count exceeds original n/3, unless it is already in the output. At most two values can qualify, so checking the bounded output list for a duplicate takes O(1) time.

Every real answer appears among the proposed values and passes its full count check. Every returned value has been fully counted and qualifies. Avoiding repeated output values gives the requested unique result. Sorting at most two outputs costs bounded work.

Worst-case time is O(n squared). Many nonqualifying values can each trigger a full scan. Auxiliary storage apart from the at-most-two-value result is O(1). The baseline is useful for understanding and small tests, but not the linear-time follow-up on a large diverse input.

## Exact frequency map

Build counts[value] for every input position. After the scan, each entry contains its key's complete frequency. Iterate the entries and add keys whose count is strictly greater than original n/3. There are at most two such keys. Sort those selected values, not all keys.

This method is easy to verify because it retains exact original information. Under suitable hash dispersion, map construction takes expected O(n) time. Entry iteration depends on capacity plus size. With the default-growing map used here, this is included in the expected linear bound and O(d) auxiliary storage for d distinct keys. Boxed counts, entries and table capacity are not free.

The output list itself has at most two values. That does not make the map constant-space. A no-answer array of many distinct integers can still require many map entries.

## Two candidates instead of all counts

Pair cancellation is specific to the strict-half threshold. For more than n/3, remove triples of three distinct values. A qualifying value loses at most one copy while total length falls by three, so it remains above one third of what remains. Repeating this operation cannot remove a genuine answer completely.

Maintain two candidate values and two residual balances. First match a live candidate. If neither matches, fill an empty slot. If both slots are occupied and neither matches, the two candidate values and new value are distinct. Decrement both balances, conceptually removing one occurrence of all three.

The processed-prefix invariant is a partition into removed distinct triples plus residual copies of at most two distinct live values. Every branch preserves that partition. Any original qualifier must appear among the final live candidates. This is candidate completeness, not yet an existence proof for each survivor.

## Detailed dry run

Use `[1,2,3,1,2,1,2]`. Read one into the first empty slot and two into the second. Both balances are one. Three matches neither and both are occupied, so remove the triple one, two, three. Both balances become zero.

The next one starts a slot again. The next two starts the other. The final one and two each increase their matching live balance. The residue contains two copies of one and two copies of two. That residue is not the original histogram.

Recount from the original seven values. One appears three times and two appears three times. Original floor(7/3) is two. Both counts exceed two, so the final unique ascending result is `[1,2]`.

![Diagram: majority 229 recount](diagrams/majority-229-recount.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["[3, 2, 3]"] --> B["Slots hold 3 and 2"]
 B --> C["Last 3 matches live slot: balances 2 and 1"]
 C --> D["Fresh original counts are 2 and 1"]
 D --> E["Original 3 / 3 threshold is one"]
 E --> F["Only 3 has count greater than one: [3]"]
```

</details>

[Editable diagram source](diagrams/majority-229-recount.mmd).

## Slot ordering is part of correctness

Suppose the first slot is empty, the second is live with value two, and the next value is two. Match the second slot and increase its balance. If the code fills the first vacancy before checking that match, both live slots can hold two. A later decrement would no longer remove three distinct values.

The code therefore checks live first match, live second match, first vacancy, second vacancy, then distinct-triple cancellation. A stored value with zero balance is inactive and is not matched as if it were live. The particular initial zeros are irrelevant; zero can also be a legal real candidate.

![Diagram: majority 229 empty](diagrams/majority-229-empty.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["[1, 1, 2, 2, 3, 3]"] --> B["Original length six, threshold two"]
 B --> C["Each original count is exactly two"]
 C --> D["Two is not greater than two"]
 D --> E["No qualifying value, fresh empty list"]
```

</details>

[Editable diagram source](diagrams/majority-229-empty.mmd).

## Fresh verification, original denominator

After candidate generation, start fresh counters. Count original occurrences of each final live candidate. The two live values are distinct, so an else-if prevents double-counting one occurrence. Inactive slots are ignored even if their stale stored value appears in the input.

Accept only counts strictly greater than original n/3. A nonempty residual does not prove qualification. For `[1,2,3,4]`, each original count is one and the threshold is one, so no answer qualifies even if a survivor remains. `[1,1,2,2,3,3]` also has no answer: each count is exactly floor(6/3), not greater.

The distinct-triple theorem guarantees that no real answer was lost from the candidate set. Verification guarantees that every returned candidate is a real answer. Together those two directions establish the complete result. Sorting at most two returned values does not change membership.

## Cost and numeric limits

Every input position performs bounded scalar work in the candidate pass. Verification performs at most two equality checks per position. Time is O(n), auxiliary state is O(1) words, and output size is at most two values. No copied input or exact-frequency map is hidden in the voting implementation.

Balance and fresh counts are bounded by Java array length. Compare count > length/3 rather than multiplying count by three. Signed element values are compared for equality and sorted with Integer.compare, so Integer.MIN_VALUE and Integer.MAX_VALUE do not overflow through subtraction.

A general more-than-n/k algorithm needs k-1 candidates and its own data structure and update-cost analysis. This exact implementation is the fixed two-candidate Misra-Gries extension, not an arbitrary-k constant-time update service. It also needs replayable original input for verification.

## Mistakes worth testing

One candidate misses two-answer cases. Returning survivors without recounting accepts false positives. Using >= accepts exact thirds. Counting residual balances instead of original copies can reject real answers. Filling vacancies before live matches can duplicate candidates and invalidate cancellation. Treating zero as inactive loses a legal value.

Do not return one value twice if both stale storage fields happen to match. Do not share a mutable output list across calls. Do not mutate the caller's array to group equal values unless that ownership change is explicitly part of the method contract. A tiny answer does not prove that a map-based implementation has tiny auxiliary memory.

## Verification evidence

All three methods are checked against an independent copied-sort/run-length oracle over all 87,381 four-value arrays of length zero through eight, including signed extrema. Another 2,500 seeded full-int and small-alphabet collections are each checked before and after permutation. Tests cover zero, nulls, no answer, one answer, two answers, exact thresholds, stale slots, wrong vacancy order, unchanged input and independently mutable outputs.

The official 50,000-position shape contains two qualifying values among many distinct competitors. It tests frequency counting and voting without sending a quadratic baseline through an unnecessarily huge diverse input. The whole atlas Java 17 clean verify passes 577 JUnit methods, 307 Arrays and 22 new, with no failures, errors or skips.

Three complete standalone ordinary-instance Solution adapters, rescanning, frequency and voting, each pass all three official examples, nine checks total. Original official identity and Java entry were read and saved. These are local checks, not an online accepted-submission claim.

## Interview checks and revision

**Why exactly two candidates?** At most two values can exceed one third; a third distinct occurrence allows cancellation of a distinct triple.

**Why must matching happen before filling?** Otherwise a vacancy can copy an already-live value and destroy candidate distinctness.

**Why recount?** Residual balances omit cancelled copies and survivors need not meet the original threshold.

**Why use original n?** Qualification belongs to the original input, not a smaller residue where false candidates may dominate.

Explain candidate completeness and verified soundness separately. Then show `[1,2]` with two answers and `[1,2,3]` with none. Those short cases expose most incorrect shortcuts.

## Complete Java implementation

```java
package atlas.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Values occurring strictly more than floor(n/3) times, returned once in ascending order. */
public final class ThirdMajorities {
  private ThirdMajorities() {}

  /** O(n squared) time, O(1) auxiliary storage apart from at most two returned values. */
  public static List<Integer> byRescanning(int[] values) {
    Objects.requireNonNull(values, "values");
    List<Integer> result = new ArrayList<>(2);
    for (int value : values) {
      if (result.contains(value)) continue;
      int copies = 0;
      for (int item : values) if (item == value) copies++;
      if (copies > values.length / 3) result.add(value);
    }
    result.sort(Integer::compare);
    return result;
  }

  /** Expected O(n) time under suitable hash dispersion; O(d) auxiliary storage. */
  public static List<Integer> byFrequency(int[] values) {
    Objects.requireNonNull(values, "values");
    Map<Integer, Integer> counts = new HashMap<>();
    for (int value : values) counts.put(value, counts.getOrDefault(value, 0) + 1);
    List<Integer> result = new ArrayList<>(2);
    for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
      if (entry.getValue() > values.length / 3) result.add(entry.getKey());
    }
    result.sort(Integer::compare);
    return result;
  }

  /** O(n) time, O(1) auxiliary storage; unequal triples cancel, then candidates verify. */
  public static List<Integer> majorityElement(int[] values) {
    Objects.requireNonNull(values, "values");
    int first = 0;
    int second = 0;
    int firstBalance = 0;
    int secondBalance = 0;
    for (int value : values) {
      // Match live candidates before filling vacancies, or the two slots can duplicate.
      if (firstBalance > 0 && value == first) {
        firstBalance++;
      } else if (secondBalance > 0 && value == second) {
        secondBalance++;
      } else if (firstBalance == 0) {
        first = value;
        firstBalance = 1;
      } else if (secondBalance == 0) {
        second = value;
        secondBalance = 1;
      } else {
        firstBalance--;
        secondBalance--;
      }
    }
    int firstCopies = 0;
    int secondCopies = 0;
    for (int value : values) {
      if (firstBalance > 0 && value == first) firstCopies++;
      else if (secondBalance > 0 && value == second) secondCopies++;
    }
    List<Integer> result = new ArrayList<>(2);
    if (firstBalance > 0 && firstCopies > values.length / 3) result.add(first);
    if (secondBalance > 0 && secondCopies > values.length / 3) result.add(second);
    result.sort(Integer::compare);
    return result;
  }
}
```

[Compiled source](../04-arrays/src/main/java/atlas/arrays/ThirdMajorities.java) | [Two-candidate pattern](../patterns/misra-gries-two-candidates.md) | [Frequency Counting](../patterns/frequency-counting.md) | [Source note](../04-arrays/notes/11-majority-element.md) | [Easy strict-majority practice](majority-element.md) | [Repository root](../README.md)

## Sources

- https://leetcode.com/problems/majority-element-ii/description/
- https://www.cs.utexas.edu/~misra/Notes.dir/HeavyHitters.pdf
- https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashMap.html
