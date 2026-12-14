# Duplicate Numbers

A duplicate question starts with the output, not with a favourite loop. Do I need to know whether a repeat exists, return one repeated value, or list every repeated value? Does the input contain arbitrary integers or a small known domain? Those choices decide which of the source's three techniques can be proved correct.

This is original atlas row 04.10 on page 4. Its mapped techniques are Frequency Array, HashSet and Floyd's Cycle Detection (when constraints permit). The qualification matters. A random array is not automatically a safe index-successor graph. [Missing Numbers](09-missing-numbers.md) and [Remove Duplicates](08-remove-duplicates.md) remain separate rows with different outputs.

## Prerequisites and contracts

Read [array traversal](01-array-traversal.md) for processed-prefix reasoning, [space analysis](../../02-time-and-space-complexity/notes/14-space-complexity.md) for storage accounting and [HashSet membership](../../patterns/hash-set-membership.md) for remembering seen values. A duplicate value appears at two distinct positions. Equal values are not the same thing as equal positions.

The general methods here return a boolean. Pair comparison and HashSet accept every int, including signed extrema. Empty input has no duplicate. Null is rejected. They read without changing the caller's array. A separate frequency method requires an explicitly supplied domain [0,domainSize). It validates the entire array before allocating counts or returning an answer. A negative domain or an out-of-domain value is rejected, even if an earlier pair already repeats.

The separate cycle method accepts length n+1 with n at least one and every value in 1..n. It validates this shape before indirect indexing. It returns the reachable cycle entry, which is a repeated value. If exactly one distinct value repeats, it is that value. If several values repeat, it returns one repeated value, not necessarily the smallest or the first repeated during a left-to-right scan. It does not claim to validate uniqueness with constant memory.

The official [Contains Duplicate](../../problem-sets/contains-duplicate-membership.md) exercise asks for a boolean on a broad signed range. The official [Find the Duplicate Number](../../problem-sets/find-the-duplicate-number.md) exercise supplies the narrower graph domain, exactly one distinct repeated value, read-only input and constant auxiliary space. Those pages are prepared separately; a baseline that computes the answer but violates a required resource bound is labelled as such.

