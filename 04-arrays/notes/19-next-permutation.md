# Next Permutation

I want the next arrangement, not just a larger one. Compare two arrays at their first different position. The array with the larger value there comes later. This is lexicographic order. It uses the values as values, not their sum, original indices or a decimal interpretation.

The source maps this row to [Pivot Finding](../../patterns/rightmost-pivot-finding.md) and [Reverse Suffix](../../patterns/reverse-nonincreasing-suffix.md). These are separate ideas. The pivot chooses the latest position that can increase. Reversing the suffix makes the remaining arrangement as small as possible. Neither step is a next-greater-element stack search.

## Why this exists and how I recognize it

The clues are "immediate next arrangement", "same items", "lexicographic order" and often "in place". A permutation preserves every occurrence, including repeated values. If the task wants an arbitrary random arrangement, a shuffle has a different goal. If it wants the kth arrangement directly, repeatedly stepping k times may be too expensive. If it asks for the next greater item at each position, it is not this problem.

I need [array traversal](01-array-traversal.md), [in-place reversal](05-reverse-an-array.md), comparisons and the difference between a value and its index. The baseline also uses recursive enumeration. It is limited to eight items for learning, not the official maximum of one hundred.

## Contract before code

`nextInPlace` and `nextWithSuffixSort` mutate the supplied `int[]`. They return true when a strictly greater arrangement existed. At the maximum arrangement they return false but still rearrange to the minimum. False does not mean "input unchanged". All-equal arrays, singletons and the empty extension happen to remain unchanged on that wrap. Null is rejected. Every signed int value is allowed; direct comparisons avoid subtraction overflow.

`nextByEnumeration` has the same result and status contract for at most eight items. It rejects longer input before changing it. It generates candidates in scratch storage and copies the chosen answer back. The optimized method allocates no output array. Clone before calling if ownership requires preserving the original, and count that clone as linear extra space. The official void adapter ignores the helper's boolean.

## Start with enumeration, then remove unnecessary work

The straightforward method generates every positional rearrangement and keeps the smallest one greater than the input. It also keeps the minimum for wraparound. Our baseline streams these candidates instead of storing a factorial-sized list. There are n! positional leaves; comparisons and copies can cost n per leaf. Worst-case time is O(n*n!) and auxiliary storage is O(n) cells plus O(n) recursion frames. Repeated values create redundant leaves. That is still correct, only slower. The empty input has one empty arrangement and no strict successor.

A smaller change is to find the correct pivot and successor, then sort the suffix with `Arrays.sort`. The intermediate method scans the whole suffix for the least strict greater value, swaps it and sorts `[pivot+1,n)`. On a maximum input it sorts the whole array. Its worst-case bound is O(n log n) under the Java 17 primitive-sort implementation note. I do not claim constant workspace for this library sort or use it to meet problem 31's constant-extra-memory requirement.

The optimized method uses the suffix's existing order for both selection and rearrangement. It needs no general sort and no recursion.

## Pivot Finding: where must the first change happen?

Scan from right while `values[pivot] >= values[pivot+1]`. These pairs belong to a non-increasing suffix. Equality matters: `3,3,2` is already the greatest arrangement of those values. No rearrangement inside that suffix alone can make the array larger.

If the scan stops at p, `values[p] < values[p+1]`. Some suffix value can replace this pivot with a greater one. Changing a position earlier than p would make a larger jump than necessary, regardless of later values. Changing only later positions cannot increase the input. Therefore p is the latest possible first difference.

If p becomes -1, the whole array is non-increasing. It is the maximum arrangement of its multiset. No successor exists; our wrap contract reverses the entire array to its minimum and returns false. A source routine that merely returns false without reversing uses a different contract.

## Reverse Suffix: how do I make the increase minimal?

From the right, skip suffix values `<= values[p]`. The first strict greater value is the smallest eligible value because the suffix is non-increasing. If that value appears more than once, choose its rightmost copy. This choice also preserves the suffix's order after the swap.

Let x be the old pivot and y its rightmost strict greater successor. Before y, suffix values are at least y, hence greater than x. After y, values are at most x, otherwise y was not the rightmost strict greater. Putting x where y was therefore leaves the suffix non-increasing. Reversal gives its smallest, non-decreasing arrangement. The unchanged prefix, minimally increased pivot and minimum suffix prove there is no arrangement between the old and new arrays.

Picking an equal pivot value does not increase the array. Picking the leftmost eligible value can skip a smaller increase. Picking a leftmost copy of the correct successor value can break the order needed for reversal. For `[1,3,2,2]`, choosing index 2 yields `[2,3,1,2]`; reversing gives the wrong `[2,2,1,3]`. Choosing index 3 yields `[2,3,2,1]`, then the correct `[2,1,2,3]`.

