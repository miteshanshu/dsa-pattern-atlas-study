# Find the Duplicate Number

Official [LeetCode 287](https://leetcode.com/problems/find-the-duplicate-number/), Medium, free when checked on 23 November 2026. Public and internal IDs are both 287. The ordinary-instance Java entry is int findDuplicate(int[] nums). The full statement and all three examples were read before this solution was written.

The array has n+1 integers, n is 1 through 100,000, and every value is in 1..n. Precisely one distinct value occurs two or more times; every other present value appears once. Return that repeated value without changing the array and using only constant auxiliary space. Linear runtime is a follow-up. The repeated value need not appear exactly twice. [3,3,3,3,3] is an official valid input.

## Why this is not general duplicate detection

[Duplicate Numbers](../04-arrays/notes/10-duplicate-numbers.md) separates existence, one repeated value and all repeated values. [Contains Duplicate](contains-duplicate-membership.md) accepts a broad signed domain and asks for a boolean. Here the compact positive domain is useful information. Every array value is also a legal index, and zero is not an incoming value.

A HashSet finds the answer while reading without mutation, but uses storage for seen values. A count array uses domain-sized storage. Both are helpful baselines, but neither meets the official constant-extra-space requirement. Sorting in place changes the input. Sorting a copy adds storage. These are not interchangeable implementations of the same complete resource contract.

## Hints before the solution

### Hint 1

Read an array value as the next index rather than as a number to add. Why is every indirect read legal under 1..n and length n+1?

### Hint 2

Start from index zero and keep following successors. A finite deterministic sequence must revisit a state. Why can zero not be in the cycle?

### Hint 3

The first node of the reachable cycle has one predecessor in the tail and one in the cycle. Those are different indices. What does that say about the value stored at those indices?

### Hint 4

Fast and slow pointers find a collision inside the cycle, but that collision need not be the entry. Reset one pointer to the same original start, then move both one successor at a time.

## A read-only pair baseline

Compare each position with every earlier position. The first equality returns a value appearing at two distinct indices. The official promise makes that the requested number. No input write or input-sized storage is needed. This meets the read-only and constant-space restrictions, but its quadratic worst-case time does not meet the linear-time follow-up.

The reusable class also validates length and all value ranges before comparing. For m input positions, this adds O(m) time. A duplicate immediately in the first pair does not make the complete checked baseline constant-time. Its best case is O(m) due to validation, and its worst case is O(m squared). Own auxiliary space is O(1).

## Build the graph from the contract

Define f(i)=nums[i]. States are indices 0 through n; each successor lies in 1 through n. Starting at x0=0, define the next state by the current state's array value. Every jump stays inside the array. This is a function, so revisiting a state forces the same future sequence.

The walk eventually consists of a tail followed by a cycle. Zero has no incoming edge because no value is zero, so the tail has positive length. Let entry be the first cycle state. Its predecessor at the end of the tail differs from its predecessor around the cycle. Both positions store entry. Therefore entry is a repeated array value. Since exactly one distinct value repeats, entry must be the answer.

The graph proof is stronger than merely saying the pigeonhole principle guarantees some duplicate. It connects the particular reachable entry returned by this algorithm to a repeated array value. Without that connection, finding an arbitrary cycle would not explain the answer.

## Phase one finds a positive-step collision

Initialize slow and fast to zero. Move slow one successor and fast two successors, then compare. A do-while loop prevents the shared initial position from being mistaken for a detected cycle.

After t positive rounds, slow is xt and fast is x2t. Let mu be the tail length and lambda the cycle length. Once slow is in the cycle, equality happens when the difference t is a multiple of lambda. A suitable positive multiple appears within O(mu+lambda) rounds. The first meeting lies in the cycle, but is not necessarily the entry.

## Phase two finds the entry

Leave slow at the meeting state xt and reset fromStart to x0=0. Move both one successor per round. At j rounds they occupy xj and x(t+j). The phase-one meeting tells us t is divisible by lambda. At j=mu, both cycle offsets are the entry. They cannot meet earlier because fromStart remains in the tail while slow remains in the cycle.

Both phases use the same zero origin. Another valid implementation may start from nums[0], but then its reset must match that origin. Do not combine initialization from one proof with reset from another.

## Trace both phases

For [1,3,4,2,2], the walk is 0,1,3,2,4,2,4 and so on. The tail is 0,1,3. The cycle is 2,4. Indices 3 and 4 both store 2.

The phase-one slow/fast pairs are (1,3), (3,4), (2,4), then (4,4). Returning 4 here would be wrong. Reset fromStart to zero while slow stays at 4. The phase-two pairs become (1,2), (3,4), then (2,2). Return 2.

For [3,1,3,4,2], the repeated value is 3. For [3,3,3,3,3], the entry is still 3. Multiple copies of the same value do not break the function or the entry witness.

## Complete runnable Java

The complete CycleDuplicate class below is the independently compiled source. It provides both the pair baseline and the Floyd method. It checks null, minimum length and every value range before any indirect read. No input write is performed.

The helper intentionally has a wider stated contract than the official exercise: for any valid positive index domain it returns the reachable repeated value, even when several distinct values repeat. It does not promise the smallest or earliest repeated value. The official unique-repeated-value promise selects the sole answer. The implementation does not secretly allocate a set to validate that promise while claiming constant memory.

## Time and auxiliary space

With m=n+1 positions, upfront range validation takes O(m). Floyd visits O(mu+lambda) successor states in each phase, bounded by O(m). Total checked time is O(m), including best case because validation always scans the input. A constant number of indices and scalar values gives O(1) own auxiliary space. The input array is not counted as new storage and is not changed. No recursion, copied array or visited set is hidden.

The pair baseline uses O(m squared) worst-case time and O(1) auxiliary space. HashSet and frequency alternatives can compute the same unique value but violate the official space restriction. Answer correctness and resource compliance are separate checks.

## Mistakes and counterexamples

Returning the first collision fails on [1,3,4,2,2], where it is 4 rather than 2. Testing equal zero-initialized pointers before moving would stop without doing any work. Resetting to nums[0] after starting phase one at zero changes the sequence origin and invalidates the phase-two proof.

Allowing zero also changes the problem. [0,1] contains no duplicate, yet a naive zero-start successor walk self-loops at zero. The checked helper rejects it. Negative or too-large values must be rejected before indirect reads.

A sum or XOR adjustment cannot assume the repeated value occurs only twice. [3,3,3,3,3] is explicitly valid. Nor does a scalar return claim to list every repeated value when several are allowed. That is a different output contract.

## Tested evidence

The Java tests check all three official examples, the minimum [1,1] self-loop, several copies of one repeated value, a first collision that differs from the entry, invalid shape/ranges and a 100,001-position official-maximum graph with a long tail and cycle. Seeded tests shuffle 2,500 arrays with exactly one extra copy and compare both implementations with the known repeated value.

A broader course test enumerates all 296,675 positive index graphs for n through six. It verifies that each returned value actually occurs at least twice and that input bytes are unchanged. Several-distinct-repeat inputs in that test are labelled helper extensions, not added to the official statement. Four ordinary-instance adaptations across this row's two practices passed twelve official examples locally. No online acceptance is claimed.

## Interview checks and revision

Why does the entry have two predecessors? One reaches it from the nonrepeating tail, the other closes the cycle. Why are those different indices? The tail and cycle contain disjoint states before the first repeat. Why is zero useful? No incoming zero edge forces a positive tail.

Why does phase two work? The phase-one step difference is a cycle-length multiple, so equal-speed walks synchronize at the entry. Why is the first collision not enough? It need only be somewhere on the cycle. Does validation prove uniqueness? No. It proves safe graph shape; uniqueness is an official promise, while the helper states a wider repeated-value result.

For revision, draw the index arrows for [1,3,4,2,2]. Write all four phase-one pairs and all three phase-two pairs. State mutation, runtime and storage separately. Then explain exactly why a set baseline is useful to understand but not a valid final constant-space solution.

[Duplicate Numbers](../04-arrays/notes/10-duplicate-numbers.md) | [Arrays](../04-arrays/README.md) | [Repository root](../README.md)

![Diagram: find duplicate entry](diagrams/find-duplicate-entry.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["0 leads to 1, then 3, then entry 2"] --> B["Cycle goes 2 to 4 to 2"]
 B --> C["Tail predecessor index 3 stores 2"]
 C --> D["Cycle predecessor index 4 stores 2"]
 D --> E["Different indices, equal value: duplicate 2"]
```

</details>

[Editable diagram source](diagrams/find-duplicate-entry.mmd).

![Diagram: find duplicate reset](diagrams/find-duplicate-reset.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Phase one slow/fast pairs"] --> B["1 and 3; then 3 and 4"]
 B --> C["2 and 4; then collision 4 and 4"]
 C --> D["Reset only one pointer to origin 0"]
 D --> E["Phase two: 1 and 2; 3 and 4; 2 and 2"]
 E --> F["Return entry 2, not collision 4"]
```

</details>

[Editable diagram source](diagrams/find-duplicate-reset.mmd).

## Independently compiled class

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
