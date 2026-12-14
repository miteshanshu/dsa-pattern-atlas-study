# Choosing an Exact Substring Search

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Same answer, different retained information

All four methods seek the first exact contiguous occurrence. Their results agree under the same UTF-16, null and empty-pattern contract. The choice concerns repeated comparison work, memory and worst-case guarantees, not whether the pattern is sorted or whether letters repeat.

For nonempty patterns with m<=n, the costs are:

- Direct comparison retains the current candidate and pattern offset. Worst-case time is O((n-m+1)m), auxiliary space O(1).
- KMP retains the pattern's proper-border table and matched length. Worst-case time is O(n+m), auxiliary space O(m).
- Joined Z retains an equal-prefix box, joined units and Z array. Worst-case time is O(n+m), auxiliary space O(n+m).
- Verified Rabin-Karp retains two hashes and the outgoing power. Worst-case time is O(nm), auxiliary space O(1).

For the hash method the more informative bound is O(n+m+cm), where c is the number of hash candidates actually checked. A large fixed modulus does not turn that into a deterministic linear bound. Empty and longer patterns return before preprocessing in these search methods.

![Diagram: Choosing an Exact Substring Search](../05-strings/diagrams/substring-choice-decision.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[First ask whether a linear worst case is required] --> B[Use KMP for linear time and pattern sized memory]
 B --> C[Use Z if prefix agreement at every position is useful]
 C --> D[Without that bound direct comparison is the simplest baseline]
 D --> E[Verified rolling hash is another low allocation option]
 E --> F[Hash verification can still cost quadratic time]

```

</details>

[Editable source](../05-strings/diagrams/substring-choice-decision.mmd).

## Choose from the task

For one short input, the direct method is the smallest implementation to explain and audit. The adversarial all-a text and nearly all-a pattern ending in b shows why it can be slow. For a deterministic linear bound and O(m) memory, KMP is the most direct fit among these implementations. For a task that already asks how much the prefix agrees at every position, Z exposes exactly that table. For a workflow already using rolling hashes or very low allocation overhead, verified Rabin-Karp is a useful alternative if the worst-case cost is acceptable.

KMP does not copy text. Joined Z allocates two arrays proportional to n+m and requires an out-of-alphabet separator. This implementation uses integer minus one, rather than pretending `#` cannot occur in arbitrary char input. Rabin-Karp's rolling state is constant, but verification can revisit many pattern units.

## Different problems that look similar

Anagram search checks equal frequency, not order. `ab` and `ba` have the same counts but only one matches text `ab` exactly. Longest-substring windows optimize a boundary condition, whereas exact matching compares a fixed ordered pattern. Subsequence matching permits gaps. Approximate search permits edits. A multi-pattern problem needs another design rather than rerunning a single-pattern method and calling it a multi-pattern algorithm.

Preprocessing a reusable KMP pattern is a natural extension, but these stateless methods rebuild per call. Streaming KMP can carry matched length across input chunks; joined Z needs the stored sequence in this form. Neither code-point matching nor normalized-equivalence matching follows automatically from using Java String.

## What to check during review

Ask where repeated work was removed and what information makes a skip safe. For KMP, prove a surviving alignment must be a border. For Z, cap reused information at the box boundary. For hashes, show why the outgoing polynomial term has exponent m-1 and where actual units are compared. An answer can be exact without having a linear worst-case runtime.

Use the [four mapped guides](../05-strings/notes/12-substring-search.md), [step-by-step trace](../worked-examples/substring-border-and-hash-trace.md) and [difficulty-organized practice](../problem-sets/substring-search-practice.md). These documented implementations and tests are independent of later advanced-string source rows, which remain unfinished.