![Diagram: 19 next permutation](../diagrams/19-next-permutation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 1 3 3 2"] --> B["Suffix 3 3 2 is non-increasing"]
 B --> C["Pivot: index 0, value 1"]
 C --> D["Rightmost strict greater: index 3, value 2"]
 D --> E["Swap: 2 3 3 1"]
 E --> F["Reverse suffix only: 2 1 3 3"]
 F --> G["Longest prefix preserved; smallest increase"]
```

</details>

## Actual state trace

For `[1,3,3,2]`, start p=2. Since 3>=2, move to 1. Since 3>=3, move to 0. Since 1<3, stop. The suffix is indices 1..3. Start successor at 3: 2>1, so stop immediately. Swap indices 0 and 3 to obtain `[2,3,3,1]`. Reverse indices 1..3 by swapping 1 and 3 once. The answer is `[2,1,3,3]` and status true. The duplicate threes are occurrences, not extra distinct permutations.

For `[3,2,1]`, both adjacent comparisons extend the suffix. p=-1. Skip successor search and reverse indices 0..2. The answer is `[1,2,3]` with status false. See the [separate worked trace](../../worked-examples/next-permutation-duplicate-trace.md) for the reasoning at each state.

## Complete compiled Java

This is the full compiled helper, including the bounded baseline and decimal adaptation. Its separate source is [LexicographicPermutations](../src/main/java/atlas/arrays/LexicographicPermutations.java). The decimal adaptation is explained in [556](../../problem-sets/next-greater-element-iii.md).

```java
package atlas.arrays;

import java.util.Arrays;
import java.util.Objects;

/** Ascending signed-int lexicographic order; equal values are indistinguishable. */
public final class LexicographicPermutations {
  private LexicographicPermutations() {}

  /**
   * Mutates the same array to its immediate greater arrangement, or wraps to its smallest
   * arrangement. Returns true only when a greater arrangement existed. Empty and singleton arrays
   * return false unchanged. Null is rejected. Worst-case O(n) time, O(1) auxiliary words.
   * Comparisons never subtract values.
   */
  public static boolean nextInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    int pivot = values.length - 2;
    while (pivot >= 0 && values[pivot] >= values[pivot + 1]) pivot--;
    boolean advanced = pivot >= 0;
    if (advanced) {
      int successor = values.length - 1;
      // The suffix is non-increasing, so the rightmost strict greater is smallest.
      while (values[successor] <= values[pivot]) successor--;
      swap(values, pivot, successor);
    }
    // Also handles no pivot: the entire non-increasing array wraps to minimum.
    reverse(values, pivot + 1, values.length - 1);
    return advanced;
  }

  /**
   * Intermediate approach: same pivot, full suffix scan, then general suffix sort. Same
   * mutation/status contract. O(n log n) worst-case time for primitive sort. This method does not
   * promise constant sort workspace or satisfy problem31's extra-memory requirement; use
   * nextInPlace for the optimized solution.
   */
  public static boolean nextWithSuffixSort(int[] values) {
    Objects.requireNonNull(values, "values");
    int pivot = values.length - 2;
    while (pivot >= 0 && values[pivot] >= values[pivot + 1]) pivot--;
    if (pivot < 0) {
      Arrays.sort(values);
      return false;
    }
    int successor = -1;
    for (int j = pivot + 1; j < values.length; j++) {
      if (values[j] > values[pivot] && (successor < 0 || values[j] < values[successor]))
        successor = j;
    }
    swap(values, pivot, successor);
    Arrays.sort(values, pivot + 1, values.length);
    return true;
  }

  /**
   * Teaching baseline. Enumerates positional permutations, streaming the least greater arrangement.
   * Equal values may produce redundant candidates. O(n*n!) worst-case time and O(n) auxiliary
   * cells/frames, not a stored factorial list. Lengths above eight are rejected before mutation.
   * Same wrap/status contract.
   */
  public static boolean nextByEnumeration(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length > 8) throw new IllegalArgumentException("enumeration limit is eight");
    int[] work = values.clone();
    int[] minimum = values.clone();
    int[] best = values.clone();
    boolean[] found = {false};
    enumerate(work, 0, values, minimum, best, found);
    System.arraycopy(found[0] ? best : minimum, 0, values, 0, values.length);
    return found[0];
  }

  private static void enumerate(
      int[] work, int fixed, int[] original, int[] minimum, int[] best, boolean[] found) {
    if (fixed == work.length) {
      if (Arrays.compare(work, minimum) < 0) System.arraycopy(work, 0, minimum, 0, work.length);
      if (Arrays.compare(work, original) > 0 && (!found[0] || Arrays.compare(work, best) < 0)) {
        System.arraycopy(work, 0, best, 0, work.length);
        found[0] = true;
      }
      return;
    }
    for (int j = fixed; j < work.length; j++) {
      swap(work, fixed, j);
      enumerate(work, fixed + 1, original, minimum, best, found);
      swap(work, fixed, j);
    }
  }

  /**
   * Positive int with the same decimal digits, smallest strictly greater result. No wrap: absent or
   * int-overflowing result is -1. Nonpositive input rejected. O(d) time and O(d) storage for d
   * digits, at most ten for this API.
   */
  public static int nextGreaterDecimal(int number) {
    if (number <= 0) throw new IllegalArgumentException("number must be positive");
    char[] decimal = Integer.toString(number).toCharArray();
    int[] digits = new int[decimal.length];
    for (int i = 0; i < digits.length; i++) digits[i] = decimal[i] - '0';
    if (!nextInPlace(digits)) return -1;
    long candidate = 0;
    for (int digit : digits) candidate = candidate * 10 + digit;
    // Ten decimal digits fit long even when they do not fit int.
    return candidate <= Integer.MAX_VALUE ? (int) candidate : -1;
  }

  private static void reverse(int[] values, int left, int right) {
    while (left < right) swap(values, left++, right--);
  }

  private static void swap(int[] values, int left, int right) {
    int saved = values[left];
    values[left] = values[right];
    values[right] = saved;
  }
}
```

## Complexity and termination

Pivot and successor scans move only left. Reversal moves both endpoints inward. Each performs at most linear work and the passes are sequential, not nested. Worst-case time is Theta(n), attained by a non-increasing array. The normal best case for n>=2 is constant when the final pair is increasing and only that pair changes. All-equal arrays still require a full pivot scan. Empty and singleton extensions take constant work. Auxiliary storage is a few integer indices, a swap value and a boolean, Theta(1) words. The in-place input is not an allocated output buffer.

The suffix-sort intermediate performs O(n) searching plus the library sort's O(n log n) worst-case work. Its sort workspace is not promised constant here. The bounded enumeration method has factorial work but only linear scratch/stack storage because it does not retain every permutation. The decimal adaptation uses d-digit storage and O(d) work. d<=10 for a positive int; building the result in long prevents overflow before the int-range check.

## Running and testing

From the repository root run `mvn -pl 04-arrays test`, then `java -cp 04-arrays/target/classes atlas.arrays.PermutationDemo`. The demo contrasts wrap status, duplicates, the bounded baseline and decimal overflow. Exhaustive tests generate multiset arrangements by independent index selection and sort them lexicographically, not by reusing the pivot algorithm. Full-int inputs exercise comparison safety. Whole-cycle tests verify each distinct ordering is reached once before wrap. Tests and exact output are review gates, not a claim of online acceptance.

## Practice and choosing the contract

Both directly relevant verified exercises here are free Medium, not invented Easy/Hard categories. [31. Next Permutation](../../problem-sets/next-permutation.md) requires in-place wraparound. [556. Next Greater Element III](../../problem-sets/next-greater-element-iii.md) treats a positive number as digits, rejects overflow and returns -1 instead of wrapping. Each page has increasing hints, a separate explanation, an editable figure and a compiled dependency-explicit adapter. Official input domains are narrower than the signed-int/empty-array extensions above.

## Common mistakes and edge cases

Do not sort the input before finding its successor; that loses the current arrangement. Do not compare by sums: all arrangements share the same sum. A duplicate suffix is non-increasing, not necessarily strictly decreasing. Scan pivot pairs with >= and successor values with <=. Reverse after swapping, not before, and start at p+1, not p. Use rightmost strict greater, not simply the last element or maximum suffix value. Returning false without wrapping violates this helper's contract and official 31. Using a wrapped minimum for 556 violates its strict-greater contract. Casting a ten-digit candidate before checking it destroys overflow evidence.

Empty, singleton and all-equal arrays have one distinct arrangement. Descending arrays wrap. Ascending arrays usually change only their last pair. Negative values and Integer.MIN_VALUE/Integer.MAX_VALUE are ordinary comparable values, not arithmetic operands. In-place mutation affects every alias to the same array; a caller wanting an unchanged original must clone explicitly.

## Revision and interview answers

**Why the rightmost ascent?** Everything after it is already maximal. Changing an earlier position would skip closer arrangements.

**Why does rightmost strict greater mean the least increase?** The suffix is non-increasing. Scanning from the right sees eligible values in non-decreasing order.

**Why the rightmost equal copy?** After the swap, the old pivot must fit between values no smaller before it and values no larger after it. That preserves the order needed for reversal.

**Does false mean nothing happened?** No. Our maximum case wraps to minimum and returns false. Official 31 has no boolean; official 556 rejects wrap entirely.

**Why not binary-search the successor?** It can reduce that search to logarithmic comparisons, but pivot scanning and reversal remain linear worst case. The simpler scan already meets the bound and keeps the proof local.

For revision, trace a duplicate successor and a maximum input without code. Explain both mapped techniques separately, then state mutation and wrap policy before complexity.

[Arrays](../README.md) | [Recognition guide](../../PATTERN-RECOGNITION.md) | [Root](../../README.md)
