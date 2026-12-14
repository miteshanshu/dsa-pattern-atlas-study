# Missing Number

[Official problem 268](https://leetcode.com/problems/missing-number/)

## Problem and exact contract

The verified official problem gives n distinct integers from the inclusive range 0 through n and asks for the only value missing from that range. It is Easy and free. Public and internal IDs are both 268. The actual Java entry is public int missingNumber(int[] nums) in an ordinary Solution instance. The required answer is one value. There is no requirement to return a rearranged array or preserve a particular ordering in a mutable alternative.

Official length is 1 through 10000, n equals nums.length, every value is between zero and n inclusive, and all values are unique. The follow-up asks for O(n) runtime and O(1) extra space. Our course also accepts empty input, returning zero, and tests larger valid arrays. Those are extensions, not additional official constraints.

The default implementation preserves input order and content. Its range check rejects null or out-of-domain values, but uniqueness remains a precondition. A separate fully checked wrapper uses presence storage. The cyclic alternative changes the caller's array. Do not describe all alternatives as read-only simply because they return the same int.

## Understand the examples

For nums=[3,0,1], length is three and the universe is {0,1,2,3}. Only two is absent, so return 2. The answer is not the first misplaced index before the data has been rearranged: nums[0] is three, but zero is present elsewhere.

For nums=[0,1], length is two and the universe is {0,1,2}. Return 2. Every stored index already matches its value, so a cyclic scan that only returns inside its loop would miss this endpoint case. A return of n after the scan is necessary.

For nums=[9,6,4,2,3,5,7,0,1], length is nine. The expected domain includes all values from zero through nine. Eight is absent, so return 8. Input order supplies no useful sortedness promise. Sorting would add work and change ownership concerns rather than being required by the statement.

## Hints before the solution

First hint. Write down the expected universe beside the actual values. The range contains one more distinct value than the array has positions. Which property tells you that there is exactly one gap rather than several gaps and repeated extras?

Second hint. A repeated candidate search is correct but asks the input the same question many times. Can one pass record a summary of every received value instead? The summary needs to be comparable with the complete known universe.

Third hint. Equal values cancel under XOR when each occurs twice. The expected universe supplies one occurrence of every valid value. The actual array supplies the second occurrence for every value except the absent one. Remember that indices stop before n while the universe includes n.

Fourth hint. Seed an accumulator with n, then fold i and nums[i] into it for each index i. A different one-pass solution starts with the exact long total n(n+1)/2 and subtracts every actual value. A placement solution can instead move each value below n into its home index, but must never index the sentinel n.

## From a baseline to linear summaries

The baseline scans for candidate zero, then one, and so on. If a candidate is absent, return it. If all candidates below n are present, return n. Its correctness is direct: earlier candidates were found, and the failed scan checked every input location. On valid input there is only one absent candidate, so the first absent candidate is the answer.

This method can perform quadratic comparisons. With the missing value n, it must find all n candidates below n, and their positions can force many repeated scans. Constant extra storage does not imply good runtime. Use this method for a small explanatory baseline and an independent correctness comparison, not the largest fixtures.

XOR replaces repeated search with cancellation. Its state after i iterations is n XOR indices before i XOR actual values before i. Initialization makes that statement true for an empty prefix. Adding i and nums[i] establishes it for one more element. Termination supplies all expected-domain values exactly once and all received values once. Every present value cancels with itself, leaving the absent value.

For [3,0,1], residue starts at 3. Folding index zero and value three gives zero. Folding index one and value zero gives one. Folding index two and value one gives two. Return two. Neither a sorted order nor a temporary array is needed. The preliminary range validation adds another linear pass but does not change the asymptotic bound.

![Diagram: missing number cancellation](diagrams/missing-number-cancellation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Expected domain 0 through n<br/>Exactly one value absent, no repeats"] --> B["Start residue = n<br/>Indices will supply 0 through n-1"]
 B --> C["For each i<br/>residue = residue XOR i XOR nums i"]
 C --> D["Every present value contributes twice<br/>x XOR x = 0"]
 D --> E["Absent value contributes once<br/>Return that surviving value"]
 E --> F["Do not omit expected-domain terms<br/>Actual-array XOR alone is different"]
```

</details>

[Editable diagram source](diagrams/missing-number-cancellation.mmd).

## Long-sum and placement alternatives

The sum alternative maintains expected total minus the processed prefix sum. At the end the only unremoved contribution is the absent value. Store n as long before computing n+1 or the product. A long destination variable cannot repair an int multiplication that has already wrapped. With n=200000 the expected total is 20000100000. That is a deliberate course extension beyond the official maximum and catches accidental narrow arithmetic.

The maximum Java array length is bounded by a nonnegative int, and n(n+1) at that maximum still fits signed long. Therefore our exact-product proof covers every representable array length without claiming that memory permits allocating every such array. The final remainder lies in 0..n under the distinct-domain contract, so the final int conversion is safe. With invalid repeated input, that reasoning no longer applies.

The cyclic alternative gives value v its home at index v when v<n. Sentinel n is legal but has no home. If the current value is neither settled nor sentinel, swap it into its home and recheck the new current value. Each successful swap fixes another previously incorrect home. No correct home is evicted under distinctness, so at most n successful swaps occur. At most n cursor advances and one final scan keep total work linear.

For [3,0,1], skip the first sentinel. Move zero from index one to index zero, producing [0,3,1]. Move one from index two to index one, producing [0,1,3]. Index two is the first mismatch, so return two. This output array is a side effect, not the official returned answer.

## Complete compiled Java

This whole class is the exact formatted production implementation used by the tests. Run it inside its declared package. For the judge, use an ordinary Solution instance exposing one selected entry rather than pasting a private utility constructor. Seven local adapters across the two missing-value practices are checked separately; the four selected alternatives here cover the three official examples each.

```java
package atlas.arrays;

import java.util.Objects;

/** One absent value from 0..n. Fast methods require distinct values, not just a valid range. */
public final class MissingNumberPractice {
  private MissingNumberPractice() {}

  /** Read-only baseline: O(n squared + 1) time, O(1) own space, distinct-input precondition. */
  public static int byScanning(int[] nums) {
    checkRange(nums);
    for (int candidate = 0; candidate < nums.length; candidate++) {
      boolean found = false;
      for (int value : nums) {
        if (value == candidate) {
          found = true;
          break;
        }
      }
      if (!found) return candidate;
    }
    return nums.length;
  }

  /** Read-only O(n+1) time and O(1) own space. Range is checked; uniqueness is a precondition. */
  public static int missingNumber(int[] nums) {
    checkRange(nums);
    int residue = nums.length;
    for (int i = 0; i < nums.length; i++) residue ^= i ^ nums[i];
    return residue;
  }

  /** Read-only long arithmetic; promotion happens before both addition and multiplication. */
  public static int bySum(int[] nums) {
    checkRange(nums);
    long n = nums.length;
    long residue = n * (n + 1) / 2;
    for (int value : nums) residue -= value;
    return (int) residue;
  }

  /**
   * Reorders the caller's array. O(n+1) time, O(1) own space on distinct 0..n input. Range errors
   * are rejected before mutation. A duplicate collision throws, but earlier swaps need not be
   * undone. Use checkedMissingNumber when the distinct contract is unknown.
   */
  public static int byCyclic(int[] nums) {
    checkRange(nums);
    int i = 0;
    while (i < nums.length) {
      int value = nums[i];
      if (value == nums.length || value == i) {
        i++;
      } else {
        if (nums[value] == value) throw new IllegalArgumentException("duplicate value");
        nums[i] = nums[value];
        nums[value] = value;
      }
    }
    for (i = 0; i < nums.length; i++) if (nums[i] != i) return i;
    return nums.length;
  }

  /** Full validation without mutation, O(n+1) time and O(n+1) auxiliary storage. */
  public static int checkedMissingNumber(int[] nums) {
    checkRange(nums);
    boolean[] seen = new boolean[nums.length];
    boolean sawN = false;
    for (int value : nums) {
      if (value == nums.length) {
        if (sawN) throw new IllegalArgumentException("duplicate value");
        sawN = true;
      } else {
        if (seen[value]) throw new IllegalArgumentException("duplicate value");
        seen[value] = true;
      }
    }
    return missingNumber(nums);
  }

  private static void checkRange(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    for (int value : nums) {
      if (value < 0 || value > nums.length) throw new IllegalArgumentException("outside 0..n");
    }
  }
}
```

## Validation is a separate choice

The fast XOR and sum methods reject range violations but do not validate uniqueness. On invalid [0,0], n is two and both return three. This is a counterexample to treating a checksum as a validator, not a failure on the promised official domain. Even a returned value inside the expected range would not prove the input valid.

checkedMissingNumber allocates boolean[n], plus one flag for whether n was seen. Every repeated ordinary value or repeated sentinel is rejected before any caller mutation. The method then runs the read-only XOR implementation. It takes linear time and linear auxiliary space. That trade-off is explicit rather than hidden inside an O(1) claim.

The cyclic collision guard is narrower. Trying to place value v at a home already containing v throws instead of swapping identical values without progress. But earlier swaps may have happened, and duplicate sentinel n is not a home collision. For [2,2,1], the method can produce [2,1,2] before throwing. It is not a transactional full-input validator. Range checking, unlike collision checking, is completed before all writes.

## Complexity and storage

Let n be the array length. Scanning takes O(n squared +1) worst-case time and constant auxiliary storage. XOR and long sum take O(n+1) time and constant scalar storage. Their input is read-only. Cyclic placement takes O(n+1) time and constant own storage while changing caller storage. Cloning first preserves the caller's array but changes auxiliary space to O(n+1).

The fully checked wrapper uses O(n+1) time and O(n+1) auxiliary storage. All methods return one scalar int, so there is no hidden result array. The unit-cost statement is for Java fixed-width int/long operations. A mathematical streaming analysis may count logarithmically many bits per number rather than calling one machine word constant space; those are different models, not contradictory answers.

## Edges, tests and common mistakes

[0] returns one and [1] returns zero. Empty input returns zero only as a labelled extension. A complete arrangement 0 through n-1 misses n. Arbitrary valid permutations preserve the same answer. Null and invalid range values throw. Repeated input is outside the fast distinct contract and belongs in the fully checked wrapper if it must be rejected.

The independent tests exhaust all 46233 single-missing permutations through length seven, compare all alternatives and verify that read-only methods leave input unchanged. They check cyclic multiset preservation and every representable present value at its home. Another 1500 seeded shuffled domains, the official length 10000 maximum and a 200000-element long-sum extension supplement them. Deliberately quadratic baselines are skipped on the largest fixtures. Range-before-write, duplicate-sentinel validation, partial mutation and null contracts are tested explicitly.

A common error seeds XOR with zero and never adds n. Another XORs only actual values, omitting the expected universe. In Java ^ means bitwise exclusive OR for these ints; it is not exponentiation. The sum formula depends on the correct domain endpoints. Copying the one-based formula or home v-1 into a zero-based problem can miss zero or access a negative index.

Placement must check sentinel n before using it as an index. Do not increment the cursor immediately after a swap, because the incoming value might still need placement. Do not claim repeated values are harmless because a collision guard exists. Its exception and mutation behavior are part of the documented contract, and full validation requires the separate method.

## Revision answers

Why does XOR need both the expected and received collections? Equal present values must contribute twice before they cancel. Why is n seeded separately? Indices cover only 0..n-1. Why is the sum final conversion safe? Under the precondition its remainder is the single absent value in 0..n. Why is a long local n useful? It promotes addition and multiplication before evaluation.

Why is cyclic placement linear despite a while loop inside the scan? Every successful swap permanently fixes a home, and cursor advances happen at most n times. Why does copying input cost space? The copied n positions are additional storage even if the helper itself uses only scalar locals. Why can these checksums not return all missing values with repeats? Multiplicities change their contributions and one summary loses candidate-by-candidate presence.

[Missing Numbers note](../04-arrays/notes/09-missing-numbers.md) | [Arrays chapter](../04-arrays/README.md) | [Repository root](../README.md)
