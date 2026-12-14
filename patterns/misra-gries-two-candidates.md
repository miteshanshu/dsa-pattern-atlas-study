# Two-Candidate Misra-Gries Cancellation

## Central idea

A strict majority needs one possible survivor. A value occurring more than n/3 can share the answer with one other value, so keep two possible survivors. When a third distinct value meets two occupied distinct candidate slots, remove one occurrence of each conceptually. A genuine more-than-n/3 value cannot lose its qualification through removal of a distinct triple.

The output is not the two largest balances. Residual balances are not original frequencies. Recount every final live candidate in the original input, compare with the original threshold, and return only the ones that actually qualify.

## Recognition and preconditions

Use this fixed two-candidate variant when the request is all values occurring strictly more than floor(n/3) times and constant auxiliary space is useful. At most two values can qualify. If three different values each appeared more than n/3 times, their total occurrences would exceed n.

The tested helper accepts arbitrary int values, rejects null and does not mutate the input. Empty input returns a fresh empty mutable list as an explicit extension beyond official 229. Results contain each qualifying value once, in ascending order. That deterministic order is a course helper choice; it does not rely on candidate encounter order or HashMap iteration.

A replay of original input is needed to verify candidates. A fixed int array provides it. This guide does not claim arbitrary-k updates take constant time or supply a one-shot approximate-streaming solution. Its state bound is for exactly two candidates.

## Template implementation

```java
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
```

Keep the owning class imports and all live guards. The full class in the practice also includes repeated rescanning and exact frequency alternatives.

## Invariant and proof

The processed prefix can be partitioned into removed triples of three distinct values and residual copies of at most two distinct live candidate values. A slot is live exactly when its balance is positive. A zero-balance slot's old stored value is irrelevant.

Matching a live candidate adds one residual copy of that value. If neither live value matches and a slot is empty, placing the new value there preserves distinctness. If both slots are occupied and neither matches, the new value and the two live candidate values are pairwise distinct. Decrementing both balances removes one such triple. These cases preserve the partition.

Suppose a value originally occurs more than n/3 times. Removing one distinct triple removes at most one of its copies. If its old count is c and old length is m, c > m/3 implies c-1 > (m-3)/3 when one of its copies is removed. If it is not removed, its position is even safer. Thus a genuine qualifier cannot disappear from the final residual. It must occupy one of the remaining live slots.

Survival is still only a necessary condition. `[1,2,3,4]` can leave a residual candidate even though each original value appears only once and the strict threshold is one. Recount original occurrences independently and accept only counts greater than original n/3. The proof guarantees no real answer was omitted from those candidates; the recount excludes false survivors.

## Detailed dry run

Take `[1,2,3,1,2,1,2]`. One fills the first slot and two fills the second, both at balance one. Three matches neither, so it cancels with one copy from each slot. Both balances become zero.

The next one starts a slot. The next two starts the other. The last one and two each match their live slot, leaving two residual copies of each. Those balances are not original counts: each value occurred three times in the original seven positions.

Fresh verification counts three ones and three twos. Original floor(7/3) is two, so both qualify. The ascending helper result is `[1,2]`. The discarded third value has one original copy and does not qualify.

