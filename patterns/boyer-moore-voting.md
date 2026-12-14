# Boyer-Moore Voting Algorithm

## Central idea

Keep the possible strict majority, not its full frequency. Unequal values can cancel in pairs without destroying a genuine majority's lead. A candidate and a nonnegative balance represent the unpaired residue. When that residue is empty, the next value starts a new candidate.

This is a sufficient-candidate summary, not an exact histogram. A final candidate can exist even when no strict majority exists. The general tested method therefore counts the candidate in the original input before returning it. It returns OptionalInt rather than reserving a legal int as a sentinel.

## Recognition and preconditions

Look for a request to find a value occurring strictly more than half the positions, especially when the input is read-only and auxiliary space must be constant. Equality comparisons are enough for cancellation. Values do not need to be sorted, positive, small or close together.

Existence is a separate condition. Official 169 guarantees a majority. The general helper does not assume one. It accepts any int array, rejects null, returns empty for an empty input and leaves all positions unchanged. It needs replayable input for verification when a nonzero residual remains. An array supplies that replay; a one-shot stream may not.

Do not recognize this pattern from the word frequency alone. A mode may occupy less than half the input and need not survive pair cancellation. An exact histogram needs more information than one candidate. For more than n/3, use the separately proved two-candidate extension, not this one-candidate template with a different divisor.

## Template implementation

```java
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
```

The complete compiled owning class is linked below. Keep null handling, zero-balance semantics and the second pass when copying the template into a context without a majority promise.

## Invariant and proof

After a processed prefix, its occurrences can be partitioned into unequal-value pairs and balance copies of a single live candidate. At zero balance there are no residual copies, so the stored candidate value has no active meaning.

Initially the prefix is empty. A value read at zero balance begins one residual copy. A matching value adds a copy. A mismatch pairs the new occurrence with one residual candidate and removes both conceptually. These are exactly the three template branches, so the partition remains valid.

Removing an unequal pair cannot destroy an existing strict majority. It removes at most one majority copy and reduces total length by two. If a majority exists, it must occupy the nonempty final residue and equal the surviving candidate. Every different value can appear at most once per removed pair and never in the candidate-only residue, so it cannot exceed half the original positions.

The converse is false. `[1,2,3]` can reduce to the single candidate three even though no original value qualifies. Verification recounts original copies and checks against original n/2. It does not compare residual balance with a threshold. If balance is zero, all occurrences belong to unequal pairs, which directly excludes a strict majority.

## Detailed dry run

Read `[2,2,1,1,1,2,2]`. Candidate two accumulates balance two. The next two ones cancel those two copies, leaving zero. The fifth value one starts a new candidate. The sixth two cancels it. The final two becomes candidate with balance one.

At this point the candidate theorem says only two could be a strict majority. Recounting the original seven positions finds four twos. Four is greater than floor(7/2), so the helper returns two. The final balance one and actual count four describe different things.

On `[1,1,2,3,4]`, two cancels one copy of one, three cancels the other, and four becomes the final candidate. Its original count is only one. Even the unique mode one has only two copies, not a majority. The helper returns empty rather than the candidate or the mode.

![Diagram: majority verification](diagrams/majority-verification.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["[1, 2, 3]"] --> B["Cancel 1 with 2"]
 B --> C["Survivor 3 has residual balance one"]
 C --> D["Original count of 3 is one"]
 D --> E["1 is not greater than original 3 / 2"]
 E --> F["Return no majority, not 3"]
```

</details>

[Editable diagram source](diagrams/majority-verification.mmd).

## Complexity and storage model

The first pass consumes n input positions. A nonempty residual triggers at most n more comparisons. Total time is O(n), and auxiliary state is a fixed number of int values plus the bounded return object. No copied array, set or map is allocated by voting.

This word-space bound relies on Java array length fitting int. Balance and copies cannot exceed the number of input positions. The threshold expression copies > values.length/2 avoids multiplication overflow. A generic unbounded stream would need its own numeric model and could lack a verification replay.

The zero-residual case needs one pass. A promised-majority judge-only version can also return the candidate without recounting, but the complete general helper intentionally keeps existence checking. That extra pass changes neither linear time nor constant auxiliary space.

## Variants

The two-candidate [n/3 extension](misra-gries-two-candidates.md) cancels three distinct occurrences and verifies at most two survivors. General Misra-Gries summaries use k-1 candidates for a more-than-n/k threshold, with different implementation costs for maintaining those candidates. This guide supplies no arbitrary-k Java implementation or constant-time update claim for arbitrary k.

A second-pass frequency check can be separated from candidate generation in a system that already promises existence. Keep the two contracts distinct in the API and in the explanation. A return type that cannot represent absence is not evidence that absence is impossible.

## Failure cases and alternatives

Pair cancellation is not a general mode detector. It also does not return all frequencies, all repeated values, or every value above an arbitrary threshold. Use [Frequency Counting](frequency-counting.md) for exact counts. Use a [frequency array](frequency-array.md) only when a small dense domain is actually known. A [HashSet](hash-set-membership.md) loses the multiplicity required here.

Do not decrement the candidate value itself, reset on every mismatch, keep a negative balance or use an element value as an inactive marker. Reset only when balance is zero. At that point the next item is adopted and counted once. Do not both adopt it and run a second independent branch that counts it again.

Verification must use the original array and original length. Inspecting only the residual copies would turn the candidate theorem into the false converse. Using greater-than-or-equal accepts exact-half ties. Returning an arbitrary sentinel loses a legitimate input value.

## Practice and revision

[Majority Element](../problem-sets/majority-element.md), official Easy 169, provides the strict-majority promise and asks for linear time and constant space. [Majority Element II](../problem-sets/majority-element-ii.md), official Medium 229, changes the threshold and candidate count. Each has independent original explanations and tested local Java. There is no online accepted-submission claim.

Explain the processed-prefix partition without calling balance a frequency. Then show a real majority surviving cancellation and a false candidate that fails verification. Finally state which promise would let a minimal implementation omit the recount and which input property makes verification possible.

**Why exactly one candidate?** At most one value can exceed half. Unequal-pair cancellation preserves any such value.

**Does a positive balance certify a majority?** No. `[1,2,3]` leaves one candidate copy but no original majority.

**Can zero be the candidate?** Yes. Inactivity is encoded by balance zero, not candidate zero.

[Complete Java class](../04-arrays/src/main/java/atlas/arrays/MajorityVotes.java) | [Majority source note](../04-arrays/notes/11-majority-element.md) | [Frequency vs voting](../comparisons/majority-frequency-vs-voting.md) | [Recognition guide](../PATTERN-RECOGNITION.md) | [Repository root](../README.md)

## Sources

- https://www.cs.utexas.edu/~moore/best-ideas/mjrty/
- https://www.cs.utexas.edu/~misra/Notes.dir/HeavyHitters.pdf
- https://www.cs.rug.nl/~wim/pub/whh348.pdf
- https://learning.tlapl.us/specs/Majority/
- https://leetcode.com/problems/majority-element/description/
