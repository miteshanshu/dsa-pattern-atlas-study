# Two required A copies survive one surplus removal

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Read the target before the range

Source is AAABBC, indexed 0 through 5. Target is AABC. need(A)=2, need(B)=1 and need(C)=1. The validity-counter method starts with required 3 and formed 0. All offsets in this ASCII example are equal in code-point and UTF-16 coordinates.

At right 0, A becomes 1 and formed stays 0. At right 1, A becomes 2 and formed becomes 1. At right 2, A becomes 3 but formed remains 1. At right 3, B becomes 1 and formed becomes 2. At right 4, B becomes 2 but formed stays 2. At right 5, C becomes 1 and formed becomes 3. This is the first covering end.

## Record, then remove

The first valid candidate is [0,6), AAABBC, length 6. Record it before removing anything. The outgoing A has old count 3, greater than its requirement 2. Decrementing leaves 2, so formed stays 3 and the range remains valid.

The next candidate is [1,6), AABBC, length 5. Record it. The outgoing A now has old count 2, exactly its requirement. Removing it leaves 1 and decreases formed to 2. The retained [2,6), ABBC, is invalid. Shrinking stops. Removing more tokens cannot create the missing second A.

The shortest answer is [1,6). It contains two B copies even though only one is needed, because those B copies lie between necessary A and C boundaries. The goal is a contiguous source range, not selecting individual required tokens.

## The exact demo output

This was produced by [MinimumCoverDemo](../src/main/java/atlas/window/MinimumCoverDemo.java) using the checked core, not typed as a guessed trace.

```text
source=AAABBC target=AABC answer=Optional[Range[startCodePoint=1, endCodePoint=6, startUtf16=1, endUtf16=6]]
Candidate[rightExclusive=6, left=0, satisfiedTypes=3, requiredTypes=3, range=Range[startCodePoint=0, endCodePoint=6, startUtf16=0, endUtf16=6], improvesBest=true]
Candidate[rightExclusive=6, left=1, satisfiedTypes=3, requiredTypes=3, range=Range[startCodePoint=1, endCodePoint=6, startUtf16=1, endUtf16=6], improvesBest=true]
noMatch=Optional.empty
emptyTarget=Optional[Range[startCodePoint=0, endCodePoint=0, startUtf16=0, endUtf16=0]]
codePoints=Optional[Range[startCodePoint=0, endCodePoint=2, startUtf16=0, endUtf16=3]]
```

The no-match case is distinct from an empty target result. The final Unicode example shows an earliest two-code-point cover whose UTF-16 width is three. See the [unit contract](../patterns/cover-units-and-ownership.md) before slicing source strings.

## Compare the two counters

At the first cover, deficits are A=-1, B=-1, C=0 and missing 0. Removing the first A changes its deficit to 0, so missing stays 0. Removing the second A changes its deficit to 1, so missing becomes 1. formed moved from 3 to 2 only on that second removal. They describe the same loss of coverage, not the same scalar quantity.

A trace cap of one keeps only the first candidate event. The search still reaches the better second candidate. Trace is a bounded diagnostic prefix, not the list of all best candidates. Empty-target trace is empty by convention.

## Check the common wrong versions

Counting every added A as another satisfied type would reach three before B or C, falsely claiming coverage. Counting only distinct target presence would accept ABBC and lose the second A. Recording after removing the necessary A would miss [1,6). Shrinking once with if would keep length 6 and miss length 5.

For revision, trace source ABXAB and target AB. There are equal length-two covers at starts 0 and 3. Strict improvement keeps the earliest. Then trace a target with an absent type and explain why no candidate is recorded.

## Visual explanation

![Diagram: Two required A copies survive one surplus removal](../diagrams/cover-threshold-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[AAABBC target AABC] --> B[At end six counts A3 B2 C1]
 B --> C[Record start zero length six]
 C --> D[Remove surplus A to count two]
 D --> E[Record start one length five]
 E --> F[Remove necessary A to count one]
 F --> G[Formed drops from three to two]
 G --> H[Stop with best range one to six]
```

</details>

[Diagram source](../diagrams/cover-threshold-ledger.mmd) | [Sliding Window](../README.md) | [Repository root](../../README.md)
