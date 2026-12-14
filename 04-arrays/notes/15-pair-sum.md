# Pair Sum

A pair sum asks for two different positions whose values add to a target. The positions need not be next to each other. For [3,2,4] and target six, the values are two and four, and their original positions are one and two. I settle that output distinction before writing a loop.

The source maps this row to **Two Pointers; HashMap**. Both can remove a quadratic search, but for different reasons. Sorted order lets one comparison rule out an endpoint. A map lets me look up the one earlier value I need without ordering the input. This note teaches both, alongside a complete baseline and a decorated-sort alternative that preserves original indices.


![Diagram: 15 pair sum](../diagrams/15-pair-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pair sum: two distinct positions, not a contiguous range"] --> B["Already sorted with constant extra space?"]
 B -->|"yes"| C["Compare the two ends; prove which endpoint is impossible"]
 B -->|"no"| D["Unsorted original positions: query an earlier-value map"]
 D --> E["Need sorted processing? Decorate each value with its original index"]
 E --> F["Choose an output contract before choosing an implementation"]
```

</details>

[Editable diagram source](../diagrams/15-pair-sum.mmd).

## Why this problem has several approaches

The baseline tries each unordered pair once. If the first position is i, let the second range from i+1 to the end. Compare their exact sum to the target. That makes the distinct-position rule explicit and gives a simple model against which faster methods can be tested.

The repeated work is searching for a partner. When reading value x, the desired partner is target-x. A HashMap answers whether that value occurred earlier and remembers its original position. Alternatively, on a sorted array, the largest possible partner of the left endpoint and smallest possible partner of the right endpoint tell me when an endpoint cannot work at all.

Do not confuse this with [Subarray Sum Equals K](13-subarray-sum-equals-k.md). A subarray includes every position between two boundaries. Pair sum chooses only two positions. An earlier-value map stores elements; a prefix-sum map stores aggregate boundaries. Their equations, keys and invariants are different.

## Prerequisites and exact API contract

Read [Array Traversal](01-array-traversal.md), [Reverse an Array](05-reverse-an-array.md) and the existing [two-pointer boundary guide](../../patterns/two-pointers-boundaries.md). Be comfortable with zero-based indices, nondecreasing order, map lookup and widening before arithmetic.

The compiled PairSums class accepts an int array and a long target. Every method rejects null and leaves the input unchanged. It returns `Optional<IndexPair>`. A present pair always has 0<=first<second<n. Optional.empty means no answer, including empty and singleton inputs. IndexPair itself rejects negative, equal or reversed positions. A pair is an immutable constant-size answer, not an array view.

The methods deliberately have different tie policies when several pairs exist. byNestedPairs chooses the smallest first position, then the smallest second position. byEarlierValue chooses the smallest successful second position, then its earliest matching first. inSorted returns the first equality reached by the inward endpoint walk. bySortedCopy orders decorated entries by value then original index, takes the first walk equality and returns the two original positions in increasing order. It does not promise the lexicographically first original pair.

inSorted validates the complete array is nondecreasing before searching. A descending adjacent pair throws IllegalArgumentException, even when an earlier endpoint match would exist or the target is impossible. Other methods accept arbitrary order. The official practices below guarantee one answer and accept their stated index conventions. Our broader absence, full-int, long-target and multiple-answer policies are repository extensions, not claims about those statements.

## Baseline, every unordered pair

For each first from zero through n-1, try second from first+1 through n-1. The cast in (long)values[first]+values[second] happens before addition. Return the first equality. Every legal pair has exactly one earlier and later position, so no candidate is omitted or tried twice. This also proves its first-index-then-second tie rule.

If no answer exists, the number of comparisons is n(n-1)/2, giving Theta(n^2) worst-case time. A match at positions zero and one returns after one comparison, so the best search case is Theta(1). Empty and singleton inputs also take constant time. Live auxiliary state and the answer are O(1). Early success does not change the worst-case bound.

For [3,2,4], target six, first zero tries 3+2=5 and 3+4=7. First one then tries 2+4=6 and returns (1,2). Repeatedly scanning for partners is what the next approaches avoid.

## Earlier-value HashMap

Scan second from left to right. Compute complement=target-current in long arithmetic. If it is within the int range, look up that exact value among earlier elements. A found index gives a legal answer. Otherwise record the current value with putIfAbsent, which keeps the earliest occurrence rather than overwriting it.

Query before storing. With one value three and target six, putting three in the map first would make it find itself. With [3,3], the first position stores three only after its failed query. The second position finds the first, producing two genuinely different positions. Equal values are allowed; equal positions are not.


![Diagram: earlier complement query](../../patterns/diagrams/earlier-complement-query.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values 3, 3; target 6; map empty"] --> B["At index 0, need 3: absent"]
 B --> C["Store value 3 at index 0"]
 C --> D["At index 1, need 3: found earlier index 0"]
 D --> E["Return positions 0 and 1"]
 E --> F["If input ended after index 0, no pair existed"]
 F --> G["Storing before querying would wrongly reuse one position"]
```

</details>

[Editable diagram source](../../patterns/diagrams/earlier-complement-query.mmd).

### Correctness and ties

Before processing second j, the map stores the earliest index of each distinct value in positions [0,j). No current or future position is present. Initially that range is empty. If a lookup succeeds, the stored value plus values[j] equals target and its index is smaller than j, so the result is valid.

If a legal pair has second endpoint j, its first value is precisely the requested complement. It was stored by the time j is processed, so a match cannot be missed. Finishing without a lookup hit proves no pair exists. Query failure followed by putIfAbsent restores the invariant. Since second increases and the map keeps first occurrences, the first returned answer has the smallest second endpoint and earliest matching first.

For [3,2,4], target six: at j=0 need three, miss, store 3 at zero. At j=1 need four, miss, store 2 at one. At j=2 need two, hit index one. Return (1,2) without changing the array.

The map contains at most one entry per distinct value. With properly dispersed hashes, lookups and insertions give expected O(n) time and O(n) worst-case auxiliary storage, or O(d) for d distinct stored values. Java's API qualifies constant basic-operation cost by hash dispersion. This is not an unconditional worst-case linear promise. A match cannot be found before two elements, but can occur after constant scan work. An out-of-range target is rejected before allocation.

## Sorted two pointers

For nondecreasing input, start left at zero and right at n-1. While left<right, add the endpoint values in long arithmetic. Equality returns a pair. A sum below target moves left inward. A sum above target moves right inward. Negative values and duplicates do not break the method. Lack of sorted order does.

Why is dropping an endpoint safe? If a[left]+a[right]<target, every remaining partner k<=right has a[k]<=a[right]. Therefore a[left]+a[k]<=a[left]+a[right]<target. The left endpoint cannot belong to any remaining match. If the sum is above target, every remaining partner k>=left has a[k]>=a[left], so a[k]+a[right]>=a[left]+a[right]>target. The right endpoint is impossible.

### Invariant, progress and dry run

Before each comparison, every valid pair not yet returned has both endpoints within [left,right]. The initial range includes the entire array. Each unequal comparison discards an endpoint proven unusable with every partner still in that range. Already discarded endpoints were ruled out earlier, so the invariant survives. Each move reduces right-left by one. If the pointers meet, fewer than two candidate positions remain and no answer exists. This proves correctness and termination, rather than merely saying the sum moves in the right direction.

For sorted [1,3,4,6,9], target eight: (0,4) gives ten, so discard nine. (0,3) gives seven, so discard one. (1,3) gives nine, so discard six. (1,2) gives seven, so discard three. The pointers meet, and no pair sums to eight. The same array with target ten matches immediately at positions zero and four.


![Diagram: sorted pair elimination](../../patterns/diagrams/sorted-pair-elimination.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted 1, 3, 4, 6, 9; target 8"] --> B["1 plus 9 is 10: discard 9"]
 B --> C["Every remaining partner of 9 is at least 1; all sums exceed 8"]
 C --> D["1 plus 6 is 7: discard 1"]
 D --> E["Every remaining partner of 1 is at most 6; all sums are below 8"]
 E --> F["3 plus 6 is 9: discard 6"]
 F --> G["3 plus 4 is 7: discard 3; pointers meet, no pair"]
```

</details>

[Editable diagram source](../../patterns/diagrams/sorted-pair-elimination.mmd).

The core search uses at most n-1 endpoint comparisons and O(1) extra state. It can match immediately, but this public inSorted method first validates all adjacent pairs. Its complete best and worst time are therefore Theta(n) for growing valid input. Do not claim its full API is constant-time best case by ignoring validation. A caller that already trusts the precondition could use an unchecked core, but that is not a separate public method here.

## Sorting without losing identity

Blindly sorting [3,2,4] into [2,3,4] moves the values. Sorted positions (0,2) describe values two and four, but original positions zero and two describe three and four. Returning the sorted positions is wrong for the original-index problem.

Decorate each item with (value,originalIndex), sort that copied array by value then originalIndex and perform the same two-pointer walk. On a match, read the stored original positions and put the smaller position first. The two sorted entries are distinct and each came from one different original position. The caller's array is never sorted or edited.


![Diagram: pair index identity](../diagrams/pair-index-identity.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original positions: 0 has 3; 1 has 2; 2 has 4"] --> B["Target 6: positions 1 and 2, values 2 and 4"]
 B --> C["Plain sorted values: 2, 3, 4"]
 C --> D["Sorted positions 0 and 2 are not original positions"]
 D --> E["Decorated order: value 2 at original 1; value 3 at 0; value 4 at 2"]
 E --> F["Report originals 1 and 2; input stays unchanged"]
```

</details>

[Editable diagram source](../diagrams/pair-index-identity.mmd).

The decorated approach takes O(n log n) worst-case time and O(n) auxiliary storage. It allocates n decorated records and a reference array, and Java's object sort can need additional linear temporary references. The linear scan after sorting does not make the whole algorithm linear or constant-space. comparingInt avoids an overflowing value-subtraction comparator. Explicit original-index tie comparison makes decoration order deterministic without relying on map iteration.

## Ties are part of the contract

On [1,2,3,4], target five, both (0,3) and (1,2) are valid. The nested method reaches (0,3). The map reaches j=2 first and returns (1,2). The sorted walk returns (0,3) immediately. None is wrong under an any-pair requirement. A test that insists all methods return an identical pair is testing a stronger and unpromised rule.


![Diagram: pair tie contracts](../diagrams/pair-tie-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values 1, 2, 3, 4; target 5"] --> B["Valid pairs are 0 with 3 and 1 with 2"]
 B --> C["Nested first index 0 finds pair 0 and 3"]
 C --> D["Map first succeeds at second index 2: pair 1 and 2"]
 D --> E["Sorted endpoint walk matches pair 0 and 3 immediately"]
 E --> F["All answers are valid; the tie policies differ"]
```

</details>

[Editable diagram source](../diagrams/pair-tie-contracts.mmd).

If an interviewer requests the lexicographically earliest original pair, do not silently substitute the first HashMap hit. The baseline already has that rule. An optimized version needs a separate best-pair update or a different scan, with its proof and tests changed accordingly. If the question asks for every pair or a count, a map holding one earliest index is no longer enough to enumerate all index combinations.

## Full-int arithmetic and extreme targets

Two int values can sum from -4,294,967,296 through 4,294,967,294. Those totals fit long. Writing long sum=a+b still performs int addition when both operands are int, so widening afterward is too late. Cast at least one operand before adding.

The map also subtracts a current int from an arbitrary long target. Long.MIN_VALUE-current could overflow even though no pair could ever match that target. First reject targets outside the attainable two-int interval. Inside that interval, target-current lies between -6,442,450,943 and 6,442,450,942, safely inside long. It can still lie outside int, so check that range before casting for lookup. Never narrow a large complement and accidentally match its wrapped low bits.

The sorted and nested approaches only compare an exact long sum against target and do not subtract target. They need no complement subtraction guard. Different arithmetic operations need different safety arguments.

## Complete runnable Java

This is the complete independently compiled [PairSums class](../src/main/java/atlas/arrays/PairSums.java), including all imports, records and methods. It has no dependency on the handbook or the separate online-practice work.


```java
package atlas.arrays;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Exact pair sums. Inputs remain unchanged; returned positions are zero-based and distinct. */
public final class PairSums {
  private PairSums() {}

  /** Constructor rejects invalid or reversed positions. Absence uses Optional.empty(). */
  public record IndexPair(int first, int second) {
    public IndexPair {
      if (first < 0 || second <= first) {
        throw new IllegalArgumentException("expected 0 <= first < second");
      }
    }
  }

  private record IndexedValue(int value, int originalIndex) {}

  /** First valid pair in increasing first-index, then increasing second-index order. */
  public static Optional<IndexPair> byNestedPairs(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    for (int first = 0; first < values.length; first++) {
      for (int second = first + 1; second < values.length; second++) {
        if ((long) values[first] + values[second] == target) {
          return Optional.of(new IndexPair(first, second));
        }
      }
    }
    return Optional.empty();
  }

  /** First successful second index, then earliest matching first index. */
  public static Optional<IndexPair> byEarlierValue(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    // Every possible sum of two int values fits this much smaller interval.
    // Rejecting outside it also makes target - current safe in long arithmetic.
    if (target < 2L * Integer.MIN_VALUE || target > 2L * Integer.MAX_VALUE) {
      return Optional.empty();
    }
    Map<Integer, Integer> earliestIndex = new HashMap<>();
    for (int second = 0; second < values.length; second++) {
      long complement = target - values[second];
      if (complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE) {
        Integer first = earliestIndex.get((int) complement);
        if (first != null) return Optional.of(new IndexPair(first, second));
      }
      // Query first, then store. One input position cannot supply both endpoints.
      earliestIndex.putIfAbsent(values[second], second);
    }
    return Optional.empty();
  }

  /**
   * Checked nondecreasing input. Returns the first match on the inward endpoint walk, not a promise
   * to return the same pair as either unsorted method.
   */
  public static Optional<IndexPair> inSorted(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    for (int i = 1; i < values.length; i++) {
      if (values[i - 1] > values[i]) {
        throw new IllegalArgumentException("values must be nondecreasing");
      }
    }
    int left = 0;
    int right = values.length - 1;
    while (left < right) {
      long sum = (long) values[left] + values[right];
      if (sum == target) return Optional.of(new IndexPair(left, right));
      if (sum < target) left++;
      else right--;
    }
    return Optional.empty();
  }

  /** Sorts a decorated copy, then returns original positions in increasing order. */
  public static Optional<IndexPair> bySortedCopy(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    IndexedValue[] ordered = new IndexedValue[values.length];
    for (int i = 0; i < values.length; i++) ordered[i] = new IndexedValue(values[i], i);
    Arrays.sort(
        ordered,
        Comparator.comparingInt(IndexedValue::value).thenComparingInt(IndexedValue::originalIndex));
    int left = 0;
    int right = ordered.length - 1;
    while (left < right) {
      long sum = (long) ordered[left].value() + ordered[right].value();
      if (sum == target) {
        int a = ordered[left].originalIndex();
        int b = ordered[right].originalIndex();
        return Optional.of(new IndexPair(Math.min(a, b), Math.max(a, b)));
      }
      if (sum < target) left++;
      else right--;
    }
    return Optional.empty();
  }
}
```

## Running the example and tests

From the repository root, run `mvn -pl 04-arrays -am test`, then `java -cp 04-arrays/target/classes atlas.arrays.PairSumsDemo`. The [demo source](../src/main/java/atlas/arrays/PairSumsDemo.java) prints these exact lines:

```text
nested: Optional[IndexPair[first=1, second=2]]
earlier value: Optional[IndexPair[first=1, second=2]]
decorated sort: Optional[IndexPair[first=1, second=2]]
sorted positions: Optional[IndexPair[first=0, second=2]]
single 3: Optional.empty
two 3s: Optional[IndexPair[first=0, second=1]]
full-int sum: Optional[IndexPair[first=0, second=1]]
nested tie: Optional[IndexPair[first=0, second=3]]
earlier-value tie: Optional[IndexPair[first=1, second=2]]
sorted tie: Optional[IndexPair[first=0, second=3]]
```

The [test class](../src/test/java/atlas/arrays/PairSumsTest.java) uses an independent BigInteger pair oracle. It checks all 19,531 arrays through length six over -2..2 against seven targets, 700 seeded full-int arrays and arbitrary long targets, explicit tie rules, duplicates, mutation safety, validation order and official input maxima. Only existence and answer validity are compared when pair tie rules differ. Local example checks do not claim an accepted online submission.

## Original-index judge bridge

The existing [Two Sum practice](../../problem-sets/two-sum.md) already supplies a complete explanation, increasing hints and independently tested fundamentals implementations. It is reused unchanged, rather than copied into a second practice page. For this source row, the following ordinary-instance adapter delegates to PairSums.byEarlierValue. Its explicit dependency is the compiled atlas.arrays.PairSums class. It is not standalone judge code without that production dependency.

```java
import atlas.arrays.PairSums;
class Solution {
  public int[] twoSum(int[] nums, int target) {
    PairSums.IndexPair pair = PairSums.byEarlierValue(nums, target).orElseThrow();
    return new int[] {pair.first() + 0, pair.second() + 0};
  }
}
```

The exact official signature is public int[] twoSum(int[] nums,int target). The official one-answer guarantee permits orElseThrow on valid inputs. The adapter returns original zero-based positions and does not add one. Replacing byEarlierValue with byNestedPairs or bySortedCopy makes the other two dependency-explicit local adapters. All three passed the same three current official examples, nine checks total. The sorted 167 adapter adds one and passed three more. None of these local checks claims an online accepted submission.

![Diagram: two sum original map](../../problem-sets/diagrams/two-sum-original-map.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 3, 2, 4; target 6"] --> B["Index 0: need 3; absent; store 3 at 0"]
 B --> C["Index 1: need 4; absent; store 2 at 1"]
 C --> D["Index 2: need 2; find earlier index 1"]
 D --> E["Return zero-based 1 and 2, not values 2 and 4"]
```

</details>

[Editable diagram source](../../problem-sets/diagrams/two-sum-original-map.mmd).

## Choosing and recognising a pattern

Already sorted input plus constant extra space points to the [sorted endpoint pair pattern](../../patterns/two-pointers.md). Unsorted original positions plus room for a map points to [earlier-value complement lookup](../../patterns/earlier-value-complement.md). Sorting is still possible if identity is retained, but pays for decoration and sorting. Tiny inputs or a correctness oracle favor enumeration.

Read the [full comparison](../../comparisons/pair-two-pointers-vs-hashmap.md) and [unsorted failure worked example](../../worked-examples/pair-sum-order-and-identity.md). Do not use the sorted discard rule merely because a question says pair or because moving one pointer happens to improve one sum. The proof needs order. Pair sum does not imply a sliding window, contiguous range or prefix sum.

## Edge cases and common mistakes

Empty and one-element inputs cannot have two positions. A single three cannot solve target six; two threes can. [0,0] has a valid zero-sum pair. Negative values work in both mapped patterns as long as the sorted method's order is maintained. Repeated values require distinct original positions, not distinct numeric values.

Do not insert the current value before looking it up. Do not overwrite an earlier duplicate if promising an earliest matching first index. Do not return sorted coordinates as original coordinates. Do not use int addition, int complement subtraction or a subtraction comparator on full-int inputs. Do not use left<=right, which admits pairing an item with itself. Do not skip sorted validation halfway through a checked API just because a match has appeared.

Do not confuse expected hashing cost with a universal guarantee. Do not call decorated sorting constant-space. Do not demand identical tie answers from different methods unless the specification actually promises them.

## Practice, hints and explanations

- Easy: [1. Two Sum](https://leetcode.com/problems/two-sum/). Unsorted input and original zero-based positions. [Hints and complete existing explanation](../../problem-sets/two-sum.md); row-specific adapter in the Original-index judge bridge above.
- Medium: [167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/). Sorted order, one-based answer and constant extra space. [Hints, complete explanation and adapter](../../problem-sets/two-sum-sorted-positions.md).
- Hard: no artificial difficulty label or unrelated Hard exercise is added. These two verified statements directly test this row's two mapped techniques. Multi-item sums and all-pair variants need further reasoning and are not marked complete by this note.

## Interview questions and revision

Why does sorted order justify dropping all partners of one endpoint? Because its extreme available partner already makes the sum too small or too large, bounding every other remaining pair. Why does querying a map first enforce distinct indices? Its contents come only from earlier positions. Why can duplicate values still form a pair? Two occurrences have different positions. Why is target-current not automatically safe in long? An arbitrary long target can lie at a long extreme; reject impossible targets before subtracting.

Can sorting solve the original-index version? Yes, with decorated original positions, not by returning raw sorted coordinates. Does the hash method return the lexicographically earliest pair? No, its first successful second position is a different order. Why is inSorted linear even on an immediate match? It fully validates input first. Does one found pair solve counting all pairs? No, duplicate multiplicities and output policy change the state and proof.

For revision, derive complement from the equality, identify what the map stores, prove the pointer discard, name the index convention, and check arithmetic before choosing a return value. The code is short only after those choices are clear.

## Related concepts and sources

Related: [Reverse an Array](05-reverse-an-array.md), [Subarray Sum Equals K](13-subarray-sum-equals-k.md), [Longest Subarray](14-longest-subarray.md), [Frequency Counting](../../patterns/frequency-counting.md), [Arrays chapter](../README.md), [repository root](../../README.md). This is one source row, not completion of later Two Pointers, Hashing or Three Sum entries.

Sources: official [Two Sum](https://leetcode.com/problems/two-sum/description/) and [Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) statements; Java 17 HashMap, Arrays, [integer types and operations](https://docs.oracle.com/javase/specs/jls/se17/html/jls-4.html); Dartmouth [two-pointer lecture](https://deeparnab.cs.dartmouth.edu/LecNotes/cs31/lec3-tptr.pdf) for candidate elimination and progress, not a supplied pair-sum implementation; [community invariant discussion](https://cs.stackexchange.com/questions/169250/proof-of-correctness-for-optimal-solution-for-sorted-two-sum) for the distinction between reachable search states and arbitrary bad states. Official contracts govern where tutorial mirrors differ. Proofs, examples and implementations here are original.