![Diagram: 10 duplicate numbers](../diagrams/10-duplicate-numbers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Any-repeat boolean, broad signed values"] --> B["Pair scan or HashSet membership"]
 B --> C["Small checked domain 0 through D-1 instead?"]
 C --> D["Frequency Array can use direct value indices"]
 D --> E["Different contract: length n+1, values 1 through n"]
 E --> F["Floyd follows valid successors from index zero"]
 F --> G["Return reachable entry, not first collision"]
```

</details>

[Editable diagram source](../diagrams/10-duplicate-numbers.mmd).

## Start with pair comparison

For each second position, compare it with every earlier first position. A match proves two distinct positions contain the same value, so return true. If every such comparison fails, return false. Each unordered pair is tested exactly once, so no possible equal pair was omitted.

For [4,2,4,1], second 1 compares 2 with the earlier 4. They differ. Second 2 then compares 4 with the original first 4, finds equality and returns true. Looking only at adjacent positions would miss this repeat.

The best case is constant work when the first pair matches. With no match, length m requires m(m-1)/2 comparisons, or O(m squared) time. The method keeps two indices and uses O(1) own auxiliary space. It does not sort or mutate the array. A copied-sort oracle in tests is independent evidence, not the implementation's storage cost.

## Frequency Array: exchange domain width for direct addressing

If all values are integers in a manageable domain [0,D), allocate D counters. The counter at value v represents occurrences of v in the processed input prefix. Start at zero. On each input value, increment its counter. A count reaching two proves a duplicate. If the loop ends with no count reaching two, every value appears at most once.

This is a count per value, not a count per input position. On [4,2,4,1] with D=5, the first 4 changes counts[4] from zero to one. The 2 changes counts[2] to one. The next 4 changes counts[4] to two and returns true. No relationship between the current input position and its value is required beyond the domain check.

The checked implementation first scans all m values for domain validity. This is necessary for its explicit rejection contract. [1,1,5] with D=5 is invalid, not an early true. Returning after the second 1 before reading the 5 would violate the method's promise.

For m at least two, counts allocation and zero-initialization cost O(D), followed by at most O(m) counting. Including validation, time is O(m+D) and auxiliary storage O(D). A repeat near the front does not erase the validation or allocation work. For zero or one accepted value, the implementation returns before allocating counts. A domain of width zero is valid only for empty input.

Do not allocate by the maximum value without checking range and overflow. A negative value cannot be used directly as an index. A huge sparse domain can exhaust memory even for a tiny input. A signed-offset design would need a safe width calculation and a separate checked contract; it is not silently provided here. The boolean method returns when a counter reaches two, so its used counters never grow large enough to overflow.

![Diagram: 10 duplicate frequency](../diagrams/10-duplicate-frequency.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["4, 2, 4, 1; domain 0 through 4"] --> B["Validate every value before counting"]
 B --> C["First 4: counts at 4 becomes 1"]
 C --> D["2: counts at 2 becomes 1"]
 D --> E["Next 4: counts at 4 becomes 2"]
 E --> F["true: two distinct positions contain 4"]
```

</details>

[Editable diagram source](../diagrams/10-duplicate-frequency.mmd).

## HashSet: remember membership instead of multiplicity

A set remembers which values appeared, without reserving a slot for every possible value. Before each visit, seen equals the distinct membership of the processed prefix. HashSet.add returns true if insertion was new and false if an equal member already exists. A failed insertion therefore proves the current value has an earlier occurrence.

On [4,2,4,1], insert 4, then 2. Inserting 4 again fails, and the boolean answer is true. The stored set need not keep two copies of 4 because the output asks only whether a repeat exists. If the question needed exact counts, membership alone would not be enough.

The result does not depend on set iteration order. The implementation never iterates the set. Oracle's HashSet contract gives no order guarantee. A set displayed as {4,2} in a trace is a membership summary, not a promised traversal order.

Under suitable hash dispersion, m insertions take expected O(m) time. A favourable early repeat can stop after a constant number of visits. With d distinct values consumed before stopping, membership storage is O(d), bounded by O(m). The Java representation also includes boxed Integer values and table entries. Calling the input read-only does not make the set disappear from auxiliary space. Do not state unconditional worst-case constant time for every hash operation.

## Floyd: first build a valid successor function

For a length n+1 array with every value in 1..n, define f(i)=values[i]. Every next value is a legal array index. Starting at x0=0, repeatedly follow this function. The state space is finite, so a state repeats. The walk consists of a nonempty tail followed by a cycle. The tail is nonempty because no input value is zero, so no edge can return to node zero.

A duplicate value gives two distinct indices with the same successor. The reachable cycle entry has exactly the witness needed: its tail predecessor and its cycle predecessor are different indices whose stored value is that entry. Therefore the entry is repeated in the array. If the official contract says there is only one distinct repeated value, this entry must be the requested number.

The first collision of fast and slow pointers need not be that entry. Detecting a cycle is only phase one. Resetting one pointer and finding the entry is essential.

## Two phases, with one consistent origin

Set slow and fast to index zero. Use a do-while loop so they move before testing equality. Slow follows one successor; fast follows two. After t positive rounds, slow is xt and fast is x2t. Once both are in the cycle, equality occurs when their step difference t is a multiple of the cycle length. A suitable positive multiple occurs within O(tail+cycle) rounds.

Let the tail length be mu and the cycle length lambda. At a phase-one meeting after t rounds, t is divisible by lambda. Reset a new fromStart pointer to x0=0, leaving slow at xt. Move both one successor per round. After j rounds they are xj and x(t+j). At j=mu both reach the entry because their cycle offsets differ by a whole number of laps. They cannot meet earlier: fromStart is still in the nonrepeating tail while slow is in the cycle.

This proof depends on the same origin in both phases. An implementation starting from values[0] must reset to that origin, with its own consistent indexing. Mixing a zero-start first phase with a values[0] reset changes the argument and can fail. The complete class here uses zero in both phases.

## A collision that is not the answer

For values [1,3,4,2,2], the successor walk is 0,1,3,2,4,2,4 and so on. The entry is 2, with incoming edges from indices 3 and 4. Those positions both contain 2.

After round one, slow is 1 and fast is 3. After round two, slow is 3 and fast is 4. After round three, slow is 2 and fast is 4. After round four, both are 4. Returning this first collision would return the wrong number.

Reset fromStart to zero. The next pairs are 1 and 2, then 3 and 4, then 2 and 2. The phase-two meeting returns 2. In [3,3,3,3,3], the entry is 3 even though the same repeated value occurs more than twice. The proof does not require exactly two occurrences.

![Diagram: 10 duplicate cycle](../diagrams/10-duplicate-cycle.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["values = 1, 3, 4, 2, 2"] --> B["Index walk from 0: 0, 1, 3, 2, 4, 2..."]
 B --> C["Tail: 0, 1, 3; cycle: 2, 4"]
 C --> D["First phase meets at 4, not the answer"]
 D --> E["Reset one index to 0; both move one step"]
 E --> F["Pairs: 1 and 2; then 3 and 4; then 2 and 2"]
 F --> G["Entry 2: values at indices 3 and 4 both equal 2"]
```

</details>

[Editable diagram source](../diagrams/10-duplicate-cycle.mmd).

## Costs and validation limits

Range validation reads all m values once before any indirect jump. Both Floyd phases take O(m) successor steps and keep only a fixed number of indices. Total checked time is O(m), including its best case because the validation pass always runs. Own auxiliary storage is O(1). No input write, copied array, set or recursion is used.

This range validation does not prove there is exactly one distinct repeated value. That stronger uniqueness promise belongs to the official input. The helper's wider, explicit contract returns a reachable repeated value even when several exist. Tests check that returned value's multiplicity rather than imposing an invented smallest-value rule.

A zero value destroys the no-incoming-zero argument. [0,1] has no duplicate but a naive zero-start walk immediately self-loops at zero. Negative or out-of-range values can also make indirect indexing invalid. Reject the full invalid domain before following any edge. A general signed array belongs to pair comparison or HashSet, not to this Floyd helper.

![Diagram: 10 duplicate zero guard](../diagrams/10-duplicate-zero-guard.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["0, 1: both values are distinct"] --> B["Naive successor walk from 0 stays at 0"]
 B --> C["A cycle alone does not prove duplicate zero"]
 C --> D["Required 1 through n domain excludes zero"]
 D --> E["Validate all values before indirect reads"]
```

</details>

[Editable diagram source](../diagrams/10-duplicate-zero-guard.mmd).

## Pattern choice and failed shortcuts

A small dense domain makes a frequency array simple. A broad or signed domain with allowed memory makes a set natural. A read-only n+1/1..n graph with a guaranteed repeated value makes Floyd useful. The decision is about information and constraints, not about which method has the cleverest name.

Sorting in place violates a no-mutation rule. Sorting a copy uses extra storage. A HashSet baseline also violates the official constant-space requirement of problem 287. Sum and XOR tricks from missing-number work do not automatically survive an arbitrary repeat count: [3,3,3,3,3] is valid for 287, but it is not the expected permutation plus exactly one extra copy.

Slow-fast pointers here mean different speeds through a successor function. They are not the sorted deduplication read/write pointers from the previous row. Neither pointer is an output destination. A linked-list cycle problem compares node identities; this array representation uses integer indices as identities.

## Complete Java implementations

The following complete classes are compiled independently of this note. General existence and the constrained graph remain separate contracts. The graph pair baseline keeps constant own storage and read-only input, but its quadratic worst-case time does not meet the linear-time follow-up.

```java
package atlas.arrays;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/** Read-only duplicate existence checks. Null is rejected; empty input has no duplicate. */
public final class DuplicateDetection {
  private DuplicateDetection() {}

  /** Compares each unordered pair, without sorting or changing the input. */
  public static boolean byPairs(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int second = 1; second < values.length; second++) {
      for (int first = 0; first < second; first++) {
        if (values[first] == values[second]) return true;
      }
    }
    return false;
  }

  /** Hash dispersion governs the expected operation cost. Every int value is accepted. */
  public static boolean bySet(int[] values) {
    Objects.requireNonNull(values, "values");
    Set<Integer> seen = new HashSet<>();
    for (int value : values) {
      if (!seen.add(value)) return true;
    }
    return false;
  }

  /**
   * Uses an explicit dense domain [0, domainSize). Validates the entire input before allocating
   * counts or returning a duplicate. A huge domain can exhaust memory; it is not a suitable
   * replacement for a set on sparse or signed integer values.
   */
  public static boolean byFrequency(int[] values, int domainSize) {
    Objects.requireNonNull(values, "values");
    if (domainSize < 0) throw new IllegalArgumentException("negative domain size");
    for (int value : values) {
      if (value < 0 || value >= domainSize) {
        throw new IllegalArgumentException("value outside dense domain");
      }
    }
    if (values.length < 2) return false;
    int[] counts = new int[domainSize];
    for (int value : values) {
      counts[value]++;
      if (counts[value] == 2) return true;
    }
    return false;
  }
}
```

```java
package atlas.arrays;

import java.util.Objects;

/**
 * A constrained index-successor graph, not a general integer-array duplicate check. Length is n+1,
 * n >= 1; every value must be in 1..n. Input is never changed.
 */
public final class CycleDuplicate {
  private CycleDuplicate() {}

  /**
   * Returns the repeated value at the cycle entry reachable from index zero. If exactly one value
   * repeats, this is that value. If several values repeat, this returns one of them, not
   * necessarily the smallest or earliest repeated. All shape/range checks run before following any
   * indirect index.
   */
  public static int findRepeated(int[] values) {
    checkShape(values);
    int slow = 0;
    int fast = 0;
    do {
      slow = values[slow];
      fast = values[values[fast]];
    } while (slow != fast);

    int fromStart = 0;
    while (fromStart != slow) {
      fromStart = values[fromStart];
      slow = values[slow];
    }
    return fromStart;
  }

  /** Read-only pair baseline; quadratic time, constant own storage. */
  public static int byPairs(int[] values) {
    checkShape(values);
    for (int second = 1; second < values.length; second++) {
      for (int first = 0; first < second; first++) {
        if (values[first] == values[second]) return values[second];
      }
    }
    throw new AssertionError("validated pigeonhole domain must repeat");
  }

  private static void checkShape(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 2) throw new IllegalArgumentException("length must be at least two");
    int n = values.length - 1;
    for (int value : values) {
      if (value < 1 || value > n) {
        throw new IllegalArgumentException("value must be in 1..n");
      }
    }
  }
}
```

## Tests, practice and revision

The independent Java tests compare general existence methods with a copied-sort oracle over 87,381 short dense arrays and 2,500 seeded full-int arrays. They include separated repeats, no repeat, signed extrema, null, empty, full-domain validation before early return and the official 100,000-element limit. The Floyd tests enumerate all 296,675 small constrained graphs through n=6, verify that the returned value occurs at least twice and check that the input stays unchanged. Shuffled unique-repeat cases and a long tail/cycle at the official maximum exercise phase two separately.

The official Easy 217 and Medium 287 practices are checked against their real statements, not assigned a difficulty to fill headings. No unrelated Hard exercise is required to make this row appear broader. Ordinary-instance judge adapters are local checks, not online accepted submissions.

For an interview, first name the output and domain. Why is failed set insertion a witness? Why does direct counting cost domain width as well as input length? Why is the reachable graph entry a repeated array value? Why is the first collision insufficient? Which reset belongs to the chosen origin? What exactly does the validation pass establish, and what remains a promised precondition?

For revision, trace [4,2,4,1] with a set and five counters. Then trace both phases on [1,3,4,2,2] without jumping from the first meeting to the answer. Finally explain why [0,1] must not be passed to the constrained graph method.

## Sources and related work

The scoped source ledger records the official [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/description/) and [Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) statements, Java 17 HashSet contract, [CP-Algorithms cycle proof](https://cp-algorithms.com/others/tortoise_and_hare.html), [Texas A&M iterated-functions slides](https://people.engr.tamu.edu/andreas-klappenecker/csce411-s17/AlgProblems1.pdf) and the [array-specific functional-graph explanation](https://algorithm.tamnd.com/fast-and-slow-pointers/). Implementations, proofs, traces and tests here were independently written.

[Arrays](../README.md) | Original source coverage | [Repository root](../../README.md)