![Diagram: majority triples](diagrams/majority-triples.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read [1, 2, 3]: two slots then one unequal triple"] --> B["Both residual balances become zero"]
 B --> C["Continue [1, 2, 1, 2]"]
 C --> D["Live candidates 1 and 2, balances two each"]
 D --> E["Original input [1, 2, 3, 1, 2, 1, 2]"]
 E --> F["Fresh counts: 1 has three, 2 has three"]
 F --> G["Both 3 > original 7 / 3, return [1, 2]"]
```

</details>

[Editable diagram source](diagrams/majority-triples.mmd).

## Why live matches precede vacancies

Suppose slot one is empty and slot two is live with value two. The next value is two. It must increase slot two, not occupy slot one. Otherwise both live slots would hold two, and the next supposedly distinct triple would include two equal candidate values. The cancellation proof would no longer apply.

The template checks first live match, then second live match, then first vacancy, then second vacancy. Only the final else removes a triple. It never treats a stale value in a zero-balance slot as a live match. This makes the distinctness invariant explicit rather than relying on an accidental initialization value.

During verification, live slots are distinct. An else-if prevents one occurrence being counted for two candidates. Separate fresh counters are necessary: residual balance has forgotten cancelled copies. Zero-balance slots are not verified as if their stale stored values were actual survivors.

![Diagram: majority slots](diagrams/majority-slots.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Live slot 2 holds value 2; slot 1 is empty"] --> B["Next item is 2"]
 B --> C["Correct: match live slot 2 before testing vacancies"]
 C --> D["Increment balance 2; leave slot 1 empty"]
 D --> E["Counterexample: filling empty slot 1 first would copy 2 there"]
 E --> F["Both live slots would hold 2; distinctness proof fails"]
```

</details>

[Editable diagram source](diagrams/majority-slots.mmd).

## Complexity and storage model

Each of n positions performs a bounded number of comparisons and scalar updates. A second pass recounts at most two candidates with bounded work per position. Total time is O(n). Candidate values, balances and fresh counters occupy O(1) auxiliary words.

At most two values are returned, so the output list has O(1) size for this fixed threshold. Sorting those at most two values adds only bounded work. Integer.compare avoids subtraction overflow when signed extrema are present. The helper allocates fresh mutable result containers each call and does not reuse a shared empty list.

Each balance and verification count is bounded by input length, which is int-valued for a Java array. The comparison uses copies > values.length/3, not 3*copies > length. Multiplication is unnecessary and could overflow for much larger valid array lengths.

## Variants

[Boyer-Moore voting](boyer-moore-voting.md) is the one-candidate, unequal-pair case for strict n/2 majority. The general Misra-Gries idea keeps up to k-1 candidates and removes k distinct occurrences for a more-than-n/k threshold. Its data structure and update cost depend on k; this fixed two-slot Java does not establish a general constant-time implementation.

Exact [Frequency Counting](frequency-counting.md) retains a counter for every distinct value. It is easier to extend to arbitrary frequency outputs but costs O(d) storage. A copied sort can group equal runs with a different time/storage model. A set cannot recover the required counts.

## Failure cases and alternatives

One candidate misses cases such as `[1,2]`, where both values exceed floor(2/3). Returning both candidates without recounting accepts false survivors. Checking >= accepts values with exactly one-third frequency, such as each value in `[1,1,2,2,3,3]`.

Filling vacancies before live matches can duplicate candidates. Checking stale values without live guards can revive an inactive slot incorrectly. Reusing balances as counts rejects real qualifiers whose copies were cancelled. Using the residual length as the threshold accepts values that do not qualify in the original input.

If the task asks for the top two most frequent values regardless of threshold, this algorithm is not enough. It also does not supply exact counts for every value or a tie-breaking mode rule. Pick the output contract before selecting the candidate bound.

## Practice and revision

[Majority Element II, Medium 229](../problem-sets/majority-element-ii.md) supplies the exact n/3 request. Start with rescanning and a map, then remove their storage with the distinct-triple proof. [Majority Element, Easy 169](../problem-sets/majority-element.md) isolates the simpler one-candidate relation.

For revision, name the three distinct values in every decrement event. Explain why two live candidates cannot coincide. Show a surviving false candidate and recount it. Then state why the real qualifying set is a subset of the candidate set, not necessarily equal to it before verification.

**Why no third candidate slot?** Three distinct candidates trigger a cancellable triple; no more than two original values can exceed n/3.

**Why not compare balance with n/3?** Balance counts only residual copies. Verification must count cancelled copies too.

**Can empty input return a shared immutable list?** Our helper promises a fresh mutable result, so every path returns a new ArrayList, including empty input.

[Complete Java source](../04-arrays/src/main/java/atlas/arrays/ThirdMajorities.java) | [Source note](../04-arrays/notes/11-majority-element.md) | [Comparison](../comparisons/majority-frequency-vs-voting.md) | [Recognition guide](../PATTERN-RECOGNITION.md) | [Repository root](../README.md)

## Sources

- https://www.cs.utexas.edu/~misra/Notes.dir/HeavyHitters.pdf
- https://leetcode.com/problems/majority-element-ii/description/
